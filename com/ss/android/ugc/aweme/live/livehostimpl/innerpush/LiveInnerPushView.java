package com.ss.android.ugc.aweme.live.livehostimpl.innerpush;

import X.C0XNL;
import X.C287370B8a;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.service.IBaseBroadcastService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.livehostimpl.innerpush.InnerPushManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveInnerPushView extends BaseBannerView {
    public static final int TYPE_MIC = 0;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public Function0<Unit> showCallback;
    public static final C287370B8a Companion = new Object() { // from class: X.0B8a
    };
    public static final int TYPE_MIC_NOT_FOCUS = 8;
    public static final int TYPE_TEMP = 1;
    public static final int TYPE_NET = 2;
    public static final int TYPE_RESTART = 5;
    public static final int TYPE_STABLE_MODE = 6;
    public static final int TYPE_STABLE_MODE_FIRST_TIME = 7;
    public static final int TYPE_STABLE_MODE_FIRST_TIME_NEW = 14;
    public static final int TYPE_RESOLUTION = 9;
    public static final int TYPE_NO_HEADSET_TIP = 10;
    public static final int TYPE_NO_VOICE_AND_SET_TIP = 11;
    public static final int TYPE_SOUND_CARD_MODE = 12;

    public boolean com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LiveInnerPushView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LiveInnerPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        Function0<Unit> function0 = this.showCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public LiveInnerPushView() {
        View.inflate(getContext(), R.layout.__res_0x7f0d229b, this);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        String str;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        String str2;
        ViewGroup.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof InnerPushManager.LiveApmPushInfo)) {
            return;
        }
        this.showCallback = new ALambdaS837S0100000_6(content, 304);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBannerContentcontent:");
        InnerPushManager.LiveApmPushInfo liveApmPushInfo = (InnerPushManager.LiveApmPushInfo) content;
        sb.append(liveApmPushInfo.getType());
        ALogger.d("AnchorVolumnOptiTAG", StringBuilderCache.release(sb));
        int type = liveApmPushInfo.getType();
        if (type == 0) {
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.h2__res_0x7f0a37df);
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f086a6b);
            }
            TextView textView = (TextView) _$_findCachedViewById(R.id.wnm);
            if (textView != null) {
                textView.setText("观众听不见你的声音，请检查系统音频");
                return;
            }
            return;
        }
        if (type == TYPE_MIC_NOT_FOCUS) {
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.h2__res_0x7f0a37df);
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f086a6b);
            }
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.wnm);
            if (textView2 == null) {
                return;
            }
            textView2.setText("麦克风被抢占，请关闭其他麦克风应用");
            return;
        }
        if (type == 1) {
            ImageView imageView3 = (ImageView) _$_findCachedViewById(R.id.h2__res_0x7f0a37df);
            if (imageView3 != null) {
                imageView3.setImageResource(R.drawable.__res_0x7f086bd0);
            }
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.wnm);
            if (textView3 == null) {
                return;
            }
            textView3.setText("当前设备发热严重，建议立即降温");
            return;
        }
        if (type == 2) {
            ImageView imageView4 = (ImageView) _$_findCachedViewById(R.id.h2__res_0x7f0a37df);
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.__res_0x7f086a97);
            }
            TextView textView4 = (TextView) _$_findCachedViewById(R.id.wnm);
            if (textView4 == null) {
                return;
            }
            textView4.setText("当前无网络信号，请检查连接状态");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams4 = null;
        ViewGroup.MarginLayoutParams marginLayoutParams5 = null;
        ViewGroup.MarginLayoutParams marginLayoutParams6 = null;
        String str3 = null;
        String str4 = null;
        if (type == TYPE_NO_VOICE_AND_SET_TIP) {
            ImageView imageView5 = (ImageView) _$_findCachedViewById(R.id.h2__res_0x7f0a37df);
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.wnm);
            if (view_$_findCachedViewById != null) {
                layoutParams6 = view_$_findCachedViewById.getLayoutParams();
            } else {
                layoutParams6 = null;
            }
            if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                marginLayoutParams5.leftMargin = 0;
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.wnm);
            if (view_$_findCachedViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, marginLayoutParams5);
            }
            TextView textView5 = (TextView) _$_findCachedViewById(R.id.wnm);
            if (textView5 != null) {
                textView5.setText("观众听不见声音，建议设置音量");
            }
            TextView textView6 = (TextView) _$_findCachedViewById(R.id.action);
            if (textView6 != null) {
                textView6.setText("去设置");
            }
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.action);
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setVisibility(0);
            }
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.action);
            if (view_$_findCachedViewById4 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new ACListenerS43S0100000_6(content, 518));
            return;
        }
        if (type == TYPE_NO_HEADSET_TIP) {
            ImageView imageView6 = (ImageView) _$_findCachedViewById(R.id.h2__res_0x7f0a37df);
            if (imageView6 != null) {
                imageView6.setImageResource(R.drawable.__res_0x7f086a6b);
            }
            TextView textView7 = (TextView) _$_findCachedViewById(R.id.wnm);
            if (textView7 == null) {
                return;
            }
            textView7.setText("观众听不见游戏声音，建议不戴耳机");
            return;
        }
        if (type == TYPE_RESTART) {
            ImageView imageView7 = (ImageView) _$_findCachedViewById(R.id.h2__res_0x7f0a37df);
            if (imageView7 != null) {
                imageView7.setVisibility(8);
            }
            View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.wnm);
            if (view_$_findCachedViewById5 != null) {
                layoutParams5 = view_$_findCachedViewById5.getLayoutParams();
            } else {
                layoutParams5 = null;
            }
            if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
                marginLayoutParams6.leftMargin = 0;
            }
            View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.wnm);
            if (view_$_findCachedViewById6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById6, marginLayoutParams6);
            }
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            TextView textView8 = (TextView) _$_findCachedViewById(R.id.wnm);
            if (textView8 != null) {
                textView8.setText((CharSequence) iLiveOuterServiceLLLLLLIL.LLJJJJ().LIZ("live_broadcast_restart_push_message", "当前卡顿严重，可重启恢复流畅"));
            }
            TextView textView9 = (TextView) _$_findCachedViewById(R.id.action);
            if (textView9 != null) {
                textView9.setText((CharSequence) iLiveOuterServiceLLLLLLIL.LLJJJJ().LIZ("live_broadcast_restart_push_action", "去重启"));
            }
            View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.action);
            if (view_$_findCachedViewById7 != null) {
                view_$_findCachedViewById7.setVisibility(0);
            }
            View view_$_findCachedViewById8 = _$_findCachedViewById(R.id.action);
            if (view_$_findCachedViewById8 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById8, new View.OnClickListener() { // from class: X.06TV
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C06TV.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C06TV c06tv, View view) {
                    String simpleName;
                    c06tv.getClass();
                    Activity topActivity = LiveHostOuterService.LJ().getTopActivity();
                    Lazy lazy = ServiceCache.LIZ;
                    IBaseBroadcastService iBaseBroadcastService = (IBaseBroadcastService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IBaseBroadcastService.class);
                    if (iBaseBroadcastService != null) {
                        Intrinsics.checkNotNull(topActivity);
                        iBaseBroadcastService.showRestartBroadcastConfirmDialog(topActivity);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(c06tv.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.inn.LiveInnerPushView$showBannerContent$3", "com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LiveInnerPushView$showBannerContent$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return;
        }
        if (type != TYPE_STABLE_MODE && type != TYPE_STABLE_MODE_FIRST_TIME && type != TYPE_STABLE_MODE_FIRST_TIME_NEW) {
            if (type == TYPE_RESOLUTION) {
                ImageView imageView8 = (ImageView) _$_findCachedViewById(R.id.h2__res_0x7f0a37df);
                if (imageView8 != null) {
                    imageView8.setVisibility(8);
                }
                View view_$_findCachedViewById9 = _$_findCachedViewById(R.id.wnm);
                if (view_$_findCachedViewById9 != null) {
                    layoutParams4 = view_$_findCachedViewById9.getLayoutParams();
                } else {
                    layoutParams4 = null;
                }
                if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
                    if (marginLayoutParams3 != null) {
                        marginLayoutParams3.leftMargin = 0;
                    }
                } else {
                    marginLayoutParams3 = null;
                }
                View view_$_findCachedViewById10 = _$_findCachedViewById(R.id.wnm);
                if (view_$_findCachedViewById10 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById10, marginLayoutParams3);
                }
                TextView textView10 = (TextView) _$_findCachedViewById(R.id.wnm);
                if (textView10 != null) {
                    LiveCommonPushMessage message = liveApmPushInfo.getMessage();
                    if (message != null) {
                        str2 = message.g;
                    } else {
                        str2 = null;
                    }
                    textView10.setText(str2);
                }
                TextView textView11 = (TextView) _$_findCachedViewById(R.id.action);
                if (textView11 != null) {
                    LiveCommonPushMessage message2 = liveApmPushInfo.getMessage();
                    if (message2 != null) {
                        str3 = message2.i;
                    }
                    textView11.setText(str3);
                }
                View view_$_findCachedViewById11 = _$_findCachedViewById(R.id.action);
                if (view_$_findCachedViewById11 != null) {
                    view_$_findCachedViewById11.setVisibility(0);
                }
                View view_$_findCachedViewById12 = _$_findCachedViewById(R.id.action);
                if (view_$_findCachedViewById12 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById12, new ACListenerS43S0100000_6(content, 519));
                return;
            }
            if (type != TYPE_SOUND_CARD_MODE) {
                return;
            }
            ImageView imageView9 = (ImageView) _$_findCachedViewById(R.id.h2__res_0x7f0a37df);
            if (imageView9 != null) {
                imageView9.setVisibility(8);
            }
            View view_$_findCachedViewById13 = _$_findCachedViewById(R.id.wnm);
            if (view_$_findCachedViewById13 != null) {
                layoutParams3 = view_$_findCachedViewById13.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.leftMargin = 0;
                }
            } else {
                marginLayoutParams2 = null;
            }
            View view_$_findCachedViewById14 = _$_findCachedViewById(R.id.wnm);
            if (view_$_findCachedViewById14 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById14, marginLayoutParams2);
            }
            TextView textView12 = (TextView) _$_findCachedViewById(R.id.wnm);
            if (textView12 != null) {
                LiveCommonPushMessage message3 = liveApmPushInfo.getMessage();
                if (message3 != null) {
                    str = message3.g;
                } else {
                    str = null;
                }
                textView12.setText(str);
            }
            TextView textView13 = (TextView) _$_findCachedViewById(R.id.action);
            if (textView13 != null) {
                LiveCommonPushMessage message4 = liveApmPushInfo.getMessage();
                if (message4 != null) {
                    str4 = message4.i;
                }
                textView13.setText(str4);
            }
            View view_$_findCachedViewById15 = _$_findCachedViewById(R.id.action);
            if (view_$_findCachedViewById15 != null) {
                view_$_findCachedViewById15.setVisibility(0);
            }
            View view_$_findCachedViewById16 = _$_findCachedViewById(R.id.action);
            if (view_$_findCachedViewById16 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById16, new ACListenerS19S0200000_6(content, this, 100));
            return;
        }
        ImageView imageView10 = (ImageView) _$_findCachedViewById(R.id.h2__res_0x7f0a37df);
        if (imageView10 != null) {
            imageView10.setVisibility(8);
        }
        View view_$_findCachedViewById17 = _$_findCachedViewById(R.id.wnm);
        if (view_$_findCachedViewById17 != null) {
            layoutParams = view_$_findCachedViewById17.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = 0;
            }
        } else {
            marginLayoutParams = null;
        }
        View view_$_findCachedViewById18 = _$_findCachedViewById(R.id.wnm);
        if (view_$_findCachedViewById18 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById18, marginLayoutParams);
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
        TextView textView14 = (TextView) _$_findCachedViewById(R.id.wnm);
        if (textView14 != null) {
            textView14.setText((CharSequence) iLiveOuterServiceLLLLLLIL2.LLJJJJ().LIZ("live_broadcast_stable_mode_push_message", "开播画面卡顿，建议开启稳定模式"));
        }
        if (liveApmPushInfo.getType() == TYPE_STABLE_MODE_FIRST_TIME || liveApmPushInfo.getType() == TYPE_STABLE_MODE_FIRST_TIME_NEW) {
            if (liveApmPushInfo.getType() == TYPE_STABLE_MODE_FIRST_TIME_NEW) {
                TextView textView15 = (TextView) _$_findCachedViewById(R.id.des);
                if (textView15 != null) {
                    textView15.setText("简化部分动画降低能耗，恢复流畅");
                }
            } else {
                TextView textView16 = (TextView) _$_findCachedViewById(R.id.des);
                if (textView16 != null) {
                    textView16.setText("可提升开播稳定性，恢复画面流畅");
                }
            }
            View view_$_findCachedViewById19 = _$_findCachedViewById(R.id.des);
            if (view_$_findCachedViewById19 != null) {
                view_$_findCachedViewById19.setVisibility(0);
            }
            View view_$_findCachedViewById20 = _$_findCachedViewById(R.id.root_view);
            if (view_$_findCachedViewById20 != null) {
                layoutParams2 = view_$_findCachedViewById20.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams4.height = (int) UIUtils.dip2Px(getContext(), 80.0f);
            }
            View view_$_findCachedViewById21 = _$_findCachedViewById(R.id.root_view);
            if (view_$_findCachedViewById21 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById21, marginLayoutParams4);
            }
        }
        TextView textView17 = (TextView) _$_findCachedViewById(R.id.action);
        if (textView17 != null) {
            textView17.setText((CharSequence) iLiveOuterServiceLLLLLLIL2.LLJJJJ().LIZ("live_broadcast_stable_mode_push_action", "立即开启"));
        }
        View view_$_findCachedViewById22 = _$_findCachedViewById(R.id.action);
        if (view_$_findCachedViewById22 != null) {
            view_$_findCachedViewById22.setVisibility(0);
        }
        View view_$_findCachedViewById23 = _$_findCachedViewById(R.id.action);
        if (view_$_findCachedViewById23 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById23, new View.OnClickListener() { // from class: X.06N7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C06N7.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C06N7 c06n7, View view) {
                String simpleName;
                c06n7.getClass();
                Lazy lazy = ServiceCache.LIZ;
                IBaseBroadcastService iBaseBroadcastService = (IBaseBroadcastService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IBaseBroadcastService.class);
                if (iBaseBroadcastService != null) {
                    iBaseBroadcastService.enterStableModel(true, "capability_issue_push");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(c06n7.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.inn.LiveInnerPushView$showBannerContent$4", "com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LiveInnerPushView$showBannerContent$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static boolean com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LiveInnerPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LiveInnerPushView liveInnerPushView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(liveInnerPushView.com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LiveInnerPushView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, liveInnerPushView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.inn.LiveInnerPushView", "com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LiveInnerPushView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
