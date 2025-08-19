package com.ss.android.ugc.aweme.discover.ui.live.user.reserve;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.model.LiveForcastInfo;
import com.ss.android.ugc.aweme.discover.model.SearchLiveUserStruct;
import com.ss.android.ugc.aweme.discover.ui.live.user.SearchLiveUserMob;
import com.ss.android.ugc.aweme.discover.ui.live.user.reserve.LiveReserveModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LiveReserveModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Context LIZ;
    public final Lazy LIZIZ;
    public SearchLiveUserStruct LIZJ;

    public LiveReserveModel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 740));
    }

    public final void LIZ(final View view, final boolean z, SearchLiveUserStruct searchLiveUserStruct, final SearchLiveUserMob searchLiveUserMob, final Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ = searchLiveUserStruct;
        if (searchLiveUserMob != null) {
            searchLiveUserMob.LIZIZ("livesdk_live_announce_card_show").post();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.0YHf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC875800YHf.class.getName());
                    LIZ(this, view2);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v0, types: [X.0YHg, X.1GqA] */
            public static void LIZ(ViewOnClickListenerC875800YHf viewOnClickListenerC875800YHf, View view2) {
                final boolean zBooleanValue;
                String announceType;
                LiveForcastInfo liveForcastInfo;
                String appointmentId;
                LiveForcastInfo liveForcastInfo2;
                String appointmentId2;
                User userInfo;
                String secUid;
                SearchLiveUserMob searchLiveUserMob2;
                String str;
                LiveForcastInfo liveForcastInfo3;
                Boolean boolIsReserve;
                SearchLiveUserStruct searchLiveUserStruct2 = viewOnClickListenerC875800YHf.a.LIZJ;
                if (searchLiveUserStruct2 != null && (boolIsReserve = searchLiveUserStruct2.isReserve()) != null) {
                    zBooleanValue = boolIsReserve.booleanValue();
                } else {
                    zBooleanValue = z;
                }
                final boolean z2 = !zBooleanValue;
                SearchLiveUserStruct searchLiveUserStruct3 = viewOnClickListenerC875800YHf.a.LIZJ;
                String simpleName = null;
                if (searchLiveUserStruct3 != null && (liveForcastInfo3 = searchLiveUserStruct3.getLiveForcastInfo()) != null) {
                    announceType = liveForcastInfo3.getAnnounceType();
                } else {
                    announceType = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(announceType, "multiple");
                SearchLiveUserMob searchLiveUserMob3 = searchLiveUserMob;
                if (searchLiveUserMob3 != null) {
                    if (!zBooleanValue) {
                        str = "click_book";
                    } else {
                        str = "click_book_cancel";
                    }
                    searchLiveUserMob3.LIZJ(str).post();
                }
                if (!zBooleanValue && (searchLiveUserMob2 = searchLiveUserMob) != null) {
                    searchLiveUserMob2.LIZIZ("livesdk_live_announce_card_click").post();
                }
                final Function1<Boolean, Unit> function12 = function1;
                final LiveReserveModel liveReserveModel = viewOnClickListenerC875800YHf.a;
                final View view3 = view;
                final SearchLiveUserMob searchLiveUserMob4 = searchLiveUserMob;
                final ?? r8 = new InterfaceC2348791GqA() { // from class: X.0YHg
                    @Override // X.InterfaceC2348791GqA
                    public final void onSuccess() {
                        String string;
                        SearchLiveUserMob searchLiveUserMob5;
                        LiveForcastInfo liveForcastInfo4;
                        int i;
                        SearchLiveUserStruct searchLiveUserStruct4 = liveReserveModel.LIZJ;
                        if (searchLiveUserStruct4 != null) {
                            searchLiveUserStruct4.setReserve(Boolean.valueOf(z2));
                        }
                        Function1<Boolean, Unit> function13 = function12;
                        if (function13 != null) {
                            function13.invoke(Boolean.valueOf(z2));
                        }
                        SearchLiveUserStruct searchLiveUserStruct5 = liveReserveModel.LIZJ;
                        if (searchLiveUserStruct5 != null && (liveForcastInfo4 = searchLiveUserStruct5.getLiveForcastInfo()) != null) {
                            if (z2) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                            liveForcastInfo4.setStatus(i);
                        }
                        if (!zBooleanValue) {
                            string = view3.getContext().getString(R.string.__res_0x7f117914);
                        } else {
                            string = view3.getContext().getString(R.string.__res_0x7f11784d);
                        }
                        Intrinsics.checkNotNull(string);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(view3.getContext(), string, 0));
                        if (!zBooleanValue && (searchLiveUserMob5 = searchLiveUserMob4) != null) {
                            searchLiveUserMob5.LIZIZ("livesdk_live_announce_card_click_success").post();
                        }
                    }

                    @Override // X.InterfaceC2348791GqA
                    public final void onError(String errorMsg) {
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        Function1<Boolean, Unit> function13 = function12;
                        if (function13 != null) {
                            function13.invoke(Boolean.valueOf(zBooleanValue));
                        }
                    }
                };
                final String str2 = "";
                if (zAreEqual) {
                    final C2343831GiA c2343831GiA = (C2343831GiA) liveReserveModel.LIZIZ.getValue();
                    SearchLiveUserStruct searchLiveUserStruct4 = viewOnClickListenerC875800YHf.a.LIZJ;
                    if (searchLiveUserStruct4 != null && (userInfo = searchLiveUserStruct4.getUserInfo()) != null && (secUid = userInfo.getSecUid()) != null) {
                        str2 = secUid;
                    }
                    c2343831GiA.getClass();
                    if (!AccountProxyService.userService().isLogin()) {
                        AccountProxyService.showLogin(c2343831GiA.LIZ, "search", "click_search_result", null, new AccountProxyService.OnLoginCallback() { // from class: X.0YHi
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultCancelled(Bundle bundle) {
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                C2343831GiA c2343831GiA2 = c2343831GiA;
                                String str3 = str2;
                                boolean z3 = z2;
                                InterfaceC2348791GqA interfaceC2348791GqA = r8;
                                c2343831GiA2.getClass();
                                C2343831GiA.LIZJ(str3, z3, interfaceC2348791GqA);
                            }
                        });
                    } else {
                        C2343831GiA.LIZJ(str2, z2, r8);
                    }
                } else if (zBooleanValue) {
                    final C2343831GiA c2343831GiA2 = (C2343831GiA) liveReserveModel.LIZIZ.getValue();
                    SearchLiveUserStruct searchLiveUserStruct5 = viewOnClickListenerC875800YHf.a.LIZJ;
                    if (searchLiveUserStruct5 != null && (liveForcastInfo2 = searchLiveUserStruct5.getLiveForcastInfo()) != null && (appointmentId2 = liveForcastInfo2.getAppointmentId()) != null) {
                        str2 = appointmentId2;
                    }
                    c2343831GiA2.getClass();
                    if (!AccountProxyService.userService().isLogin()) {
                        AccountProxyService.showLogin(c2343831GiA2.LIZ, "search", "click_search_result", null, new AccountProxyService.OnLoginCallback() { // from class: X.0YHh
                            public final /* synthetic */ int c = 10015;

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultCancelled(Bundle bundle) {
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                C2343831GiA c2343831GiA3 = c2343831GiA2;
                                String str3 = str2;
                                int i = this.c;
                                InterfaceC2348791GqA interfaceC2348791GqA = r8;
                                c2343831GiA3.getClass();
                                C2343831GiA.LIZ(str3, i, interfaceC2348791GqA);
                            }
                        });
                    } else {
                        C2343831GiA.LIZ(str2, 10015, r8);
                    }
                } else {
                    C2343831GiA c2343831GiA3 = (C2343831GiA) liveReserveModel.LIZIZ.getValue();
                    SearchLiveUserStruct searchLiveUserStruct6 = viewOnClickListenerC875800YHf.a.LIZJ;
                    if (searchLiveUserStruct6 != null && (liveForcastInfo = searchLiveUserStruct6.getLiveForcastInfo()) != null && (appointmentId = liveForcastInfo.getAppointmentId()) != null) {
                        str2 = appointmentId;
                    }
                    c2343831GiA3.LIZLLL(str2, 10015, r8);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC875800YHf.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.l.us.reserve.LiveReserveModel$bind$1", "com_ss_android_ugc_aweme_discover_ui_live_user_reserve_LiveReserveModel$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
