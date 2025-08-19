package com.ss.android.ugc.aweme.profile.clonex;

import X.C1783520wP5;
import X.C194890116n;
import X.C1AVP;
import X.InterfaceC194891116o;
import Y.AConsumerS125S0100000_38;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.UserVirtualCharacterStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ScheduledFuture;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloneXVirtualStateLoopController {
    public final InterfaceC194891116o LIZ;
    public ScheduledFuture<?> LIZIZ;
    public final Lazy LIZJ;
    public User LIZLLL;

    public final class SearchStateRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final C194890116n a;
        public ScheduledFuture<?> b;
        public int c;
        public final /* synthetic */ CloneXVirtualStateLoopController d;

        public final void onSuccess() {
            User user = this.d.LIZLLL;
            if (user == null) {
                return;
            }
            Lazy lazy = CloneXProfileApiService.LIZ;
            String uid = user.getUid();
            String str = "";
            if (uid == null) {
                uid = "";
            }
            String secUid = user.getSecUid();
            if (secUid != null) {
                str = secUid;
            }
            ((ICloneXApi) CloneXProfileApiService.LIZ.getValue()).getProfileUserSelf(uid, str, "together").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this.d, 661), 111), new AConsumerS125S0100000_38((Function1) AFLambdaS393S0000000_35.get$arr$(58), 111), new Action() { // from class: X.116p
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Lazy lazy = CloneXProfileApiService.LIZ;
                C194890116n c194890116n = this.a;
                String avatarID = c194890116n.LIZIZ;
                int i = c194890116n.LIZ;
                Intrinsics.checkNotNullParameter(avatarID, "avatarID");
                SsResponse<VirtualStateResponse> ssResponseExecute = ((ICloneXApi) CloneXProfileApiService.LIZ.getValue()).searchVirtualState(avatarID, i).execute();
                if (ssResponseExecute.isSuccessful()) {
                    VirtualStateResponse virtualStateResponseBody = ssResponseExecute.body();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SearchStateRunnable result=");
                    sb.append(virtualStateResponseBody);
                    sb.append(' ');
                    C1783520wP5.LIZ("CloneXVirtualStateLoopController", StringBuilderCache.release(sb));
                    int i2 = virtualStateResponseBody.status_code;
                    if (i2 == 0) {
                        Integer state = virtualStateResponseBody.getState();
                        if (state != null && state.intValue() == 10) {
                            this.d.LIZ.LIZLLL(this.a);
                        } else {
                            Integer state2 = virtualStateResponseBody.getState();
                            if (state2 != null && state2.intValue() == 20) {
                                UserVirtualCharacterStruct userVirtualCharacterStruct = virtualStateResponseBody.getUserVirtualCharacterStruct();
                                if (userVirtualCharacterStruct != null) {
                                    this.d.LIZ.LIZIZ(this.a, userVirtualCharacterStruct);
                                    onSuccess();
                                }
                                LIZ(0, false);
                                return;
                            }
                        }
                    } else if (i2 == 3002236) {
                        C1783520wP5.LIZ("CloneXVirtualStateLoopController", "SearchStateRunnable cancel  ");
                        LIZ(3002236, true);
                    } else if (i2 == 3002237) {
                        C1783520wP5.LIZ("CloneXVirtualStateLoopController", "SearchStateRunnable create fail  ");
                        LIZ(3002237, true);
                    }
                }
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.clo4.clo43", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SearchStateRunnable run ex = ");
                    sb2.append(th.getMessage());
                    C1783520wP5.LIZ("CloneXVirtualStateLoopController", StringBuilderCache.release(sb2));
                    if ((th instanceof ApiServerException) && (th.getErrorCode() == 3002236 || th.getErrorCode() == 3002237)) {
                        if (!TextUtils.isEmpty(th.getErrorMsg())) {
                            ThreadUtils.LIZIZ(new Runnable() { // from class: X.05Iq
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), ((ApiServerException) th).getErrorMsg()).show();
                                }
                            });
                        }
                        LIZ(th.getErrorCode(), true);
                    }
                    int i3 = this.c;
                    this.c = i3 - 1;
                    if (i3 > 0) {
                    }
                } finally {
                    int i4 = this.c;
                    this.c = i4 - 1;
                    if (i4 <= 0) {
                        LIZ(30, true);
                    }
                }
            }
        }

        public SearchStateRunnable(CloneXVirtualStateLoopController cloneXVirtualStateLoopController, C194890116n virtualStateParams) {
            Intrinsics.checkNotNullParameter(virtualStateParams, "virtualStateParams");
            this.d = cloneXVirtualStateLoopController;
            this.a = virtualStateParams;
        }

        public final void LIZ(int i, boolean z) {
            ScheduledFuture<?> scheduledFuture = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchStateRunnable closeSearch reason=");
            sb.append(i);
            sb.append(",callback=");
            sb.append(z);
            C1783520wP5.LIZ("CloneXVirtualStateLoopController", StringBuilderCache.release(sb));
            if (scheduledFuture != null) {
                if (!scheduledFuture.isDone()) {
                    scheduledFuture.cancel(true);
                }
                if (z) {
                    this.d.LIZ.LIZJ(i, this.a);
                }
            }
            this.b = null;
        }
    }

    public CloneXVirtualStateLoopController(C1AVP virtualStateListener) {
        Intrinsics.checkNotNullParameter(virtualStateListener, "virtualStateListener");
        this.LIZ = virtualStateListener;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    }
}
