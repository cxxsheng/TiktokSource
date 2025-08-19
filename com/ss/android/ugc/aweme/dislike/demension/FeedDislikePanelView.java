package com.ss.android.ugc.aweme.dislike.demension;

import X.C0UGV;
import X.C0XNL;
import X.C2054307uU;
import X.C224000mx;
import X.C840470WrK;
import X.C840480WrL;
import X.C840520WrP;
import X.InterfaceC840450WrI;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.selection.DuxMultiSelectionPanelView;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel;
import com.ss.android.ugc.aweme.dislike.demension.FeedDislikePanelView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.ugc.aweme.DislikeDimensionStruct;
import com.ss.ugc.aweme.DislikeEntityStruct;
import com.ss.ugc.aweme.DislikeStructOpt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class FeedDislikePanelView extends DuxMultiSelectionPanelView {
    public static final /* synthetic */ int z = 0;
    public final Context s;

    /* renamed from: t, reason: collision with root package name */
    public final Aweme f9560t;
    public final PanelViewType u;
    public final String v;
    public final FeedDislikeDuxBasicPanel w;
    public final Lazy x;
    public final DmtStatusView y;

    public final C0UGV getMViewModel() {
        return (C0UGV) this.x.getValue();
    }

    @Override // com.bytedance.dux.selection.DuxMultiSelectionPanelView, com.bytedance.dux.selection.DuxSelectionPanelView
    public final void LJ() {
        boolean z2;
        LJI();
        if (C840470WrK.LIZ.LIZJ().length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            setScrollViewHeight(((int) (ScreenUtil.INSTANCE.getScreenHeight() * 0.73d)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 286, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (getItemViews().size() > 4) {
                boolean z3 = C224000mx.LIZ;
                if (C224000mx.LIZ) {
                    LJII();
                    return;
                }
                return;
            }
            return;
        }
        if (getItemViews().size() > 4) {
            boolean z4 = C224000mx.LIZ;
            if (C224000mx.LIZ) {
                LJII();
                setScrollViewHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ReportExperiment.MASK_REPORT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            } else {
                setScrollViewHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 265, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
        }
        setScrollViewHeight(-2);
    }

    @Override // com.bytedance.dux.selection.DuxMultiSelectionPanelView, com.bytedance.dux.selection.DuxSelectionPanelView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dis1.demension.FeedDislikePanelView", "com_ss_android_ugc_aweme_dislike_demension_FeedDislikePanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public final void LJIIIIZZ(List<DislikeStructOpt> customList) {
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        List<String> urlList;
        InterfaceC840450WrI c840520WrP;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(customList, "customList");
        Aweme aweme = this.f9560t;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        List<DislikeDimensionStruct> list = aweme.dislikeDimensionList;
        C2054307uU c2054307uU = 0;
        c2054307uU = 0;
        if (list == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (DislikeDimensionStruct dislikeDimensionStruct : list) {
                List<DislikeEntityStruct> list2 = dislikeDimensionStruct.entitys;
                if (list2 != null) {
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        String str2 = ((DislikeEntityStruct) it.next()).text;
                        UrlModel urlModel = dislikeDimensionStruct.icon;
                        if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
                            str = urlList.get(0);
                        } else {
                            str = null;
                        }
                        arrayList2.add(Boolean.valueOf(arrayList.add(new DuxSelectionPanelView.SelectionItemData(c2054307uU, str2, str, 8))));
                    }
                } else {
                    arrayList2 = null;
                }
                arrayList3.add(arrayList2);
            }
            if (arrayList.isEmpty()) {
                arrayList = new ArrayList();
            }
        }
        int i = C840480WrL.LIZ[this.u.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    FeedDislikeDuxBasicPanel feedDislikeDuxBasicPanel = this.w;
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                        c2054307uU = (C2054307uU) ViewModelProviders.of(fragmentActivity).get(C2054307uU.class);
                    }
                    c840520WrP = new C840520WrP(feedDislikeDuxBasicPanel, c2054307uU);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                c840520WrP = new InterfaceC840450WrI() { // from class: X.0WqF
                    @Override // X.InterfaceC840450WrI
                    public final void LIZLLL(Context context, FeedDislikePanelView panelView, List itemList) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(panelView, "panelView");
                        Intrinsics.checkNotNullParameter(itemList, "itemList");
                        panelView.setIconLoader(new InterfaceC839360WpX() { // from class: X.0WpR
                            @Override // X.InterfaceC839360WpX
                            public final void LIZ(final DuxImageView iconImageView, DuxSelectionPanelView.SelectionItemData data, Context context2) {
                                Intrinsics.checkNotNullParameter(iconImageView, "iconImageView");
                                Intrinsics.checkNotNullParameter(data, "data");
                                Intrinsics.checkNotNullParameter(context2, "context");
                                if (data.LIZIZ() != null) {
                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) data.LIZIZ());
                                    lightenImageRequestBuilderLoad.with(context2);
                                    lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0LkO
                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onFailed(Throwable th) {
                                        }

                                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                        public final void onCompleted(Bitmap bitmap) {
                                            if (bitmap != null) {
                                                iconImageView.setImageBitmap(bitmap);
                                            }
                                        }
                                    });
                                } else {
                                    if (data.LIZ() == null) {
                                        return;
                                    }
                                    iconImageView.setImageDrawable(data.LIZ());
                                }
                            }
                        });
                        panelView.setItems(itemList);
                    }

                    @Override // X.InterfaceC840450WrI
                    public final void LIZ(Context context, FeedDislikePanelView panelView, FeedDislikeDuxBasicPanel dislikeDuxBasicPanel) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(panelView, "panelView");
                        Intrinsics.checkNotNullParameter(dislikeDuxBasicPanel, "dislikeDuxBasicPanel");
                        final C1052603xJ c1052603xJ = new C1052603xJ(context, null);
                        ((TextView) c1052603xJ.D1(R.id.cqo)).setText("提交");
                        c1052603xJ.D1(R.id.cqo).setAlpha(0.34f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1052603xJ.D1(R.id.cqo), new ACListenerS16S0200000_2(panelView, dislikeDuxBasicPanel, 443));
                        DuxSelectionPanelView.LIZIZ(panelView, c1052603xJ);
                        panelView.setOnMultiItemSelectListener(new InterfaceC839320WpT() { // from class: X.0WqE
                            @Override // X.InterfaceC839320WpT
                            public final void LIZIZ() {
                            }

                            @Override // X.InterfaceC839320WpT
                            public final void LIZ(List<? extends DuxSelectionPanelItemView> views, List<Integer> positions) {
                                Intrinsics.checkNotNullParameter(views, "views");
                                Intrinsics.checkNotNullParameter(positions, "positions");
                                if (!positions.isEmpty()) {
                                    TextView textView = (TextView) c1052603xJ.D1(R.id.cqo);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("提交（");
                                    sb.append(((ArrayList) positions).size());
                                    sb.append((char) 65289);
                                    textView.setText(StringBuilderCache.release(sb));
                                    c1052603xJ.D1(R.id.cqo).setAlpha(1.0f);
                                    return;
                                }
                                ((TextView) c1052603xJ.D1(R.id.cqo)).setText("提交");
                                c1052603xJ.D1(R.id.cqo).setAlpha(0.34f);
                            }
                        });
                    }

                    @Override // X.InterfaceC840450WrI
                    public final View LIZIZ(Aweme aweme2, Context context, FeedDislikePanelView panelView) {
                        UrlModel originCover;
                        List<String> urlList2;
                        Intrinsics.checkNotNullParameter(aweme2, "aweme");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(panelView, "panelView");
                        String str3 = null;
                        final View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0846, (ViewGroup) null);
                        Video video = aweme2.getVideo();
                        if (video != null && (originCover = video.getOriginCover()) != null && (urlList2 = originCover.getUrlList()) != null) {
                            str3 = urlList2.get(0);
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str3);
                        lightenImageRequestBuilderLoad.with(context);
                        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0Vq3
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(Bitmap bitmap) {
                                if (bitmap != null) {
                                    ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f85)).setImageBitmap(bitmap);
                                }
                            }
                        });
                        panelView.showDividers(false);
                        return viewInflate;
                    }

                    @Override // X.InterfaceC840450WrI
                    public final View LIZJ(Context context, String eventType, FeedDislikePanelView panelView, List<DislikeStructOpt> list3) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        Intrinsics.checkNotNullParameter(panelView, "panelView");
                        return null;
                    }
                };
            }
        } else {
            c840520WrP = new InterfaceC840450WrI() { // from class: X.0WqG
                @Override // X.InterfaceC840450WrI
                public final void LIZLLL(Context context, FeedDislikePanelView panelView, List itemList) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(panelView, "panelView");
                    Intrinsics.checkNotNullParameter(itemList, "itemList");
                    panelView.setIconLoader(new InterfaceC839360WpX() { // from class: X.0WpQ
                        @Override // X.InterfaceC839360WpX
                        public final void LIZ(final DuxImageView iconImageView, DuxSelectionPanelView.SelectionItemData data, Context context2) {
                            Intrinsics.checkNotNullParameter(iconImageView, "iconImageView");
                            Intrinsics.checkNotNullParameter(data, "data");
                            Intrinsics.checkNotNullParameter(context2, "context");
                            if (data.LIZIZ() != null) {
                                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) data.LIZIZ());
                                lightenImageRequestBuilderLoad.with(context2);
                                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0LkN
                                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                    public final void onFailed(Throwable th) {
                                    }

                                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                    public final void onCompleted(Bitmap bitmap) {
                                        if (bitmap != null) {
                                            iconImageView.setImageBitmap(bitmap);
                                        }
                                    }
                                });
                            } else {
                                if (data.LIZ() == null) {
                                    return;
                                }
                                iconImageView.setImageDrawable(data.LIZ());
                            }
                        }
                    });
                    panelView.setItems(itemList);
                }

                @Override // X.InterfaceC840450WrI
                public final void LIZ(Context context, FeedDislikePanelView panelView, FeedDislikeDuxBasicPanel dislikeDuxBasicPanel) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(panelView, "panelView");
                    Intrinsics.checkNotNullParameter(dislikeDuxBasicPanel, "dislikeDuxBasicPanel");
                    final C08S6 c08s6 = new C08S6(context);
                    c08s6.getBtnNegative().setText("以后再说");
                    c08s6.getBtnPositive().setText("确定");
                    c08s6.getBtnPositive().setAlpha(0.34f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08s6.getBtnNegative(), new ACListenerS40S0100000_2(dislikeDuxBasicPanel, 1895));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08s6.getBtnPositive(), new ACListenerS16S0200000_2(panelView, dislikeDuxBasicPanel, 442));
                    c08s6.a.LIZ(R.style.__res_0x7f1203a7);
                    InterfaceC839320WpT interfaceC839320WpT = new InterfaceC839320WpT() { // from class: X.0WqH
                        @Override // X.InterfaceC839320WpT
                        public final void LIZIZ() {
                        }

                        @Override // X.InterfaceC839320WpT
                        public final void LIZ(List<? extends DuxSelectionPanelItemView> views, List<Integer> positions) {
                            Intrinsics.checkNotNullParameter(views, "views");
                            Intrinsics.checkNotNullParameter(positions, "positions");
                            if (!positions.isEmpty()) {
                                DuxButton btnPositive = c08s6.getBtnPositive();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("确定（");
                                sb.append(((ArrayList) positions).size());
                                sb.append((char) 65289);
                                btnPositive.setText(StringBuilderCache.release(sb));
                                c08s6.getBtnPositive().setAlpha(1.0f);
                                return;
                            }
                            c08s6.getBtnPositive().setText("确定");
                            c08s6.getBtnPositive().setAlpha(0.34f);
                        }
                    };
                    panelView.getClass();
                    panelView.setOnMultiItemSelectListener(interfaceC839320WpT);
                    DuxSelectionPanelView.LIZIZ(panelView, c08s6);
                }

                @Override // X.InterfaceC840450WrI
                public final View LIZIZ(Aweme aweme2, Context context, FeedDislikePanelView panelView) {
                    String str3;
                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(panelView, "panelView");
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0843, (ViewGroup) null);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1lv_res_0x7f0ab39c);
                    if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                        str3 = "反馈成功，将减少此类视频推荐";
                    } else {
                        str3 = "反馈成功";
                    }
                    textView.setText(str3);
                    TextView textView2 = new TextView(context);
                    textView2.setText("屏蔽具体内容");
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(panelView, R.id.jqf);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).addView(textView2, layoutParams);
                    return viewInflate;
                }

                @Override // X.InterfaceC840450WrI
                public final View LIZJ(Context context, String eventType, FeedDislikePanelView panelView, List<DislikeStructOpt> list3) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    Intrinsics.checkNotNullParameter(panelView, "panelView");
                    return null;
                }
            };
        }
        View viewLIZIZ = c840520WrP.LIZIZ(this.f9560t, this.s, this);
        c840520WrP.LIZLLL(this.s, this, arrayList);
        View viewLIZJ = c840520WrP.LIZJ(this.s, this.v, this, customList);
        c840520WrP.LIZ(this.s, this, this.w);
        if (viewLIZIZ != null) {
            addView(viewLIZIZ, 0);
        }
        if (viewLIZJ != null) {
            addView(viewLIZJ, 1);
        }
    }

    public FeedDislikePanelView(Context context, Aweme aweme, PanelViewType panelViewType, String str, FeedDislikeDuxBasicPanel feedDislikeDuxBasicPanel) {
        super(context);
        this.s = context;
        this.f9560t = aweme;
        this.u = panelViewType;
        this.v = str;
        this.w = feedDislikeDuxBasicPanel;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 315));
        this.y = new DmtStatusView(context);
    }
}
