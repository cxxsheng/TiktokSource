package com.bytedance.android.livesdk.wgamex.gameinvite;

import X.C0XNL;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C21205817rx;
import X.C21237317x2;
import X.C21238017x9;
import X.C21238217xB;
import X.C2359291HGy;
import X.C2479009gn;
import X.C2518909nE;
import X.C941030aUE;
import X.C945080aal;
import Y.AActionS418S0200000_43;
import Y.AConsumerS106S0100000_19;
import Y.AObjectS157S0100000_19;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS39S0301000_19;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public final class AudienceInviteDialogFragment extends LiveDialogFragment implements View.OnClickListener {
    public static final C21238217xB Companion = new Object() { // from class: X.17xB
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public Disposable countDownDisposable;
    public long createTime;
    public DataCenter dataCenter;
    public DialogInterface.OnDismissListener dismissListener;
    public boolean isNeedShowStatusBar;
    public boolean isPortrait;
    public int oldState;
    public long roomId;
    public AudienceInviteViewModel viewModel;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AudienceInviteDialogFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_wgamex_gameinvite_AudienceInviteDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final TextView getCancelBtn() {
        return (TextView) _$_findCachedViewById(R.id.cjz);
    }

    private final TextView getOkBtn() {
        return (TextView) _$_findCachedViewById(R.id.cnd);
    }

    public AudienceInviteDialogFragment() {
        setNoTitleAndCancelOutside(true);
    }

    private final void startLoadAnim() {
        String strLIZJ = C21205817rx.LIZ.getValue().LIZJ();
        if (TextUtils.isEmpty(strLIZJ)) {
            return;
        }
        _$_findCachedViewById(R.id.mpc).setBackground(null);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(strLIZJ);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        ((DraweeView) _$_findCachedViewById(R.id.mpc)).setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        AudienceInviteViewModel audienceInviteViewModel = this.viewModel;
        if (audienceInviteViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            audienceInviteViewModel = null;
        }
        audienceInviteViewModel.Yk1().removeObservers(this);
        this.compositeDisposable.dispose();
        Disposable disposable = this.countDownDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        super.onDestroy();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        logShowTime("refuse");
        DialogInterface.OnDismissListener onDismissListener = this.dismissListener;
        if (onDismissListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dismissListener");
            onDismissListener = null;
        }
        onDismissListener.onDismiss(dialog);
    }

    private final void loadTopBg(int i) {
        String strLIZ;
        if (i == 3) {
            strLIZ = C21205817rx.LIZ.getValue().LIZIZ();
        } else {
            strLIZ = C21205817rx.LIZ.getValue().LIZ();
        }
        LiveImageUtils.LJIIZILJ((HSImageView) _$_findCachedViewById(R.id.b1), strLIZ, 0);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (this.isPortrait) {
            if (this.isNeedShowStatusBar) {
                i = R.style.__res_0x7f120be1;
            } else {
                i = R.style.__res_0x7f120bdd;
            }
            setStyle(1, i);
        } else {
            setStyle(1, R.style.__res_0x7f120bdf);
        }
        AudienceInviteViewModel audienceInviteViewModel = this.viewModel;
        if (audienceInviteViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            audienceInviteViewModel = null;
        }
        audienceInviteViewModel.Yk1().observe(this, new AObjectS157S0100000_19(this, 2));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        int i;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            if (this.isPortrait && DigHoleScreenUtil.LIZIZ(getContext(), this.isPortrait, false)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            }
            if (this.isPortrait) {
                i = 80;
            } else {
                i = 8388613;
            }
            window.setGravity(i);
            window.setSoftInputMode(48);
            if (this.isNeedShowStatusBar) {
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = C1621630sBy.LJJI();
                attributes.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
                window.setAttributes(attributes);
                return;
            }
            window.setLayout(-1, -1);
        }
    }

    public final void logShowTime(String str) {
        String idString;
        Long lValueOf;
        Long lValueOf2;
        Integer numValueOf;
        if (this.createTime == 0) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - this.createTime;
        this.createTime = 0L;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            dataCenter = null;
        }
        Room room = (Room) dataCenter.get("data_room", (String) null);
        if (room == null) {
            return;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        User owner = room.getOwner();
        String str2 = "";
        if (owner == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("anchor_id", idString);
        linkedHashMap.put("room_id", room.getIdStr());
        AudienceInviteViewModel audienceInviteViewModel = this.viewModel;
        if (audienceInviteViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            audienceInviteViewModel = null;
        }
        C2479009gn c2479009gn = audienceInviteViewModel.f;
        if (c2479009gn != null) {
            lValueOf = Long.valueOf(c2479009gn.LIZ);
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("switch_id", String.valueOf(lValueOf));
        AudienceInviteViewModel audienceInviteViewModel2 = this.viewModel;
        if (audienceInviteViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            audienceInviteViewModel2 = null;
        }
        C2518909nE c2518909nE = audienceInviteViewModel2.c;
        if (c2518909nE != null) {
            lValueOf2 = Long.valueOf(c2518909nE.LIZ);
        } else {
            lValueOf2 = null;
        }
        linkedHashMap.put("invite_id", String.valueOf(lValueOf2));
        linkedHashMap.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        linkedHashMap.put("result", str);
        linkedHashMap.put("duration", String.valueOf(jUptimeMillis));
        AudienceInviteViewModel audienceInviteViewModel3 = this.viewModel;
        if (audienceInviteViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            audienceInviteViewModel3 = null;
        }
        C2518909nE c2518909nE2 = audienceInviteViewModel3.c;
        if (c2518909nE2 != null && (numValueOf = Integer.valueOf(c2518909nE2.LIZJ)) != null) {
            if (numValueOf.intValue() == 1) {
                str2 = ProfileManager.VERSION;
            } else if (numValueOf.intValue() == 3) {
                str2 = "2";
            } else if (numValueOf.intValue() == 2) {
                str2 = "3";
            }
        }
        linkedHashMap.put("process_type", str2);
        iLiveLoggerLIZLLL.sendLog("livesdk_wgame_invitation_page_duration", linkedHashMap, new Object[0]);
    }

    public void com_bytedance_android_livesdk_wgamex_gameinvite_AudienceInviteDialogFragment__onClick$___twin___(View view) {
        Room room;
        boolean z;
        long j;
        Room room2;
        String idString;
        Long lValueOf;
        Integer numValueOf;
        Long lValueOf2;
        boolean z2;
        long j2;
        int i = 0;
        AudienceInviteViewModel audienceInviteViewModel = null;
        Long lValueOf3 = null;
        AudienceInviteViewModel audienceInviteViewModel2 = null;
        AudienceInviteViewModel audienceInviteViewModel3 = null;
        if (Intrinsics.areEqual(view, getOkBtn())) {
            AudienceInviteViewModel audienceInviteViewModel4 = this.viewModel;
            if (audienceInviteViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                audienceInviteViewModel4 = null;
            }
            Integer value = audienceInviteViewModel4.Yk1().getValue();
            if (value != null && value.intValue() == 1) {
                AudienceInviteViewModel audienceInviteViewModel5 = this.viewModel;
                if (audienceInviteViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    audienceInviteViewModel5 = null;
                }
                C2518909nE c2518909nE = audienceInviteViewModel5.c;
                if (c2518909nE != null) {
                    audienceInviteViewModel5.Yk1().setValue(2);
                    Observable<C941030aUE<Void>> observableAccept = ((GameInviteRetrofitApi) LiveClient.get().getService(GameInviteRetrofitApi.class)).accept(c2518909nE.LJII, c2518909nE.LIZ);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    Disposable disposableSubscribe = observableAccept.compose(new C945080aal()).subscribe(RxUtil.LIZJ, RxUtil.LIZIZ);
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    ((CompositeDisposable) audienceInviteViewModel5.g.getValue()).add(disposableSubscribe);
                    audienceInviteViewModel5.Zk1(true);
                    DataCenter dataCenter = audienceInviteViewModel5.d;
                    if (dataCenter != null && (room2 = (Room) dataCenter.get("data_room", (String) null)) != null) {
                        C2479009gn c2479009gn = audienceInviteViewModel5.f;
                        C2518909nE c2518909nE2 = audienceInviteViewModel5.c;
                        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        User owner = room2.getOwner();
                        if (owner == null || (idString = owner.getIdString()) == null) {
                            idString = "";
                        }
                        linkedHashMap.put("anchor_id", idString);
                        linkedHashMap.put("room_id", room2.getIdStr());
                        linkedHashMap.put("live_app_id", String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId()));
                        if (c2479009gn != null) {
                            lValueOf = Long.valueOf(c2479009gn.LIZJ);
                        } else {
                            lValueOf = null;
                        }
                        linkedHashMap.put("game_id", String.valueOf(lValueOf));
                        if (c2479009gn != null) {
                            numValueOf = Integer.valueOf(c2479009gn.LIZLLL);
                        } else {
                            numValueOf = null;
                        }
                        linkedHashMap.put("play_kind", String.valueOf(numValueOf));
                        if (c2479009gn != null) {
                            lValueOf2 = Long.valueOf(c2479009gn.LIZ);
                        } else {
                            lValueOf2 = null;
                        }
                        linkedHashMap.put("switch_id", String.valueOf(lValueOf2));
                        if (c2518909nE2 != null) {
                            lValueOf3 = Long.valueOf(c2518909nE2.LIZ);
                        }
                        linkedHashMap.put("invite_id", String.valueOf(lValueOf3));
                        linkedHashMap.put("re_user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                        linkedHashMap.put("event_type", "g_app_game");
                        iLiveLoggerLIZLLL.sendLog("livesdk_appgame_user_beinvited", linkedHashMap, new Object[0]);
                        if (c2518909nE.LIZJ == 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        C2479009gn c2479009gn2 = audienceInviteViewModel5.f;
                        if (c2479009gn2 != null) {
                            j2 = c2479009gn2.LIZ;
                        } else {
                            j2 = 0;
                        }
                        long j3 = c2518909nE.LIZ;
                        long id = room2.getId();
                        long j4 = audienceInviteViewModel5.a;
                        C2479009gn c2479009gn3 = audienceInviteViewModel5.f;
                        if (c2479009gn3 != null) {
                            i = c2479009gn3.LIZLLL;
                        }
                        C21237317x2.LIZ(z2, 201, j2, j3, id, j4, i);
                        return;
                    }
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("illigel state:");
            AudienceInviteViewModel audienceInviteViewModel6 = this.viewModel;
            if (audienceInviteViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                audienceInviteViewModel2 = audienceInviteViewModel6;
            }
            sb.append(audienceInviteViewModel2.Yk1().getValue());
            sb.append(", click single btn");
            Logger.d(StringBuilderCache.release(sb));
            return;
        }
        if (Intrinsics.areEqual(view, getCancelBtn())) {
            AudienceInviteViewModel audienceInviteViewModel7 = this.viewModel;
            if (audienceInviteViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                audienceInviteViewModel7 = null;
            }
            C2518909nE c2518909nE3 = audienceInviteViewModel7.c;
            if (c2518909nE3 != null) {
                Observable<C941030aUE<Void>> observableIgnore = ((GameInviteRetrofitApi) LiveClient.get().getService(GameInviteRetrofitApi.class)).ignore(c2518909nE3.LJII, c2518909nE3.LIZ);
                C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                Disposable disposableSubscribe2 = observableIgnore.compose(new C945080aal()).subscribe(RxUtil.LIZJ, RxUtil.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                ((CompositeDisposable) audienceInviteViewModel7.g.getValue()).add(disposableSubscribe2);
                DataCenter dataCenter2 = audienceInviteViewModel7.d;
                if (dataCenter2 != null && (room = (Room) dataCenter2.get("data_room", (String) null)) != null) {
                    if (c2518909nE3.LIZJ == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C2479009gn c2479009gn4 = audienceInviteViewModel7.f;
                    if (c2479009gn4 != null) {
                        j = c2479009gn4.LIZ;
                    } else {
                        j = 0;
                    }
                    long j5 = c2518909nE3.LIZ;
                    long id2 = room.getId();
                    long j6 = audienceInviteViewModel7.a;
                    C2479009gn c2479009gn5 = audienceInviteViewModel7.f;
                    if (c2479009gn5 != null) {
                        i = c2479009gn5.LIZLLL;
                    }
                    C21237317x2.LIZ(z, 202, j, j5, id2, j6, i);
                }
            }
            logShowTime("refuse");
            dismissAllowingStateLoss();
            return;
        }
        if (Intrinsics.areEqual(view, _$_findCachedViewById(R.id.com))) {
            AudienceInviteViewModel audienceInviteViewModel8 = this.viewModel;
            if (audienceInviteViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                audienceInviteViewModel8 = null;
            }
            Integer value2 = audienceInviteViewModel8.Yk1().getValue();
            if (value2 != null) {
                if (value2.intValue() == 2) {
                    AudienceInviteViewModel audienceInviteViewModel9 = this.viewModel;
                    if (audienceInviteViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        audienceInviteViewModel3 = audienceInviteViewModel9;
                    }
                    audienceInviteViewModel3.Zk1(false);
                    return;
                }
                if (value2.intValue() == 3 || value2.intValue() == 4) {
                    dismissAllowingStateLoss();
                    return;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("illigel state:");
            AudienceInviteViewModel audienceInviteViewModel10 = this.viewModel;
            if (audienceInviteViewModel10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                audienceInviteViewModel = audienceInviteViewModel10;
            }
            sb2.append(audienceInviteViewModel.Yk1().getValue());
            sb2.append(", click single btn");
            Logger.d(StringBuilderCache.release(sb2));
            return;
        }
        if (!Intrinsics.areEqual(view, _$_findCachedViewById(R.id.v8x))) {
            return;
        }
        dismissAllowingStateLoss();
    }

    public final void updateState(int i) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        String str;
        String str2;
        Integer numValueOf4;
        Disposable disposable = this.countDownDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        AudienceInviteViewModel audienceInviteViewModel = this.viewModel;
        if (audienceInviteViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            audienceInviteViewModel = null;
        }
        C21238017x9 c21238017x9 = audienceInviteViewModel.b;
        if (c21238017x9 == null) {
            return;
        }
        ALambdaS516S0200000_43 aLambdaS516S0200000_43 = new ALambdaS516S0200000_43(this, c21238017x9, 86);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            AudienceInviteViewModel audienceInviteViewModel2 = this.viewModel;
                            if (audienceInviteViewModel2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                audienceInviteViewModel2 = null;
                            }
                            C2518909nE c2518909nE = audienceInviteViewModel2.c;
                            if (c2518909nE != null) {
                                loadTopBg(c2518909nE.LIZJ);
                            }
                            _$_findCachedViewById(R.id.com).setVisibility(0);
                            _$_findCachedViewById(R.id.cjz).setVisibility(8);
                            _$_findCachedViewById(R.id.cnd).setVisibility(8);
                            TextView textView = (TextView) _$_findCachedViewById(R.id.wxt);
                            AudienceInviteViewModel audienceInviteViewModel3 = this.viewModel;
                            if (audienceInviteViewModel3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                audienceInviteViewModel3 = null;
                            }
                            C2479009gn c2479009gn = audienceInviteViewModel3.f;
                            if (c2479009gn == null || (str2 = c2479009gn.LJFF) == null) {
                                str2 = "";
                            }
                            textView.setText(str2);
                            _$_findCachedViewById(R.id._1s5_res_0x7f0ab4c2).setVisibility(8);
                            ImageUtil.LJ((ImageView) _$_findCachedViewById(R.id.mpc), ImageModel.genBy(c21238017x9.LIZIZ), 0);
                            TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_title);
                            AudienceInviteViewModel audienceInviteViewModel4 = this.viewModel;
                            if (audienceInviteViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                audienceInviteViewModel4 = null;
                            }
                            C2518909nE c2518909nE2 = audienceInviteViewModel4.c;
                            if (c2518909nE2 != null) {
                                numValueOf4 = Integer.valueOf(c2518909nE2.LIZJ);
                            } else {
                                numValueOf4 = null;
                            }
                            textView2.setText((CharSequence) aLambdaS516S0200000_43.invoke(numValueOf4));
                            this.countDownDisposable = createCountDownDisposable((TextView) _$_findCachedViewById(R.id.com), 5, R.string.__res_0x7f11b37d, null);
                            logShowTime("autoclose");
                        }
                    } else {
                        _$_findCachedViewById(R.id.com).setVisibility(0);
                        _$_findCachedViewById(R.id.cjz).setVisibility(8);
                        _$_findCachedViewById(R.id.cnd).setVisibility(8);
                        ImageUtil.LJ((ImageView) _$_findCachedViewById(R.id.mpc), ImageModel.genBy(c21238017x9.LIZIZ), 0);
                        TextView textView3 = (TextView) _$_findCachedViewById(R.id.tv_title);
                        AudienceInviteViewModel audienceInviteViewModel5 = this.viewModel;
                        if (audienceInviteViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            audienceInviteViewModel5 = null;
                        }
                        C2518909nE c2518909nE3 = audienceInviteViewModel5.c;
                        if (c2518909nE3 != null) {
                            numValueOf3 = Integer.valueOf(c2518909nE3.LIZJ);
                        } else {
                            numValueOf3 = null;
                        }
                        textView3.setText((CharSequence) aLambdaS516S0200000_43.invoke(numValueOf3));
                        TextView textView4 = (TextView) _$_findCachedViewById(R.id.wxt);
                        AudienceInviteViewModel audienceInviteViewModel6 = this.viewModel;
                        if (audienceInviteViewModel6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            audienceInviteViewModel6 = null;
                        }
                        C2479009gn c2479009gn2 = audienceInviteViewModel6.f;
                        if (c2479009gn2 == null || (str = c2479009gn2.LJFF) == null) {
                            str = "";
                        }
                        textView4.setText(str);
                        _$_findCachedViewById(R.id._1s5_res_0x7f0ab4c2).setVisibility(8);
                        this.countDownDisposable = createCountDownDisposable((TextView) _$_findCachedViewById(R.id.com), 5, R.string.__res_0x7f11b37d, null);
                        logShowTime("autoclose");
                    }
                } else {
                    _$_findCachedViewById(R.id.com).setVisibility(0);
                    _$_findCachedViewById(R.id.cjz).setVisibility(8);
                    _$_findCachedViewById(R.id.cnd).setVisibility(8);
                    TextView textView5 = (TextView) _$_findCachedViewById(R.id.tv_title);
                    AudienceInviteViewModel audienceInviteViewModel7 = this.viewModel;
                    if (audienceInviteViewModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        audienceInviteViewModel7 = null;
                    }
                    C2518909nE c2518909nE4 = audienceInviteViewModel7.c;
                    if (c2518909nE4 != null) {
                        numValueOf2 = Integer.valueOf(c2518909nE4.LIZJ);
                    } else {
                        numValueOf2 = null;
                    }
                    textView5.setText((CharSequence) aLambdaS516S0200000_43.invoke(numValueOf2));
                    ((TextView) _$_findCachedViewById(R.id.wxt)).setText(getString(R.string.__res_0x7f11b370));
                    _$_findCachedViewById(R.id._1s5_res_0x7f0ab4c2).setVisibility(8);
                    this.countDownDisposable = createCountDownDisposable((TextView) _$_findCachedViewById(R.id.com), 15, R.string.__res_0x7f11b384, null);
                    startLoadAnim();
                    logShowTime("accept");
                }
            } else if (this.oldState == 1) {
                dismissAllowingStateLoss();
            } else {
                _$_findCachedViewById(R.id.com).setVisibility(8);
                _$_findCachedViewById(R.id.cjz).setVisibility(0);
                _$_findCachedViewById(R.id.cnd).setVisibility(0);
                startLoadAnim();
                TextView textView6 = (TextView) _$_findCachedViewById(R.id.tv_title);
                AudienceInviteViewModel audienceInviteViewModel8 = this.viewModel;
                if (audienceInviteViewModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    audienceInviteViewModel8 = null;
                }
                C2518909nE c2518909nE5 = audienceInviteViewModel8.c;
                if (c2518909nE5 != null) {
                    numValueOf = Integer.valueOf(c2518909nE5.LIZJ);
                } else {
                    numValueOf = null;
                }
                textView6.setText((CharSequence) aLambdaS516S0200000_43.invoke(numValueOf));
                TextView textView7 = (TextView) _$_findCachedViewById(R.id.wxt);
                String string = getString(R.string.__res_0x7f11b372);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str3 = String.format(string, Arrays.copyOf(new Object[]{c21238017x9.LJ}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                textView7.setText(str3);
                _$_findCachedViewById(R.id._1s5_res_0x7f0ab4c2).setVisibility(0);
                AudienceInviteViewModel audienceInviteViewModel9 = this.viewModel;
                if (audienceInviteViewModel9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    audienceInviteViewModel9 = null;
                }
                C2518909nE c2518909nE6 = audienceInviteViewModel9.c;
                if (c2518909nE6 != null) {
                    loadTopBg(c2518909nE6.LIZJ);
                    long j = c2518909nE6.LJFF - c2518909nE6.LJ;
                    getCancelBtn().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
                    this.countDownDisposable = createCountDownDisposable(getCancelBtn(), (int) j, R.string.__res_0x7f11b376, new ALambdaS874S0100000_43(this, 96));
                }
            }
        } else {
            logShowTime("autoclose");
            dismissAllowingStateLoss();
        }
        this.oldState = i;
    }

    public static void com_bytedance_android_livesdk_wgamex_gameinvite_AudienceInviteDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AudienceInviteDialogFragment audienceInviteDialogFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_wgamex_gameinvite_AudienceInviteDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(audienceInviteDialogFragment, view);
        } else {
            OperateMonitor.onClick(view, audienceInviteDialogFragment.getClass().getName());
            com_bytedance_android_livesdk_wgamex_gameinvite_AudienceInviteDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(audienceInviteDialogFragment, view);
        }
    }

    public static void com_bytedance_android_livesdk_wgamex_gameinvite_AudienceInviteDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AudienceInviteDialogFragment audienceInviteDialogFragment, View view) {
        String simpleName;
        audienceInviteDialogFragment.com_bytedance_android_livesdk_wgamex_gameinvite_AudienceInviteDialogFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(audienceInviteDialogFragment.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.wg.gam34.AudienceInviteDialogFragment", "com_bytedance_android_livesdk_wgamex_gameinvite_AudienceInviteDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(view, "view");
        this.createTime = SystemClock.uptimeMillis();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cjz), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cnd), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.com), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.v8x), this);
        TextView cancelBtn = getCancelBtn();
        cancelBtn.setText(R.string.__res_0x7f11b371);
        cancelBtn.setBackgroundResource(R.drawable.__res_0x7f08732e);
        TextView okBtn = getOkBtn();
        okBtn.setText(R.string.__res_0x7f11b36f);
        okBtn.setBackgroundResource(R.drawable.__res_0x7f08725b);
        AudienceInviteViewModel audienceInviteViewModel = this.viewModel;
        if (audienceInviteViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            audienceInviteViewModel = null;
        }
        Integer value = audienceInviteViewModel.Yk1().getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        updateState(iIntValue);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4375, viewGroup, false);
    }

    private final Disposable createCountDownDisposable(TextView textView, int i, int i2, Function0<Unit> function0) {
        if (i < 0) {
            if (function0 != null) {
                function0.invoke();
                return null;
            }
            return null;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        return C1631590sS2.LJFF(0L, i + 1, 0L, 1L, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS39S0301000_19(textView, this, i2, intRef, 0), 23), new AConsumerS106S0100000_19((Function1) AFLambdaS383S0000000_25.get$arr$(182), 23), new AActionS418S0200000_43(this, function0, 11));
    }
}
