package com.ss.android.ugc.aweme.feed.chapter;

import X.C09AM;
import X.C1075280dyl;
import X.C19UQ;
import X.C19UV;
import X.C19UW;
import X.C19UX;
import X.C2039407s5;
import X.C21588019Tv;
import X.C553640Lgl;
import X.C829940WaL;
import X.C831970Wdc;
import X.C942550aWg;
import X.InterfaceC1659530tB6;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S0201000_2;
import Y.ACListenerS35S0200000_22;
import Y.ACListenerS564S0100000_44;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarColorOptExperiment;
import com.ss.android.ugc.aweme.feed.experiment.ChapterPanelPresentOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterLaunchConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.ugc.aweme.ChapterBarColorInfo;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.RecommendChapterInfo;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes40.dex */
public final class ChapterRecommendListDialogFragment extends DuxBasicPanelFragment {
    public static final C19UX Companion = new C19UX();
    public Aweme aweme;
    public View btnDirectUse;
    public View btnGoEdit;
    public int currentSelectedIndex;
    public Disposable dispose;
    public long enterTime;
    public LinearLayout llChapterTabs;
    public List<C19UQ> originChapterList;
    public List<C19UQ> recommendChapterList;
    public Function2<? super Boolean, ? super C1075280dyl, Unit> updateCallback;
    public VideoItemParams videoItemParams;
    public C19UW vpAdapter;
    public ViewPager vpContent;
    public final List<C942550aWg> chapterListBeans = new ArrayList();
    public final C1075280dyl chapterDialogDismissBean = new C1075280dyl(3);

    @JvmStatic
    public static final ChapterRecommendListDialogFragment show(FragmentManager fragmentManager, VideoItemParams videoItemParams, List<C19UQ> list, List<C19UQ> list2, Function2<? super Boolean, ? super C1075280dyl, Unit> function2) {
        Companion.getClass();
        return C19UX.LIZ(fragmentManager, videoItemParams, list, list2, function2);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/chapter/ChapterRecommendListDialogFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChapterRecommendListDialogFragment";
    }

    public final Disposable getDispose() {
        return this.dispose;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        BottomSheetDialog bottomSheetDialog;
        super.onResume();
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null) {
            bottomSheetDialog.getBehavior().f7510m = false;
        }
    }

    private final String getChapterType() {
        Integer numValueOf;
        RecommendChapterInfo recommendChapterInfo;
        Aweme aweme = this.aweme;
        if (aweme != null && (recommendChapterInfo = aweme.recommendChapterInfo) != null) {
            numValueOf = Integer.valueOf(recommendChapterInfo.chapterRecommendSource);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                return ProfileManager.VERSION;
            }
            if (numValueOf.intValue() == 2) {
                return "2";
            }
            return "";
        }
        return "";
    }

    private final void initBottomBar() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cil);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.btnGoEdit = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = getView();
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.chb);
        }
        this.btnDirectUse = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.btnGoEdit;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS35S0200000_22(view3, this, 22));
        }
        View view4 = this.btnDirectUse;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS35S0200000_22(view4, this, 23));
        }
    }

    private final void initViewPager() throws Resources.NotFoundException {
        ViewPager viewPager;
        View view = getView();
        if (view != null) {
            viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dc9);
        } else {
            viewPager = null;
        }
        this.vpContent = viewPager;
        if (viewPager != null) {
            viewPager.setCurrentItem(this.currentSelectedIndex, false);
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        C19UW c19uw = new C19UW(childFragmentManager, this.chapterListBeans, this.videoItemParams);
        this.vpAdapter = c19uw;
        ViewPager viewPager2 = this.vpContent;
        if (viewPager2 != null) {
            viewPager2.setAdapter(c19uw);
        }
    }

    public final void showDoubleBackDialog() {
        Context context = getContext();
        if (context != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            duxAlertDialogBuilder.title(R.string.__res_0x7f11119f);
            duxAlertDialogBuilder.message(R.string.__res_0x7f11119e);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f1111a3, new DialogInterface.OnClickListener() { // from class: X.19Uh
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f1111a4, new ACListenerS564S0100000_44(this, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.show();
        }
    }

    private final void initHeader() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewLIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        BasicPanelHeader panelHeader = getPanelHeader();
        if (panelHeader != null && (viewLIZLLL = panelHeader.LIZLLL()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZLLL, R.id.j70)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_cancel)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this, 501));
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.moy)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 502));
        }
    }

    public final void gotoEditChapter() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Activity activityP;
        Aweme aweme;
        List arrayList;
        String eventType;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (activityP = interfaceC1659530tB6.getActivityP()) != null && (aweme = this.aweme) != null) {
            String str = null;
            IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
            RecommendChapterInfo recommendChapterInfo = aweme.recommendChapterInfo;
            if (recommendChapterInfo == null || (arrayList = recommendChapterInfo.recommendChapterList) == null) {
                arrayList = new ArrayList();
            }
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
                eventType = "";
            }
            RecommendChapterInfo recommendChapterInfo2 = aweme.recommendChapterInfo;
            if (recommendChapterInfo2 != null) {
                str = recommendChapterInfo2.chapterAbstract;
            }
            iAVPublishServicePublishService.startEditAwemeChapterPage(activityP, new ChapterLaunchConfig(arrayList, "chapter_recommend", eventType, str, true, null, null), aweme, new IAVPublishService.ReeditChapterCallback() { // from class: X.19UZ
                @Override // com.ss.android.ugc.aweme.services.video.IAVPublishService.ReeditChapterCallback
                public final void onReedit(List<ChapterInfo> list, String str2, Integer num, List<ChapterBarColorInfo> list2, int i) {
                    if (i == -1 && list != null && !list.isEmpty()) {
                        this.LIZ.editChapterSuccess(list, str2, num, list2);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[PHI: r5
      0x0070: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:18:0x0056, B:16:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void useRecommendChapterDirectly() {
        /*
            r9 = this;
            java.util.List<X.19UQ> r1 = r9.recommendChapterList
            if (r1 == 0) goto L79
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r1.iterator()
        L13:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r2 = r3.next()
            X.19UQ r2 = (X.C19UQ) r2
            com.ss.ugc.aweme.ChapterInfo r1 = new com.ss.ugc.aweme.ChapterInfo
            r1.<init>()
            java.lang.String r0 = r2.LJ
            r1.desc = r0
            int r0 = r2.LJFF
            r1.timestamp = r0
            java.lang.String r0 = r2.LJII
            r1.url = r0
            java.lang.String r0 = r2.LJIIIIZZ
            r1.detail = r0
            java.util.List<com.ss.ugc.aweme.ChapterPoint> r0 = r2.LJIIIZ
            r1.points = r0
            r4.add(r1)
            goto L13
        L3c:
            io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.feed.chapter.ChapterUtil.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.aweme
            r2 = 0
            if (r0 == 0) goto L77
            java.lang.String r3 = r0.getAid()
        L47:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r9.aweme
            java.lang.String r7 = ""
            if (r1 == 0) goto L55
            com.ss.ugc.aweme.RecommendChapterInfo r0 = r1.recommendChapterInfo
            if (r0 == 0) goto L55
            java.lang.String r5 = r0.chapterAbstract
            if (r5 != 0) goto L70
        L55:
            r5 = r7
            if (r1 != 0) goto L70
            r6 = r2
        L59:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.aweme
            if (r0 == 0) goto L5f
            java.util.List<com.ss.ugc.aweme.ChapterBarColorInfo> r2 = r0.chapterBarColor
        L5f:
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r2)
            if (r0 == 0) goto L66
            r7 = r0
        L66:
            kotlin.jvm.internal.ALambdaS620S0200000_44 r8 = new kotlin.jvm.internal.ALambdaS620S0200000_44
            r0 = 7
            r8.<init>(r9, r4, r0)
            com.ss.android.ugc.aweme.feed.chapter.ChapterUtil.LJIIIIZZ(r3, r4, r5, r6, r7, r8)
            return
        L70:
            int r0 = r1.chapterType
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            goto L59
        L77:
            r3 = r2
            goto L47
        L79:
            r0 = -1
            r9.updateServerChapterDirectlyFail(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.chapter.ChapterRecommendListDialogFragment.useRecommendChapterDirectly():void");
    }

    private final void initChapterData() {
        Aweme aweme;
        String str;
        Aweme aweme2;
        RecommendChapterInfo recommendChapterInfo;
        String str2;
        String str3;
        RecommendChapterInfo recommendChapterInfo2;
        this.chapterListBeans.clear();
        List<C942550aWg> list = this.chapterListBeans;
        ArrayList arrayList = new ArrayList();
        Disposable disposable = ChapterUtil.LIZ;
        String str4 = null;
        if (ChapterUtil.LJII(this.aweme) && (aweme2 = this.aweme) != null && (recommendChapterInfo = aweme2.recommendChapterInfo) != null && (str2 = recommendChapterInfo.chapterAbstract) != null && str2.length() != 0) {
            C19UV c19uv = new C19UV();
            Aweme aweme3 = this.aweme;
            if (aweme3 != null && (recommendChapterInfo2 = aweme3.recommendChapterInfo) != null) {
                str3 = recommendChapterInfo2.chapterAbstract;
            } else {
                str3 = null;
            }
            c19uv.LIZJ = str3;
            arrayList.add(c19uv);
        }
        List<C19UQ> list2 = this.recommendChapterList;
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        list.add(new C942550aWg("优化后", "new", arrayList));
        List<C942550aWg> list3 = this.chapterListBeans;
        ArrayList arrayList2 = new ArrayList();
        if (ChapterUtil.LJII(this.aweme) && (aweme = this.aweme) != null && (str = aweme.chapterAbstract) != null && str.length() != 0) {
            C19UV c19uv2 = new C19UV();
            Aweme aweme4 = this.aweme;
            if (aweme4 != null) {
                str4 = aweme4.chapterAbstract;
            }
            c19uv2.LIZJ = str4;
            arrayList2.add(c19uv2);
        }
        List<C19UQ> list4 = this.originChapterList;
        if (list4 != null) {
            arrayList2.addAll(list4);
        }
        list3.add(new C942550aWg("原版内容", "old", arrayList2));
    }

    private final void initChapterTab() {
        LinearLayout linearLayout;
        View view = getView();
        if (view != null && (linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pey)) != null) {
            linearLayout.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            Iterator<T> it = this.chapterListBeans.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
                layoutParams.weight = 1.0f;
                TextView textView = new TextView(linearLayout.getContext());
                textView.setText(this.chapterListBeans.get(i).LIZ);
                boolean z = true;
                textView.setTextSize(1, 15.0f);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.TextPrimary));
                float f = 8;
                textView.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                textView.setGravity(17);
                textView.setBackground(textView.getResources().getDrawable(R.drawable.__res_0x7f080a99));
                if (i != this.currentSelectedIndex) {
                    z = false;
                }
                textView.setSelected(z);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS1S0201000_2(i, textView, this, 23));
                linearLayout.addView(textView, layoutParams);
                i = i2;
            }
        } else {
            linearLayout = null;
        }
        this.llChapterTabs = linearLayout;
    }

    public final void setDispose(Disposable disposable) {
        this.dispose = disposable;
    }

    public final void setVideoItemParams(VideoItemParams videoItemParams) {
        Aweme aweme;
        this.videoItemParams = videoItemParams;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        this.aweme = aweme;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        setInterceptDialogCancelCallback(new ALambdaS875S0100000_44(this, 294));
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.windowAnimations = R.style.__res_0x7f12068c;
        }
        return dialogOnCreateDialog;
    }

    public final void updateServerChapterDirectlyFail(int i) {
        String aid;
        SettingsManager settingsManager = SettingsManager.getInstance();
        boolean booleanValue = true;
        if (settingsManager != null) {
            booleanValue = settingsManager.getBooleanValue("chapter_custom_error_toast", true);
        }
        if (booleanValue && i == 2) {
            Aweme aweme = this.aweme;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (C2039407s5.LIZIZ(aid) >= 2) {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), getResources().getString(R.string.__res_0x7f1111f0));
            } else {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), getResources().getString(R.string.__res_0x7f1111ef));
            }
            Aweme aweme2 = this.aweme;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            C2039407s5.LIZ(aid2);
            return;
        }
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), getResources().getString(R.string.__res_0x7f1111ef));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String eventType;
        super.onCreate(bundle);
        AhaUtil.Companion.getClass();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        int iLIZ = C829940WaL.LIZ(contextRequireContext, R.color.BGPrimary);
        setAdaptNavBarColor(true);
        setFloatHeader(true);
        setNavBarColor(Integer.valueOf(iLIZ));
        setBackgroundDimEnable(false);
        setExpandable(false);
        setAutoSwitchDayNight(true);
        setFixedPanelHeight(true);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        int iLIZ2 = C553640Lgl.LIZ(contextRequireContext2);
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        int iMax = Math.max(iLIZ2, C553640Lgl.LIZIZ(contextRequireContext3));
        if (ChapterPanelPresentOptExperiment.LIZ()) {
            setMaxPanelHeight((int) (iMax * 0.73d));
        } else {
            setMaxPanelHeight((int) (iMax * 0.7f));
        }
        setOnDialogBackPressCallback(new ALambdaS875S0100000_44(this, 293));
        Context contextRequireContext4 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
        setPanelHeader(new C831970Wdc(contextRequireContext4, false));
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        String aid = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        c21588019Tv.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_suggestion_detail_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterAiRecommendDialogShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateServerChapterDirectlySuccess(List<? extends ChapterInfo> list) {
        String eventType;
        Aweme aweme;
        String aid;
        String str;
        List<ChapterBarColorInfo> list2;
        Aweme aweme2 = this.aweme;
        if (aweme2 != null) {
            aweme2.chapterList = list;
        }
        String aid2 = null;
        if (aweme2 != null) {
            RecommendChapterInfo recommendChapterInfo = aweme2.recommendChapterInfo;
            if (recommendChapterInfo != null) {
                str = recommendChapterInfo.chapterAbstract;
            } else {
                str = null;
            }
            aweme2.chapterAbstract = str;
            RecommendChapterInfo recommendChapterInfo2 = aweme2.recommendChapterInfo;
            if (recommendChapterInfo2 != null) {
                list2 = recommendChapterInfo2.chapterBarColor;
            } else {
                list2 = null;
            }
            aweme2.chapterBarColor = list2;
            aweme2.recommendChapterInfo = null;
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            iAwemeServiceLJIJI.LLIIIZ(this.aweme);
        }
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), getResources().getString(R.string.__res_0x7f1111f1));
        dismiss();
        this.chapterDialogDismissBean.LIZ = 1;
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme3 = this.aweme;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        String chapterType = getChapterType();
        c21588019Tv.getClass();
        C21588019Tv.LJIILJJIL(eventType, aid2, chapterType, "3");
        Function2<? super Boolean, ? super C1075280dyl, Unit> function2 = this.updateCallback;
        if (function2 != null) {
            function2.invoke(Boolean.TRUE, this.chapterDialogDismissBean);
        }
        if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable() && (aweme = this.aweme) != null && (aid = aweme.getAid()) != null) {
            Aweme aweme4 = this.aweme;
            if (aweme4 != null && aweme4.chapterType == 1) {
                EventBusWrapper.post(new C09AM(aid, true, true));
            } else {
                EventBusWrapper.post(new C09AM(aid, false, true));
            }
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        DuxBasePanelDialog duxBasePanelDialog;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.enterTime = System.currentTimeMillis();
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (duxBasePanelDialog = (DuxBasePanelDialog) dialog) != null) {
            RadiusLayout contentContainer = duxBasePanelDialog.getContentContainer();
            if (contentContainer != null) {
                ViewExKt.updateLayout(contentContainer, -100, -1);
            }
            BottomSheetBehavior<FrameLayout> behavior = duxBasePanelDialog.getBehavior();
            Intrinsics.checkNotNullExpressionValue(behavior, "getBehavior(...)");
            behavior.N = true;
        }
        initHeader();
        initChapterData();
        initChapterTab();
        initViewPager();
        initBottomBar();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1f0c, viewGroup, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void editChapterSuccess(List<? extends ChapterInfo> list, String str, Integer num, List<ChapterBarColorInfo> list2) {
        String eventType;
        Aweme aweme;
        String aid;
        List<ChapterBarColorInfo> mutableList;
        Aweme aweme2 = this.aweme;
        if (aweme2 != null) {
            aweme2.chapterList = list;
            aweme2.chapterAbstract = str;
            Intrinsics.checkNotNull(num);
            aweme2.chapterType = num.intValue();
        }
        Aweme aweme3 = this.aweme;
        String aid2 = null;
        if (aweme3 != null) {
            if (list2 != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
            } else {
                mutableList = null;
            }
            aweme3.chapterBarColor = mutableList;
        }
        Aweme aweme4 = this.aweme;
        if (aweme4 != null) {
            aweme4.recommendChapterInfo = null;
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            iAwemeServiceLJIJI.LLIIIZ(this.aweme);
        }
        dismiss();
        this.chapterDialogDismissBean.LIZ = 2;
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), getResources().getString(R.string.__res_0x7f1111f1));
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme5 = this.aweme;
        if (aweme5 != null) {
            aid2 = aweme5.getAid();
        }
        String chapterType = getChapterType();
        c21588019Tv.getClass();
        C21588019Tv.LJIILJJIL(eventType, aid2, chapterType, "4");
        Function2<? super Boolean, ? super C1075280dyl, Unit> function2 = this.updateCallback;
        if (function2 != null) {
            function2.invoke(Boolean.TRUE, this.chapterDialogDismissBean);
        }
        if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable() && (aweme = this.aweme) != null && (aid = aweme.getAid()) != null) {
            Aweme aweme6 = this.aweme;
            if (aweme6 != null && aweme6.chapterType == 1) {
                EventBusWrapper.post(new C09AM(aid, true, true));
            } else {
                EventBusWrapper.post(new C09AM(aid, false, true));
            }
        }
    }
}
