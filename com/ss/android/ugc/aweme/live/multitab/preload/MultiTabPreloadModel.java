package com.ss.android.ugc.aweme.live.multitab.preload;

import X.AbstractC272200Aet;
import X.C0ZTI;
import X.C1440650nU4;
import X.C2284211EMe;
import X.C286000B2t;
import X.C302960BnP;
import X.C913410Zlg;
import X.C913420Zlh;
import X.C925300a4r;
import X.C926760a7D;
import X.C926850a7M;
import X.InterfaceC272740Afl;
import X.InterfaceC278250Aoe;
import X.InterfaceC282640Avj;
import X.InterfaceC922840a0t;
import X.InterfaceC926770a7E;
import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveMultiTabOptConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.area.api.FeedApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS48S0210000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class MultiTabPreloadModel implements InterfaceC926770a7E, C0ZTI {
    public final /* synthetic */ C913420Zlh a;
    public final C2284211EMe b;
    public final boolean c;
    public final String d;
    public final Lazy e;
    public AbstractC272200Aet f;
    public InterfaceC282640Avj g;
    public int h;
    public Bundle i;
    public boolean j;
    public Disposable k;
    public final List<InterfaceC922840a0t> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Boolean> f11055m;
    public boolean n;
    public final LiveMultiTabOptConfig o;

    @Override // X.C0ZTI
    public final Map<String, Object> getLogInfo() {
        return this.a.getLogInfo();
    }

    @Override // X.InterfaceC926770a7E
    public final Room LIZ() {
        FeedItem feedItemLJIJI;
        AbstractC272200Aet abstractC272200Aet = this.f;
        if (abstractC272200Aet != null && (feedItemLJIJI = abstractC272200Aet.LJIJI(this.h)) != null) {
            return feedItemLJIJI.getRoom();
        }
        return null;
    }

    @Override // X.InterfaceC926770a7E
    public final void onDestroy() throws JSONException {
        InterfaceC278250Aoe interfaceC278250Aoe;
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = null;
        InterfaceC272740Afl interfaceC272740Afl = this.f;
        if ((interfaceC272740Afl instanceof InterfaceC278250Aoe) && (interfaceC278250Aoe = (InterfaceC278250Aoe) interfaceC272740Afl) != null) {
            interfaceC278250Aoe.onDestroy();
        }
        this.f = null;
        this.i = null;
        this.h = 0;
        C913410Zlg.LIZ(this, "MultiTabPreloadModel", "onDestroy", "");
    }

    @Override // X.InterfaceC926770a7E
    public final void LIZIZ() throws JSONException {
        C926850a7M c926850a7MLIZ;
        Bundle bundle;
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.k = null;
        ((ArrayList) this.l).clear();
        if (this.c && (c926850a7MLIZ = C302960BnP.LIZ()) != null && (bundle = c926850a7MLIZ.c) != null) {
            bundle.remove("enter_preview_smooth");
        }
        InterfaceC282640Avj interfaceC282640Avj = this.g;
        if (interfaceC282640Avj != null) {
            InterfaceC282640Avj realAction = interfaceC282640Avj.getRealAction();
            Intrinsics.checkNotNull(realAction);
            this.h = realAction.getCurrentPosition();
        }
        this.g = null;
        C913410Zlg.LIZ(this, "MultiTabPreloadModel", "destroyDrawerFragment", "");
    }

    public final String LJII() {
        long j;
        if (this.j) {
            String replaceRecUrl = this.d;
            Intrinsics.checkNotNullExpressionValue(replaceRecUrl, "replaceRecUrl");
            return replaceRecUrl;
        }
        C1440650nU4 c1440650nU4 = new C1440650nU4("/webcast/feed/");
        c1440650nU4.LIZLLL("source_key", C286000B2t.LIZ(this.b));
        c1440650nU4.LIZIZ("need_map", 1);
        c1440650nU4.LIZJ("tab_id", this.b.LJFF());
        C926850a7M c926850a7MLIZ = C302960BnP.LIZ();
        if (c926850a7MLIZ != null) {
            j = c926850a7MLIZ.h;
        } else {
            j = 0;
        }
        c1440650nU4.LIZJ("draw_room_id", j);
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "build(...)");
        return strLJ;
    }

    @Override // X.InterfaceC926770a7E
    public final void LJ(Function0<Boolean> function0) {
        this.f11055m = function0;
    }

    @Override // X.InterfaceC926770a7E
    public final void LIZJ(final C926760a7D callback) throws JSONException {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start: callback");
        sb.append(callback);
        C913410Zlg.LIZ(this, "MultiTabPreloadModel", "createDrawerFragment", StringBuilderCache.release(sb));
        LJI(new InterfaceC922840a0t() { // from class: X.0a0H
            @Override // X.InterfaceC922840a0t
            public final void LIZIZ(AbstractC922880a0x errorReason) throws JSONException {
                Intrinsics.checkNotNullParameter(errorReason, "errorReason");
                callback.LIZ(errorReason);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("failed: errorReason(");
                sb2.append(errorReason);
                sb2.append(')');
                C913410Zlg.LIZIZ(this, "MultiTabPreloadModel", "createDrawerFragment", StringBuilderCache.release(sb2));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:103:0x01c8  */
            /* JADX WARN: Removed duplicated region for block: B:105:0x01d1  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00c6  */
            /* JADX WARN: Type inference failed for: r0v24, types: [X.0AhM] */
            @Override // X.InterfaceC922840a0t
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(final X.AbstractC272200Aet r13) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 477
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C922460a0H.LIZ(X.0Aet):void");
            }
        }, true);
    }

    @Override // X.InterfaceC926770a7E
    public final void LIZLLL(final Function1<? super Room, Unit> function1) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start: callback");
        sb.append(function1);
        C913410Zlg.LIZ(this, "MultiTabPreloadModel", "preload", StringBuilderCache.release(sb));
        LJI(new InterfaceC922840a0t() { // from class: X.0a0I
            @Override // X.InterfaceC922840a0t
            public final void LIZIZ(AbstractC922880a0x errorReason) {
                Intrinsics.checkNotNullParameter(errorReason, "errorReason");
            }

            @Override // X.InterfaceC922840a0t
            public final void LIZ(AbstractC272200Aet abstractC272200Aet) {
                FeedItem feedItemLJIJI;
                Room room;
                Function1<Room, Unit> function12;
                if (abstractC272200Aet != null && (feedItemLJIJI = abstractC272200Aet.LJIJI(this.LIZ.h)) != null && (room = feedItemLJIJI.getRoom()) != null && (function12 = function1) != null) {
                    function12.invoke(room);
                }
            }
        }, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC272200Aet LJFF(com.bytedance.android.livesdkapi.depend.model.live.Room r6) {
        /*
            r5 = this;
            boolean r0 = r5.c
            r4 = 0
            if (r0 == 0) goto L5d
            X.0a7M r0 = X.C302960BnP.LIZ()
            if (r0 == 0) goto Lba
            android.os.Bundle r3 = r0.c
        Ld:
            r5.i = r3
            com.bytedance.android.livesdkapi.service.ILiveService r2 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            if (r2 == 0) goto Lbd
            X.0a0u r1 = new X.0a0u
            r1.<init>()
            android.os.Bundle r0 = r5.i
            r1.LIZIZ = r0
            java.lang.String r0 = r5.LJII()
            r1.LIZ = r0
            r1.LIZJ = r6
            X.0Aet r3 = r2.createRoomListProvider(r1)
            if (r3 == 0) goto Lbd
            com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig$Companion r1 = com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig.LJIIIIZZ
            X.1EMe r0 = r5.b
            int r2 = r0.LJIILIIL()
            r1.getClass()
            com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig r0 = com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig.Companion.LIZIZ()
            java.util.List r1 = r0.LIZIZ()
            if (r1 != 0) goto L43
            java.util.List<java.lang.Integer> r1 = com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig.LJIILIIL
        L43:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L5c
            X.04OV r2 = new X.04OV
            java.lang.String r1 = r5.d
            java.lang.String r0 = "replaceRecUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.<init>(r1)
            r3.LJIL(r2)
        L5c:
            return r3
        L5d:
            if (r6 == 0) goto Lba
            X.0a1P r3 = new X.0a1P
            android.app.Application r1 = X.C442650HHg.LIZ()
            java.lang.String r0 = "getApplication(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.<init>(r1, r6)
            X.0a7M r0 = X.C302960BnP.LIZ()
            java.lang.String r2 = ""
            if (r0 == 0) goto L79
            java.lang.String r1 = r0.e
            if (r1 != 0) goto L7a
        L79:
            r1 = r2
        L7a:
            X.0a0d r0 = r3.LIZIZ
            r0.LJ = r1
            X.0a7M r0 = X.C302960BnP.LIZ()
            if (r0 == 0) goto L88
            java.lang.String r1 = r0.f
            if (r1 != 0) goto L89
        L88:
            r1 = r2
        L89:
            X.0a0d r0 = r3.LIZIZ
            r0.LJFF = r1
            android.os.Bundle r3 = r3.LIZIZ()
            X.C276370Alc.LIZ(r3)
            java.lang.String r0 = r6.getRequestId()
            if (r0 == 0) goto L9b
            r2 = r0
        L9b:
            java.lang.String r0 = "request_id"
            r3.putString(r0, r2)
            java.lang.String r2 = "live.intent.extra.ROOM_ID"
            long r0 = r6.getId()
            r3.putLong(r2, r0)
            java.lang.String r1 = "live.intent.extra.is_multi_tab_container"
            r0 = 1
            r3.putBoolean(r1, r0)
            java.lang.String r1 = "live.intent.extra.DESIRED_TOP_SPACE_HEIGHT"
            int r0 = X.C14HE.LJIIJJI()
            r3.putInt(r1, r0)
            goto Ld
        Lba:
            r3 = r4
            goto Ld
        Lbd:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.multitab.preload.MultiTabPreloadModel.LJFF(com.bytedance.android.livesdkapi.depend.model.live.Room):X.0Aet");
    }

    public final void LJI(InterfaceC922840a0t interfaceC922840a0t, boolean z) throws JSONException {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start: callback(");
        sb.append(interfaceC922840a0t);
        sb.append("), retry(");
        sb.append(z);
        sb.append(')');
        C913410Zlg.LIZ(this, "MultiTabPreloadModel", "getOrGenerateProvider", StringBuilderCache.release(sb));
        AbstractC272200Aet abstractC272200Aet = this.f;
        if (abstractC272200Aet != null) {
            if (interfaceC922840a0t != null) {
                interfaceC922840a0t.LIZ(abstractC272200Aet);
            }
            C913410Zlg.LIZ(this, "MultiTabPreloadModel", "getOrGenerateProvider", "succeed: reuse provider");
            return;
        }
        String str2 = null;
        if (this.c) {
            AbstractC272200Aet abstractC272200AetLJFF = LJFF(null);
            if (abstractC272200AetLJFF != null) {
                this.f = abstractC272200AetLJFF;
                if (interfaceC922840a0t != null) {
                    interfaceC922840a0t.LIZ(abstractC272200AetLJFF);
                }
                C913410Zlg.LIZ(this, "MultiTabPreloadModel", "getOrGenerateProvider", "succeed: first tab first enter");
                return;
            }
            return;
        }
        if (interfaceC922840a0t != null && (!((ArrayList) this.l).contains(interfaceC922840a0t))) {
            ((ArrayList) this.l).add(interfaceC922840a0t);
        }
        if (this.k == null) {
            FeedApi.LIZ.getClass();
            FeedApi feedApiLIZ = C925300a4r.LIZ();
            String strLJII = LJII();
            StringBuilder sb2 = StringBuilderCache.get();
            C926850a7M c926850a7MLIZ = C302960BnP.LIZ();
            if (c926850a7MLIZ != null) {
                str = c926850a7MLIZ.e;
            } else {
                str = null;
            }
            sb2.append(str);
            sb2.append('_');
            C926850a7M c926850a7MLIZ2 = C302960BnP.LIZ();
            if (c926850a7MLIZ2 != null) {
                str2 = c926850a7MLIZ2.f;
            }
            sb2.append(str2);
            this.k = feedApiLIZ.feed(strLJII, 0L, 1, StringBuilderCache.release(sb2), "refresh", 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS48S0210000_22(this, z, interfaceC922840a0t, 9), 232), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 606), 232));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MultiTabPreloadModel(X.C2284211EMe r7, boolean r8, int r9) {
        /*
            r6 = this;
            java.lang.String r0 = "itemTab"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6.<init>()
            X.0Zlh r0 = X.C913410Zlg.LIZJ(r9)
            r6.a = r0
            r6.b = r7
            r6.c = r8
            X.0nU4 r4 = new X.0nU4
            java.lang.String r0 = "/webcast/feed/"
            r4.<init>(r0)
            X.0a7M r0 = X.C302960BnP.LIZ()
            r3 = 1
            if (r0 == 0) goto L5c
            java.util.List<? extends X.1EMe> r0 = r0.d
            if (r0 == 0) goto L5c
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r2 = r0.iterator()
        L2d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.1EMe r0 = (X.C2284211EMe) r0
            boolean r0 = r0.LJIJ()
            if (r0 == 0) goto L2d
            r5.add(r1)
            goto L2d
        L44:
            boolean r0 = r5.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L5c
            r0 = 0
            java.lang.Object r0 = r5.get(r0)
            X.1EMe r0 = (X.C2284211EMe) r0
            if (r0 == 0) goto L5c
            java.lang.String r1 = X.C286000B2t.LIZ(r0)
            if (r1 == 0) goto L5c
            goto L5e
        L5c:
            java.lang.String r1 = "drawtab_hot_multi_tab"
        L5e:
            java.lang.String r0 = "source_key"
            r4.LIZLLL(r0, r1)
            java.lang.String r0 = "need_map"
            r4.LIZIZ(r0, r3)
            X.1EMe r0 = r6.b
            long r1 = r0.LJFF()
            java.lang.String r0 = "tab_id"
            r4.LIZJ(r0, r1)
            X.0a7M r0 = X.C302960BnP.LIZ()
            if (r0 == 0) goto La8
            long r1 = r0.h
        L7b:
            java.lang.String r0 = "draw_room_id"
            r4.LIZJ(r0, r1)
            java.lang.String r0 = r4.LJ()
            r6.d = r0
            r0 = 938(0x3aa, float:1.314E-42)
            kotlin.jvm.internal.AFLambdaS320S0000000_22 r0 = kotlin.jvm.internal.AFLambdaS320S0000000_22.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS320S0000000_22 r0 = (kotlin.jvm.internal.AFLambdaS320S0000000_22) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r6.e = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.l = r0
            r6.n = r3
            kotlin.Lazy<com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveMultiTabOptConfig> r0 = com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveMultiTabOptConfig.LJI
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveMultiTabOptConfig r0 = (com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveMultiTabOptConfig) r0
            r6.o = r0
            return
        La8:
            r1 = 0
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.multitab.preload.MultiTabPreloadModel.<init>(X.1EMe, boolean, int):void");
    }
}
