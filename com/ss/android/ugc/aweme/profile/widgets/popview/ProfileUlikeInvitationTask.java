package com.ss.android.ugc.aweme.profile.widgets.popview;

import X.AbstractC19824012aZ;
import X.AbstractC21647719h2;
import X.C05MP;
import X.C098S;
import X.C10TZ;
import X.C10WB;
import X.C112J;
import X.C13376055f;
import X.C14HE;
import X.C19427610sp;
import X.C19434010tr;
import X.C19434110ts;
import X.C19434310tu;
import X.C2386431INi;
import X.C429601f1;
import X.C549160LYx;
import X.C565630M0g;
import X.C828910WWw;
import X.C920003bv;
import X.DialogInterfaceOnDismissListenerC19434210tt;
import X.ViewOnClickListenerC1211204hn;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.model.AuthInfo;
import com.ss.android.ugc.aweme.profile.model.PublishPageServerConfigResponse;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.ProfileBottomTipView;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.profile.widgets.popview.ProfileUlikeInvitationTask;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes33.dex */
public final class ProfileUlikeInvitationTask extends AbstractC19824012aZ<Object> {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public static void LJFF(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_action", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qy_invite_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.widgets.popview.ProfileUlikeInvitationTask", "com.ss.android.ugc.aweme.profile.widgets.popview.ProfileUlikeInvitationTask", "mobNoticeClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.widgets.popview.ProfileUlikeInvitationTask$runAsyncTask$1", f = "ProfileUlikeInvitationRegistry.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.widgets.popview.ProfileUlikeInvitationTask$runAsyncTask$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileUlikeInvitationTask.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Integer numLIZ;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String strLIZIZ = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                ProfileUlikeInvitationTask$runAsyncTask$1$res$1 profileUlikeInvitationTask$runAsyncTask$1$res$1 = new ProfileUlikeInvitationTask$runAsyncTask$1$res$1(null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, profileUlikeInvitationTask$runAsyncTask$1$res$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            PublishPageServerConfigResponse publishPageServerConfigResponse = (PublishPageServerConfigResponse) obj;
            if (publishPageServerConfigResponse == null) {
                C549160LYx.LIZ(ProfileUlikeInvitationTask.this, false);
            } else {
                AuthInfo authInfoLJJLIIIJLJLI = publishPageServerConfigResponse.LJJLIIIJLJLI();
                if (authInfoLJJLIIIJLJLI != null) {
                    numLIZ = authInfoLJJLIIIJLJLI.LIZ();
                } else {
                    numLIZ = null;
                }
                AuthInfo authInfoLJJLIIIJLJLI2 = publishPageServerConfigResponse.LJJLIIIJLJLI();
                if (authInfoLJJLIIIJLJLI2 != null) {
                    strLIZIZ = authInfoLJJLIIIJLJLI2.LIZIZ();
                }
                if (numLIZ != null && numLIZ.intValue() == 3002371 && strLIZIZ != null && strLIZIZ.length() > 0) {
                    C549160LYx.LIZ(ProfileUlikeInvitationTask.this, false);
                } else {
                    C549160LYx.LIZ(ProfileUlikeInvitationTask.this, true);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Boolean boolValueOf;
        ProfileBubbleManager profileBubbleManager;
        Intrinsics.checkNotNullParameter(context, "context");
        C10TZ c10tz = C10WB.LIZIZ(context).f;
        Boolean boolValueOf2 = null;
        if (c10tz != null && (profileBubbleManager = c10tz.q) != null) {
            boolValueOf = Boolean.valueOf(profileBubbleManager.LIZIZ);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            return false;
        }
        MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
        if (myProfileGuideWidgetLIZJ != null) {
            boolValueOf2 = Boolean.valueOf(myProfileGuideWidgetLIZJ.LJIILIIL());
        }
        if (C098S.LIZIZ(boolValueOf2) || !C19434310tu.LIZJ) {
            return false;
        }
        Keva keva = C429601f1.LIZ;
        C19434010tr c19434010tr = C19434110ts.LIZ;
        Keva keva2 = C429601f1.LIZ;
        if (keva2.getInt(C429601f1.LIZ("display_count"), 0) >= c19434010tr.LIZJ() || System.currentTimeMillis() - keva2.getLong(C429601f1.LIZ("last_display_time"), 0L) <= c19434010tr.LIZLLL() * 86400000) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        FragmentManager childFragmentManager;
        final ProfileBottomTipView profileBottomTipViewLJIIJJI;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        DuxBasicPanel duxBasicPanel = null;
        if (fragmentActivityLIZJ == null) {
            return null;
        }
        if (C19434310tu.LIZ) {
            MyProfileGuideWidget myProfileGuideWidgetLIZJ = C10WB.LIZJ(context);
            if (myProfileGuideWidgetLIZJ != null) {
                profileBottomTipViewLJIIJJI = myProfileGuideWidgetLIZJ.LJIIJJI();
            } else {
                profileBottomTipViewLJIIJJI = null;
            }
            final ALambdaS844S0100000_13 aLambdaS844S0100000_13 = new ALambdaS844S0100000_13(fragmentActivityLIZJ, 661);
            if (profileBottomTipViewLJIIJJI != null) {
                C19434010tr c19434010tr = C19434110ts.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c19434010tr.LJ());
                sb.append(c19434010tr.LJFF());
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(ResUtilKt.getColor(R.color.__res_0x7f0601f4)), spannableString.length() - c19434010tr.LJFF().length(), spannableString.length(), 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, spannableString.length(), 33);
                RemoteImageView iconView = profileBottomTipViewLJIIJJI.getIconView();
                if (iconView != null) {
                    GenericDraweeHierarchy hierarchy = iconView.getHierarchy();
                    if (hierarchy != null) {
                        RoundingParams roundingParams = new RoundingParams();
                        roundingParams.setCornersRadius(PandaViewUtils.LJIIL(4.0f));
                        hierarchy.setRoundingParams(roundingParams);
                    }
                    iconView.setVisibility(0);
                    C19427610sp.LIZJ(iconView, "profile", "profile_qingyan_icon.png");
                }
                profileBottomTipViewLJIIJJI.setTipContent(spannableString);
                profileBottomTipViewLJIIJJI.setClickListener(new C05MP() { // from class: X.0WF4
                    @Override // X.C05MP
                    public final void onCloseClick() {
                        C828910WWw.LIZIZ(profileBottomTipViewLJIIJJI);
                        this.getClass();
                        ProfileUlikeInvitationTask.LJFF("close");
                    }

                    @Override // X.C05MP
                    public final void onItemClick() {
                        aLambdaS844S0100000_13.invoke();
                        C828910WWw.LIZIZ(profileBottomTipViewLJIIJJI);
                        this.getClass();
                        ProfileUlikeInvitationTask.LJFF("go_see");
                    }
                });
                profileBottomTipViewLJIIJJI.LIZIZ(20.0f, 20.0f, 16.0f, 11.0f);
                ViewGroup.LayoutParams layoutParams = profileBottomTipViewLJIIJJI.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    int i = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    Context context2 = profileBottomTipViewLJIIJJI.getContext();
                    c14he.getClass();
                    marginLayoutParams.bottomMargin = C14HE.LJFF(context2) + PandaViewUtils.LJIIL(4.0f);
                }
                C2386431INi.LIZ(profileBottomTipViewLJIIJJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(profileBottomTipViewLJIIJJI.getContext(), R.color.__res_0x7f06012a), PandaViewUtils.LJIIL(12.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(profileBottomTipViewLJIIJJI.getContext(), R.color.__res_0x7f06000c), PandaViewUtils.LJIIL(8.0f), PandaViewUtils.LJIIL(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(profileBottomTipViewLJIIJJI.getContext(), R.color.LineReverse2));
                C828910WWw.LIZ(profileBottomTipViewLJIIJJI);
                Keva keva = C429601f1.LIZ;
                keva.storeInt(C429601f1.LIZ("display_count"), keva.getInt(C429601f1.LIZ("display_count"), 0) + 1);
                keva.storeLong(C429601f1.LIZ("last_display_time"), System.currentTimeMillis());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_qy_invite_toast", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.widgets.popview.ProfileUlikeInvitationTask", "com.ss.android.ugc.aweme.profile.widgets.popview.ProfileUlikeInvitationTask", "mobDiaLogOrNoticeShow", "(Ljava/lang/String;)V", "0");
            }
            if (myProfileGuideWidgetLIZJ == null) {
                return null;
            }
            return myProfileGuideWidgetLIZJ.LJIIJJI();
        }
        if (C19434310tu.LIZIZ) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityLIZJ);
            if (Intrinsics.areEqual(abstractC21647719h2LIZ.j, "USER") && Intrinsics.areEqual(abstractC21647719h2LIZ.getCurrentPagerName(), "page_feed")) {
                C13376055f.LIZ.getClass();
                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(fragmentActivityLIZJ, 0);
                DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(fragmentActivityLIZJ, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
                duxInfoPanelDoubleBtnActionView.configLeftBtn("不感兴趣", new View.OnClickListener() { // from class: X.055d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC13374055d.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC13374055d viewOnClickListenerC13374055d, View view) {
                        String simpleName;
                        viewOnClickListenerC13374055d.getClass();
                        if (!NoDoubleClickUtils.isDoubleClick(view)) {
                            DuxBasicPanel duxBasicPanel2 = C13376055f.LIZIZ;
                            if (duxBasicPanel2 != null) {
                                duxBasicPanel2.dismiss();
                            }
                            C13376055f.LIZ.getClass();
                            C13376055f.LIZ("not_interest");
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(viewOnClickListenerC13374055d.toString());
                                sb2.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.ProfileUlikeInvitationDialog$getLeftBtnClickListener$1", "com_ss_android_ugc_aweme_profile_guide_ProfileUlikeInvitationDialog$getLeftBtnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                duxInfoPanelDoubleBtnActionView.configRightBtn(ResUtilKt.getString(R.string.__res_0x7f116dd8), new ACListenerS40S0100000_2(fragmentActivityLIZJ, 3488));
                duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxInfoPanelView.getTopBannerView(), new FrameLayout.LayoutParams(-1, DuxUnitExtensionKt.LIZJ(fragmentActivityLIZJ) / 2));
                C19427610sp.LIZJ(duxInfoPanelView.getTopBannerView(), "profile", "profile_qingyan_invitation.png");
                C19434010tr c19434010tr2 = C19434110ts.LIZ;
                duxInfoPanelView.setTitle(c19434010tr2.LIZ());
                duxInfoPanelView.setDesc(c19434010tr2.LIZIZ());
                builder.content(duxInfoPanelView);
                builder.LJIIIZ = true;
                builder.maxPanelHeight(DuxUnitExtensionKt.LIZIZ(fragmentActivityLIZJ));
                builder.allowHeaderFloating(true);
                BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivityLIZJ, null, null, false, false, 30, null);
                basicPanelDefaultHeader.setOnCloseClickListener(new View.OnClickListener() { // from class: X.055e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC13375055e.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC13375055e viewOnClickListenerC13375055e, View view) {
                        String simpleName;
                        viewOnClickListenerC13375055e.getClass();
                        DuxBasicPanel duxBasicPanel2 = C13376055f.LIZIZ;
                        if (duxBasicPanel2 != null) {
                            duxBasicPanel2.dismiss();
                        }
                        C13376055f.LIZ.getClass();
                        C13376055f.LIZ("close");
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(viewOnClickListenerC13375055e.toString());
                                sb2.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.ProfileUlikeInvitationDialog$createDialog$2$1", "com_ss_android_ugc_aweme_profile_guide_ProfileUlikeInvitationDialog$createDialog$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                basicPanelDefaultHeader.setForceSupportSwipeToClose(false);
                basicPanelDefaultHeader.LJIIIIZZ(null, null, false);
                builder.header(basicPanelDefaultHeader);
                ViewOnClickListenerC1211204hn listener = new View.OnClickListener() { // from class: X.04hn
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1211204hn.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1211204hn viewOnClickListenerC1211204hn, View view) {
                        String simpleName;
                        viewOnClickListenerC1211204hn.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(viewOnClickListenerC1211204hn.toString());
                                sb2.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.ProfileUlikeInvitationDialog$createDialog$3", "com_ss_android_ugc_aweme_profile_guide_ProfileUlikeInvitationDialog$createDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
                builder.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                builder.LJJIIZ = listener;
                DialogInterfaceOnDismissListenerC19434210tt listener2 = new DialogInterface.OnDismissListener() { // from class: X.10tt
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        EventBus.getDefault().unregister(C19433910tq.LIZ);
                    }
                };
                Intrinsics.checkNotNullParameter(listener2, "listener");
                builder.LJIIJJI = listener2;
                DuxBasicPanel duxBasicPanelBuild = builder.build();
                C13376055f.LIZIZ = duxBasicPanelBuild;
                if (duxBasicPanelBuild != null) {
                    duxBasicPanelBuild.setAutoSwitchDayNight(false);
                }
                duxBasicPanel = C13376055f.LIZIZ;
                Fragment fragmentLJ = context.LJ();
                if (fragmentLJ != null && (childFragmentManager = fragmentLJ.getChildFragmentManager()) != null) {
                    if (duxBasicPanel != null) {
                        duxBasicPanel.show(childFragmentManager, "profile_collect_widget_dialog");
                    }
                    Keva keva2 = C429601f1.LIZ;
                    keva2.storeInt(C429601f1.LIZ("display_count"), keva2.getInt(C429601f1.LIZ("display_count"), 0) + 1);
                    keva2.storeLong(C429601f1.LIZ("last_display_time"), System.currentTimeMillis());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_qy_invite_window", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.widgets.popview.ProfileUlikeInvitationTask", "com.ss.android.ugc.aweme.profile.widgets.popview.ProfileUlikeInvitationTask", "mobDiaLogOrNoticeShow", "(Ljava/lang/String;)V", "0");
                }
            } else {
                PandaLog.LIZIZ("ProfileUlikeInvitation", "showPopView() error, current page not in my profile");
                return null;
            }
        }
        return duxBasicPanel;
    }
}
