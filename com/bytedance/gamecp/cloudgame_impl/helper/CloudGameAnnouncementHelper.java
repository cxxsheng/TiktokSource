package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1208;
import X.AnonymousClass1258;
import X.C123S;
import X.C125K;
import X.C125M;
import X.C125N;
import X.C125O;
import X.C1753206n1;
import X.C197347123a;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.common.setting.LiveConfigSettingKeys;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameAnnouncementHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes35.dex */
public final class CloudGameAnnouncementHelper extends AbstractC197420125v {
    public HybridCard c;
    public final CompositeDisposable d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public Function0<Unit> h;
    public boolean i;
    public final Lazy j;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        HybridCard hybridCard = this.c;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.c = null;
        this.d.clear();
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        HybridCard hybridCard = this.c;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.c = null;
        this.i = true;
    }

    public final CopyOnWriteArrayList<C125N> LJIIJJI() {
        return (CopyOnWriteArrayList) this.f.getValue();
    }

    public final boolean LJIIJ() {
        if ((!((ArrayList) this.e.getValue()).isEmpty()) || (!LJIIJJI().isEmpty())) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIIZZ() {
        int iIntValue;
        super.LJIIIIZZ();
        if (LJIIJ()) {
            CloudGameDialogHelper cloudGameDialogHelper = this.a.LJ;
            cloudGameDialogHelper.getClass();
            ThreadUtils.LIZJ(new C123S(cloudGameDialogHelper));
        }
        if (!((ArrayList) this.g.getValue()).isEmpty()) {
            Iterator it = ((ArrayList) this.g.getValue()).iterator();
            while (it.hasNext()) {
                final C125N c125n = (C125N) it.next();
                Handler handler = (Handler) this.j.getValue();
                Runnable runnable = new Runnable() { // from class: X.125P
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIL(c125n);
                    }
                };
                Integer num = c125n.LIZ.LJII;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                handler.postDelayed(runnable, iIntValue * 1000);
            }
            ((ArrayList) this.g.getValue()).clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [T, com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent] */
    public final HybridCard LJIILIIL() {
        String str;
        HybridCard hybridCard = this.c;
        if (hybridCard != null) {
            return hybridCard;
        }
        String strLIZ = LiveConfigSettingKeys.LIVE_GMCP_CG_ANNOUNCEMENT_LYNX_CONFIG.getValue().LIZ();
        ArrayList arrayList = (ArrayList) this.e.getValue();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C125M) it.next()).LIZ);
        }
        CopyOnWriteArrayList<C125N> copyOnWriteArrayListLJIIJJI = LJIIJJI();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayListLJIIJJI, 10));
        Iterator<C125N> it2 = copyOnWriteArrayListLJIIJJI.iterator();
        while (it2.hasNext()) {
            arrayList3.add(it2.next().LIZ);
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(strLIZ).buildUpon().appendQueryParameter("announce_popup_list", C1753206n1.LIZ(arrayList2)).appendQueryParameter("game_popup_list", C1753206n1.LIZ(arrayList3));
        if (this.i) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        final String string = builderAppendQueryParameter.appendQueryParameter("is_first_frame", str).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (this.i) {
            this.i = false;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LJIIJJI = this.a.LJIILJJIL.LJIIJJI(string, new CommonLifecycle() { // from class: X.125R
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                super.onLoadSuccess(view);
                this.LIZ.c = objectRef.element;
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.LIZ.a.LJIILJJIL.LJIILJJIL(string, false);
                CloudGameAnnouncementHelper cloudGameAnnouncementHelper = this.LIZ;
                HybridCard hybridCard2 = cloudGameAnnouncementHelper.c;
                if (hybridCard2 != null) {
                    hybridCard2.release();
                }
                cloudGameAnnouncementHelper.c = null;
                return super.onFallback(i, errorMessage);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str2, String str3) {
                this.LIZ.a.LJIILJJIL.LJIILJJIL(string, false);
                CloudGameAnnouncementHelper cloudGameAnnouncementHelper = this.LIZ;
                HybridCard hybridCard2 = cloudGameAnnouncementHelper.c;
                if (hybridCard2 != null) {
                    hybridCard2.release();
                }
                cloudGameAnnouncementHelper.c = null;
            }
        });
        objectRef.element = LJIIJJI;
        if (LJIIJJI != 0) {
            LJIIJJI.load(null, null);
        }
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("receiveAnnouncementMsg").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        AnonymousClass1208.LIZ(AnonymousClass1208.LIZJ(observableObserveOn, new ALambdaS923S0100000_39(this, 391)), this.d);
        return (HybridCard) objectRef.element;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameAnnouncementHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.d = new CompositeDisposable();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(120));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(234));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(233));
        this.i = true;
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Handler>() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameAnnouncementHelper$delayDialogHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CloudGameAnnouncementHelper$delayDialogHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJIIL(C125N c125n) {
        C125K c125k = c125n.LIZ;
        HybridCard hybridCard = this.c;
        if (hybridCard != null) {
            try {
                C197347123a.LIZLLL("CGAnnouncementBusiness", "sendMsgToLynx ->>>");
                HashMap map = new HashMap();
                map.put("game_popup", LJIILJJIL(c125k));
                hybridCard.sendJsEvent("sendAnnouncementMsg", map);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo6", "senmstly", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        LJIIJJI().add(c125n);
        if (this.a.LJ.f != null && (!r0.isDetached())) {
            return;
        }
        CloudGameDialogHelper cloudGameDialogHelper = this.a.LJ;
        cloudGameDialogHelper.getClass();
        ThreadUtils.LIZJ(new C123S(cloudGameDialogHelper));
    }

    public static Map LJIILJJIL(C125K c125k) {
        ArrayList arrayList;
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("id", c125k.LIZ);
        pairArr[1] = TuplesKt.to("type", c125k.LIZLLL);
        pairArr[2] = TuplesKt.to(MiPushMessage.KEY_TITLE, c125k.LIZIZ);
        List<C125O> list = c125k.LIZJ;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C125O c125o : list) {
                arrayList.add(MapsKt__MapsKt.mapOf(TuplesKt.to("url", c125o.LIZ), TuplesKt.to("text", c125o.LIZIZ), TuplesKt.to("width", c125o.LIZJ), TuplesKt.to("height", c125o.LIZLLL)));
            }
        } else {
            arrayList = null;
        }
        pairArr[3] = TuplesKt.to("game_popup_content", arrayList);
        pairArr[4] = TuplesKt.to("priority", Integer.valueOf(c125k.LJI));
        pairArr[5] = TuplesKt.to("total_limit", Integer.valueOf(c125k.LJFF));
        pairArr[6] = TuplesKt.to("daily_limit", Integer.valueOf(c125k.LJ));
        pairArr[7] = TuplesKt.to("delay_time", c125k.LJII);
        return MapsKt__MapsKt.mapOf(pairArr);
    }
}
