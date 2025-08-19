package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.shareticket;

import X.C07OB;
import X.C07W3;
import X.C1915807Vp;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1913407Ur;
import Y.AConsumerS91S0100000_3;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.ability.PaidAuthApi;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidShareTicketAbility implements InterfaceC1913407Ur {
    public final IPaidSceneScope a;
    public final String b;
    public final CompositeDisposable c;
    public final Lazy d;
    public boolean e;
    public final boolean f;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
    }

    @Override // X.InterfaceC1913407Ur
    public final void NT() {
        if (this.a.getSceneContext().isCleared()) {
            return;
        }
        C07W3 value = this.a.getSceneContext().jl1().getValue();
        if (value == null) {
            LIZ("null shareResponse, openShareTicketHybridDialog failed");
            return;
        }
        if (this.e) {
            LIZ("dialog has showing, skip show");
            return;
        }
        String strLIZLLL = value.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openShareTicketHybridDialog : ");
        sb.append(strLIZLLL);
        LIZ(StringBuilderCache.release(sb));
        this.e = true;
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService != null) {
            FragmentActivity activityContext = this.a.getPaidScopeDataProvider().getActivityContext();
            Uri uri = Uri.parse(strLIZLLL);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            HybridDialog hybridDialogShowHybridDialog = iBaseBrowserService.showHybridDialog(activityContext, uri, null);
            if (hybridDialogShowHybridDialog != null) {
                hybridDialogShowHybridDialog.setOnDestroyCallback(new ALambdaS834S0100000_3(this, 428));
            }
        }
    }

    public final void LIZ(String str) {
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        ALogger.i(str2, StringBuilderCache.release(sb));
    }

    public PaidShareTicketAbility(IPaidSceneScope attachScene) {
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        this.a = attachScene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidShareTicketAbility[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(attachScene.getSceneEnum());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = new CompositeDisposable();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(382));
        this.f = true;
    }

    @Override // X.InterfaceC1913407Ur
    public final void V50(Function0<Unit> afterAction) {
        Long lValueOf;
        String str;
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value;
        Intrinsics.checkNotNullParameter(afterAction, "afterAction");
        if (this.a.getSceneEnum() != PaidSceneEnum.PAID_ROOM) {
            LIZ("PaidShareTicketAbility only support PAID_ROOM");
            return;
        }
        LIZ("start refreshShareTicketInfo");
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        if (this.a.getPaidSceneViewEntry().isPreview()) {
            str = "2";
        } else {
            str = ProfileManager.VERSION;
        }
        Disposable disposableSubscribe = ((PaidAuthApi) this.d.getValue()).checkHasShareTicket(strValueOf, "0", str, "0").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, (PaidShareTicketAbility) afterAction, (Function0<Unit>) 130), 606), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 927), 606));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        }
    }

    @Override // X.InterfaceC1913407Ur
    public final void j71(Function0<Unit> afterAction) {
        String str;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value;
        Intrinsics.checkNotNullParameter(afterAction, "afterAction");
        if (this.a.getSceneEnum() != PaidSceneEnum.PAID_ROOM) {
            LIZ("PaidShareTicketAbility only support PAID_ROOM");
            return;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        Long lValueOf = null;
        if (iUserService != null && iUserService.user() != null) {
            LIZ("start refreshInvestorShareTicketInfo");
            C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
            if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null) {
                lValueOf = Long.valueOf(value.getRoomId());
            }
            String strValueOf = String.valueOf(lValueOf);
            if (this.a.getPaidSceneViewEntry().isPreview()) {
                str = "2";
            } else {
                str = ProfileManager.VERSION;
            }
            PaidAuthApi paidAuthApi = (PaidAuthApi) this.d.getValue();
            IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService2 == null || (interfaceC1485280oe3User = iUserService2.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "";
            }
            Disposable disposableSubscribe = paidAuthApi.checkHasShareTicket(strValueOf, "0", str, currentUserIdStr).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, (PaidShareTicketAbility) afterAction, (Function0<Unit>) 129), 606), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 926), 606));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.c);
                return;
            }
            return;
        }
        LIZ("refreshInvestorShareTicketInfo current user null, skip");
    }
}
