package com.ss.android.ugc.aweme.base.module.press;

import X.C0VSS;
import X.C0YWQ;
import X.C1181120gjT;
import X.C16EO;
import X.C21629519e6;
import X.C861140XjZ;
import X.C861570XkG;
import X.C867270XtS;
import X.C869660XxJ;
import X.C872240Y3n;
import X.C883480YeV;
import X.C890720YqB;
import X.InterfaceC1312030k8c;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.experiment.SearchExperienceOptForAlbumCardExperiment;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.base.module.press.VideoPressTapPresenter;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.discover.absettings.ClearDiggLayoutStatusOnBindMethodExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchOuterLongPressAddPlaybackRate;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.subscene.LongPressPanelSubSceneEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchVideoLongPressForGeneralExp;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDoubleTapIntervalExperiment;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class VideoPressTapPresenter extends AbsPressTapPresenter {
    public DmtToast s;
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, NitaOptAB.OPEN_ALL));

    /* renamed from: t, reason: collision with root package name */
    public final C869660XxJ f8656t = new InterfaceC1312030k8c() { // from class: X.0XxJ
        @Override // X.InterfaceC1312030k8c
        public final void LIZ(float f, float f2) {
            InterfaceC862100Xl7 interfaceC862100Xl7;
            String str;
            String strInvoke;
            String str2;
            Aweme aweme;
            SearchVideoPlayer searchVideoPlayerZk1;
            IPlayerManager iPlayerManager;
            IPlayerManager iPlayerManager2;
            int i;
            QLiveData<C860980XjJ> qLiveData;
            C860980XjJ value;
            QLiveData<Integer> qLiveData2;
            int i2;
            QLiveData<C860980XjJ> qLiveData3;
            C860980XjJ value2;
            int iRoundToInt;
            QLiveData<C860980XjJ> qLiveData4;
            C860980XjJ value3;
            String str3;
            SearchCardParams searchCardParams;
            Function0<C1660070tBy> function0;
            C1660070tBy c1660070tByInvoke;
            Bitmap bitmapLJFF;
            SearchCardParams searchCardParams2;
            int iIntValue;
            Function0<C1660070tBy> function02;
            C1660070tBy c1660070tByInvoke2;
            Integer numLJI;
            Function0<SearchSlidesPhotosAlbum> function03;
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbumInvoke;
            Function0<SearchSlidesPhotosAlbum> function04;
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbumInvoke2;
            ItemMobParam itemMobParamLIZJ;
            ItemMobParam itemMobParamLIZJ2;
            Function1<? super Aweme, String> function1;
            ItemMobParam itemMobParamLIZJ3;
            Set set;
            if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                return;
            }
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                IComplianceBusinessService iComplianceBusinessServiceBusinessService = ComplianceServiceProvider.businessService();
                Context context = this.LIZ.getView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iComplianceBusinessServiceBusinessService.showExitGuestModeDialog(context);
                return;
            }
            SearchCardParams searchCardParams3 = this.LIZ.h;
            if (searchCardParams3 != null && (set = (Set) searchCardParams3.f8616O.getValue()) != null && (!(set instanceof Collection) || !set.isEmpty())) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC860870Xj8) it.next()).C(f, f2)) {
                        return;
                    }
                }
            }
            SearchCardParams searchCardParams4 = this.LIZ.h;
            if (searchCardParams4 == null || !searchCardParams4.N) {
                return;
            }
            String aid = null;
            if (searchCardParams4 != null && searchCardParams4.f8617m != null && searchCardParams4 != null && (interfaceC862100Xl7 = searchCardParams4.a) != null && interfaceC862100Xl7.fragment() != null) {
                SearchCardParams searchCardParams5 = this.LIZ.h;
                String str4 = "";
                if (searchCardParams5 == null || (itemMobParamLIZJ3 = searchCardParams5.LIZJ()) == null || (str = itemMobParamLIZJ3.LJIIL) == null) {
                    str = "";
                }
                SearchCardParams searchCardParams6 = this.LIZ.h;
                if (searchCardParams6 == null || (itemMobParamLIZJ2 = searchCardParams6.LIZJ()) == null || (function1 = itemMobParamLIZJ2.LJIL) == null || (strInvoke = function1.invoke(this.LIZ.getAweme())) == null) {
                    strInvoke = "";
                }
                VideoPressTapPresenter videoPressTapPresenter = this.LIZ;
                SearchCardParams searchCardParams7 = videoPressTapPresenter.h;
                if (searchCardParams7 != null) {
                    LongPressDialogMobBean longPressDialogMobBean = new LongPressDialogMobBean(0);
                    longPressDialogMobBean.LJII(str);
                    SearchCardParams searchCardParams8 = videoPressTapPresenter.h;
                    if (searchCardParams8 == null || (itemMobParamLIZJ = searchCardParams8.LIZJ()) == null || (str2 = itemMobParamLIZJ.LJFF) == null) {
                        str2 = "";
                    }
                    longPressDialogMobBean.LJIIIIZZ(str2);
                    longPressDialogMobBean.LJIIIZ(strInvoke);
                    Context context2 = videoPressTapPresenter.getView().getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    SearchCardParams searchCardParams9 = videoPressTapPresenter.h;
                    if (searchCardParams9 != null) {
                        aweme = searchCardParams9.f8617m;
                    } else {
                        aweme = null;
                    }
                    Intrinsics.checkNotNull(aweme);
                    Fragment fragment = searchCardParams7.a.fragment();
                    String eventType = searchCardParams7.getEventType();
                    if (eventType == null) {
                        eventType = "";
                    }
                    C1090860eNt c1090860eNt = new C1090860eNt(context2, aweme, fragment, eventType);
                    if (VisionSearchVideoLongPressForGeneralExp.INSTANCE.getEnable()) {
                        if (C21629519e6.LJJJIL(searchCardParams7.f8617m)) {
                            SearchCardParams searchCardParams10 = videoPressTapPresenter.h;
                            if ((searchCardParams10 != null && (function04 = searchCardParams10.L) != null && (searchSlidesPhotosAlbumInvoke2 = function04.invoke()) != null && (bitmapLJFF = searchSlidesPhotosAlbumInvoke2.LJFF()) != null) || ((searchCardParams = videoPressTapPresenter.h) != null && (function0 = searchCardParams.M) != null && (c1660070tByInvoke = function0.invoke()) != null && (bitmapLJFF = c1660070tByInvoke.LJFF()) != null)) {
                                C869670XxK.LIZ = bitmapLJFF;
                                Bundle bundle = c1090860eNt.LJII;
                                if (bundle != null) {
                                    SearchCardParams searchCardParams11 = videoPressTapPresenter.h;
                                    if ((searchCardParams11 != null && (function03 = searchCardParams11.L) != null && (searchSlidesPhotosAlbumInvoke = function03.invoke()) != null && (numLJI = searchSlidesPhotosAlbumInvoke.LJI()) != null) || ((searchCardParams2 = videoPressTapPresenter.h) != null && (function02 = searchCardParams2.M) != null && (c1660070tByInvoke2 = function02.invoke()) != null && (numLJI = c1660070tByInvoke2.LJI()) != null)) {
                                        iIntValue = numLJI.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    bundle.putInt("snapshotTimeMs", iIntValue);
                                }
                            }
                        } else {
                            SearchVideoPlayer searchVideoPlayerZk12 = C872240Y3n.LIZ(videoPressTapPresenter.getQContext().activity()).Zk1(videoPressTapPresenter.getQContext().getUiManager());
                            if (searchVideoPlayerZk12 != null) {
                                iPlayerManager2 = searchVideoPlayerZk12.LJIIIIZZ;
                            } else {
                                iPlayerManager2 = null;
                            }
                            C865370XqO c865370XqOU = videoPressTapPresenter.U();
                            if (c865370XqOU != null && (qLiveData2 = c865370XqOU.w) != null && qLiveData2.getValue() != null && iPlayerManager2 != null && ((int) iPlayerManager2.getCurrentPosition()) > 0) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPressTapPresenter.getView(), R.id._0ff_res_0x7f0aac3f);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                C869670XxK.LIZIZ = new WeakReference<>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            } else {
                                View cover = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoPressTapPresenter.getView(), R.id.b3);
                                Intrinsics.checkNotNull(cover);
                                Intrinsics.checkNotNullParameter(cover, "cover");
                                if (cover.getWidth() > 0 && cover.getHeight() > 0) {
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(cover.getWidth(), cover.getHeight(), Bitmap.Config.RGB_565);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                    cover.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                                    C869670XxK.LIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                }
                            }
                            Bundle bundle2 = c1090860eNt.LJII;
                            if (bundle2 != null) {
                                C865370XqO c865370XqOU2 = videoPressTapPresenter.U();
                                if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.g) != null && (value = qLiveData.getValue()) != null) {
                                    i = (int) value.LIZIZ;
                                } else {
                                    i = 0;
                                }
                                bundle2.putInt("snapshotTimeMs", i);
                            }
                        }
                        Bundle bundle3 = c1090860eNt.LJII;
                        if (bundle3 != null) {
                            SearchResultParam searchResultParamLJ = searchCardParams7.LJ();
                            if (searchResultParamLJ != null) {
                                str3 = searchResultParamLJ.tabName;
                            } else {
                                str3 = null;
                            }
                            bundle3.putString("search_tab_name", str3);
                        }
                        Bundle bundle4 = c1090860eNt.LJII;
                        if (bundle4 != null) {
                            C865370XqO c865370XqOU3 = videoPressTapPresenter.U();
                            if (c865370XqOU3 != null && (qLiveData4 = c865370XqOU3.g) != null && (value3 = qLiveData4.getValue()) != null) {
                                iRoundToInt = MathKt__MathJVMKt.roundToInt(((value3.LIZIZ * 1.0f) / value3.LIZJ) * 100);
                            } else {
                                iRoundToInt = 0;
                            }
                            bundle4.putInt("click_trans_video_pct", iRoundToInt);
                        }
                        Bundle bundle5 = c1090860eNt.LJII;
                        if (bundle5 != null) {
                            C865370XqO c865370XqOU4 = videoPressTapPresenter.U();
                            if (c865370XqOU4 != null && (qLiveData3 = c865370XqOU4.g) != null && (value2 = qLiveData3.getValue()) != null) {
                                i2 = (int) value2.LIZIZ;
                            } else {
                                i2 = 0;
                            }
                            bundle5.putInt("click_trans_video_time", i2);
                        }
                        Bundle bundle6 = c1090860eNt.LJII;
                        if (bundle6 != null) {
                            bundle6.putString("column_type", "single");
                        }
                    }
                    Lazy lazy = SearchOuterLongPressAddPlaybackRate.LIZ;
                    if (SearchOuterLongPressAddPlaybackRate.LIZ(searchCardParams7.f8617m) && (searchVideoPlayerZk1 = C872240Y3n.LIZ(videoPressTapPresenter.getQContext().activity()).Zk1(videoPressTapPresenter.getQContext().getUiManager())) != null && (iPlayerManager = searchVideoPlayerZk1.LJIIIIZZ) != null) {
                        Aweme aweme2 = searchCardParams7.f8617m;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        }
                        C869680XxL.LIZ = new Pair<>(aid, iPlayerManager);
                    }
                    if (SearchLongPressPanelExp.LIZ()) {
                        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
                        builder.LIZJ(searchCardParams7.f8617m);
                        String eventType2 = searchCardParams7.getEventType();
                        if (eventType2 != null) {
                            str4 = eventType2;
                        }
                        builder.LJII(str4);
                        builder.LIZ("search_result_all_cover");
                        builder.LJJJLIIL(longPressDialogMobBean);
                        Bundle bundle7 = c1090860eNt.LJII;
                        Intrinsics.checkNotNull(bundle7);
                        builder.LJIIJ(bundle7);
                        builder.LJIIJJI(MapsKt__MapsKt.mapOf(TuplesKt.to("is_inner", "0"), TuplesKt.to("search_params", MapsKt__MapsKt.mapOf(TuplesKt.to("search_id", str), TuplesKt.to("search_result_id", strInvoke)))));
                        LongPressDialogConfig longPressDialogConfig = new LongPressDialogConfig(builder);
                        LongPressPanelParams.Companion.StyleMode styleMode = LongPressPanelParams.b1;
                        LongPressPanelParams longPressPanelParamsLIZ = LongPressPanelParams.Companion.LIZ(longPressDialogConfig, LongPressPanelOccasion.STANDARD);
                        longPressPanelParamsLIZ.LJIIJ(LongPressPanelSubSceneEnum.SEARCH_OUTER);
                        LongPressPanelLauncher.launch(searchCardParams7.a.fragment(), longPressPanelParamsLIZ, (InterfaceC2238708j8<C21629419e5>) null);
                        return;
                    }
                    Bundle bundle8 = c1090860eNt.LJII;
                    if (bundle8 != null) {
                        bundle8.putString("action_page", "search_result_all_cover");
                    }
                    c1090860eNt.LJIIIIZZ = longPressDialogMobBean;
                    ShareProxyService.shareService().showSocialActionsPanel(c1090860eNt);
                }
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.base.module.press.AbsPressTapPresenter, com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        ViewGroup viewGroup;
        super.a0();
        if (!ClearDiggLayoutStatusOnBindMethodExperiment.LIZ() && (viewGroup = (ViewGroup) this.r.getValue()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Set set;
        super.onUnBind();
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (set = (Set) searchCardParams.f8616O.getValue()) != null) {
            set.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.module.press.AbsPressTapPresenter
    public final long c0(MotionEvent event) {
        long eventTime;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C21629519e6.LJJJIL(getAweme())) {
            if (SearchDoubleTapIntervalExperiment.INSTANCE.getEnable()) {
                long value = r1.getValue() - event.getEventTime();
                MotionEvent motionEvent = this.f8655m;
                if (motionEvent != null) {
                    eventTime = motionEvent.getEventTime();
                } else {
                    eventTime = 0;
                }
                return value + eventTime;
            }
        }
        return super.c0(event);
    }

    @Override // com.ss.android.ugc.aweme.base.module.press.AbsPressTapPresenter, com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.Y(model);
        ViewGroup viewGroup = (ViewGroup) this.r.getValue();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        LongPressLayout longPressLayout = (LongPressLayout) this.i.getValue();
        if (longPressLayout != null) {
            longPressLayout.setListener(this.f8656t);
        }
        C861140XjZ c861140XjZ = (C861140XjZ) this.k.getValue();
        if (c861140XjZ != null) {
            c861140XjZ.c.observe(getQContext().lifecycleOwner(), new AObjectS159S0100000_21(this, 126));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.module.press.AbsPressTapPresenter
    public final void e0(SearchCardParams searchCardParams) {
        Aweme aweme;
        DiggLayout diggLayout;
        QLiveData<Pair<Aweme, Long>> qLiveData;
        long j;
        p pVar;
        Boolean boolValueOf;
        boolean z;
        if (SearchExperienceOptForAlbumCardExperiment.LIZIZ()) {
            Aweme aweme2 = getAweme();
            if (aweme2 != null) {
                boolean zLJJJIL = C21629519e6.LJJJIL(aweme2);
                boolean zIsAd = aweme2.isAd();
                if (zLJJJIL && !zIsAd) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                f0(searchCardParams, 1);
                String str = this.a;
                Intrinsics.checkNotNullExpressionValue(str, "<get-TAG>(...)");
                C1181120gjT.LIZ(str, "[performDoubleTap] skip");
                return;
            }
        }
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null || aweme.getStatus() == null) {
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            String aid = aweme.getAid();
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            String eventType = searchCardParams.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("group_id", aid);
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
            AccountProxyService.showLogin(currentActivity, eventType, "click_like", c0vss.LIZ);
            return;
        }
        C890720YqB c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI();
        if (c890720YqBLJIIJJI != null) {
            c890720YqBLJIIJJI.LJFF(aweme.getAid());
        }
        C861140XjZ c861140XjZ = (C861140XjZ) this.k.getValue();
        if (c861140XjZ != null && (qLiveData = c861140XjZ.d) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SearchVideoPlayer searchVideoPlayerZk1 = C872240Y3n.LIZ(getQContext().activity()).Zk1(getQContext().getUiManager());
            if (searchVideoPlayerZk1 != null && (pVar = searchVideoPlayerZk1.LJIIIZ) != null) {
                j = pVar.LIZLLL;
            } else {
                j = 0;
            }
            qLiveData.setValue(new Pair<>(aweme, Long.valueOf(jCurrentTimeMillis - j)));
        }
        if (!PrivacyPermissionService.LIZIZ.LIZ(aweme) && this.f8655m != null && (diggLayout = (DiggLayout) this.r.getValue()) != null) {
            MotionEvent motionEvent = this.f8655m;
            Intrinsics.checkNotNull(motionEvent);
            float x = motionEvent.getX();
            MotionEvent motionEvent2 = this.f8655m;
            Intrinsics.checkNotNull(motionEvent2);
            diggLayout.LIZIZ(x, motionEvent2.getY());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.module.press.AbsPressTapPresenter
    public final void f0(SearchCardParams searchCardParams, int i) {
        boolean z;
        QLiveData<C861570XkG> qLiveData;
        Aweme aweme;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && aweme.isBrief) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            DmtToast dmtToast = this.s;
            if (dmtToast != null) {
                dmtToast.cancel();
            }
            DmtToast dmtToastMakeNeutralToast = DmtToast.makeNeutralToast(getView().getContext(), getView().getContext().getResources().getText(R.string.network_unavailable).toString());
            this.s = dmtToastMakeNeutralToast;
            if (dmtToastMakeNeutralToast != null) {
                dmtToastMakeNeutralToast.show();
            }
            C883480YeV.LIZ();
            return;
        }
        C867270XtS.LIZ("click_video");
        C0YWQ.LIZIZ();
        if (NoDoubleClickUtils.isDoubleClick(getView())) {
            return;
        }
        if ((searchCardParams != null && searchCardParams.k) || h.LIZ()) {
            if (!NetworkUtils.isNetworkAvailable(getView().getContext())) {
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable).show();
                return;
            }
            C861140XjZ c861140XjZ = (C861140XjZ) getQContext().vmOfManager(C861140XjZ.class);
            if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
                C861570XkG c861570XkG = new C861570XkG(null, 65535);
                c861570XkG.LIZ(SearchCardParams.EnterDetailMethod.VIDEO_INFO);
                c861570XkG.LJIILIIL = i;
                qLiveData.setValue(c861570XkG);
            }
        }
    }
}
