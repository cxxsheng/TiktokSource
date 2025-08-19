package com.bytedance.android.livesdk.wgamex.gameinvite;

import X.C21237217x1;
import X.C21237317x2;
import X.C21238017x9;
import X.C2425109Vm;
import X.C2425309Vo;
import X.C2479009gn;
import X.C2518909nE;
import X.C936910aNa;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.http.legacy.client.HttpResponseException;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class AudienceInviteViewModel extends ViewModel {
    public long a;
    public C21238017x9 b;
    public C2518909nE c;
    public DataCenter d;
    public Context e;
    public C2479009gn f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(86));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(2360));

    public final NextLiveData<Integer> Yk1() {
        return (NextLiveData) this.h.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        ((CompositeDisposable) this.g.getValue()).clear();
        super.onCleared();
    }

    public final void Zk1(boolean z) {
        C2425309Vo c2425309Vo;
        String str;
        DataCenter dataCenter;
        Room room;
        long j;
        int i;
        long j2;
        String nickName;
        String nickName2;
        DataCenter dataCenter2;
        Room room2;
        String str2;
        DataCenter dataCenter3;
        Room room3;
        String str3;
        C2425109Vm c2425109Vm;
        Room room4;
        User owner;
        User user;
        C2479009gn c2479009gn = this.f;
        if (c2479009gn != null && (c2425309Vo = c2479009gn.LJII) != null && (str = c2425309Vo.LIZ) != null) {
            try {
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                DataCenter dataCenter4 = this.d;
                if (dataCenter4 != null && (user = (User) dataCenter4.get("data_user_in_room", (String) null)) != null) {
                    nickName = user.getNickName();
                } else {
                    nickName = null;
                }
                DataCenter dataCenter5 = this.d;
                if (dataCenter5 != null && (room4 = (Room) dataCenter5.get("data_room", (String) null)) != null && (owner = room4.getOwner()) != null) {
                    nickName2 = owner.getNickName();
                } else {
                    nickName2 = null;
                }
                builderBuildUpon.appendQueryParameter("audience", nickName);
                builderBuildUpon.appendQueryParameter("anchor", nickName2);
                Intent intent = new Intent("android.intent.action.VIEW", builderBuildUpon.build());
                intent.addFlags(268435456);
                Context context = this.e;
                if (context == null) {
                    return;
                }
                if (!ToolUtils.isInstalledApp(context, intent)) {
                    ILiveActionHandler iLiveActionHandlerActionHandler = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler();
                    C21238017x9 c21238017x9 = this.b;
                    if (c21238017x9 != null && LiveFlavorUtils.isDouyin) {
                        str2 = c21238017x9.LIZJ;
                    } else {
                        str2 = null;
                    }
                    iLiveActionHandlerActionHandler.handle(context, str2);
                    if (z && (dataCenter3 = this.d) != null && (room3 = (Room) dataCenter3.get("data_room", (String) null)) != null) {
                        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                        long id = room3.getId();
                        Intrinsics.checkNotNull(currentUserIdStr);
                        C2479009gn c2479009gn2 = this.f;
                        C2518909nE c2518909nE = this.c;
                        if (c2479009gn2 != null && (c2425109Vm = c2479009gn2.LJI) != null) {
                            str3 = c2425109Vm.LIZ;
                        } else {
                            str3 = null;
                        }
                        C21237317x2.LIZJ(id, currentUserIdStr, c2479009gn2, c2518909nE, str3);
                        C21237317x2.LIZIZ(false, room3.getId(), currentUserIdStr, this.f, this.c);
                        return;
                    }
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                if (z && (dataCenter2 = this.d) != null && (room2 = (Room) dataCenter2.get("data_room", (String) null)) != null) {
                    String currentUserIdStr2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                    C21237217x1.LIZ(room2, this.f, this.c, str);
                    long id2 = room2.getId();
                    Intrinsics.checkNotNull(currentUserIdStr2);
                    C21237317x2.LIZIZ(true, id2, currentUserIdStr2, this.f, this.c);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.wg.gam34.aud63", "jum2ga", "java/lang/Exception", ProfileManager.VERSION);
                if (z && (dataCenter = this.d) != null && (room = (Room) dataCenter.get("data_room", (String) null)) != null) {
                    String userID = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                    long id3 = room.getId();
                    Intrinsics.checkNotNull(userID);
                    C21237317x2.LIZIZ(false, id3, userID, this.f, this.c);
                    long id4 = room.getId();
                    C2479009gn c2479009gn3 = this.f;
                    C2518909nE c2518909nE2 = this.c;
                    Intrinsics.checkNotNullParameter(userID, "userID");
                    JSONObject jSONObject = new JSONObject();
                    long j3 = 0;
                    if (c2479009gn3 != null) {
                        j = c2479009gn3.LIZJ;
                    } else {
                        j = 0;
                    }
                    BaseMonitor.LJIILIIL(jSONObject, "game_id", j);
                    if (c2479009gn3 != null) {
                        i = c2479009gn3.LIZLLL;
                    } else {
                        i = 0;
                    }
                    BaseMonitor.LJIILIIL(jSONObject, "play_kind", i);
                    BaseMonitor.LJIILIIL(jSONObject, "room_id", id4);
                    if (c2479009gn3 != null) {
                        j2 = c2479009gn3.LIZ;
                    } else {
                        j2 = 0;
                    }
                    BaseMonitor.LJIILIIL(jSONObject, "switch_id", j2);
                    BaseMonitor.LJIILJJIL(jSONObject, "user_id", userID);
                    if (c2518909nE2 != null) {
                        j3 = c2518909nE2.LIZ;
                    }
                    BaseMonitor.LJIILIIL(jSONObject, "invite_id", j3);
                    if (e instanceof ApiException) {
                        BaseMonitor.LJIILIIL(jSONObject, "error_code", ((ApiException) e).getErrorCode());
                    } else if (e instanceof HttpResponseException) {
                        BaseMonitor.LJIILIIL(jSONObject, "http_status_code", ((HttpResponseException) e).getStatusCode());
                    } else {
                        BaseMonitor.LJIIL(jSONObject, "error_code", 0);
                    }
                    BaseMonitor.LJIILJJIL(jSONObject, "error_msg", e.getMessage());
                    C936910aNa.LJIIIIZZ("ttlive_wgamex_invite_audience_open_game_error", 1, jSONObject);
                }
            }
        }
    }
}
