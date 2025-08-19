package com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme;

import X.C1714770ucC;
import X.C1715010uca;
import X.C1729080uzH;
import X.C1729490uzw;
import X.C1729600v07;
import X.C1732790v5G;
import X.C1754270vdu;
import X.C576700Mcr;
import X.C576740Mcv;
import X.C580930Mjg;
import X.C958610awa;
import X.ComponentCallbacks2C1729540v01;
import X.InterfaceC1715230ucw;
import X.InterfaceC1729480uzv;
import X.InterfaceC1730520v1b;
import X.RunnableC1714890ucO;
import Y.AActionS594S0100000_34;
import Y.ACallableS127S0200000_34;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.ImAwemeCardOptimizeSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class AwemePreloadHandler implements InterfaceC1730520v1b {
    public static final /* synthetic */ int LJIIJJI = 0;
    public InterfaceC1715230ucw LJIIIIZZ;
    public boolean LJIIIZ;
    public final C1714770ucC LIZ = new C1714770ucC(this);
    public final List<InterfaceC1729480uzv> LIZIZ = new ArrayList();
    public final List<InterfaceC1729480uzv> LIZJ = new ArrayList();
    public final HashSet<String> LIZLLL = new HashSet<>();
    public final MutableLiveData<Message> LJ = new MutableLiveData<>();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(407));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(218));
    public final List<Message> LJII = new ArrayList();
    public final RunnableC1714890ucO LJIIJ = new Runnable() { // from class: X.0ucO
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (((ArrayList) this.a.LJII).isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            AwemePreloadHandler awemePreloadHandler = this.a;
            arrayList.addAll(awemePreloadHandler.LJII);
            ((ArrayList) awemePreloadHandler.LJII).clear();
            this.a.LJFF(arrayList);
        }
    };

    @Override // X.InterfaceC1730520v1b
    public final void destroy() {
        ((CompositeDisposable) this.LJFF.getValue()).clear();
        QmiHandler.removeCallbacks2((Handler) this.LJI.getValue(), this.LJIIJ);
        if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
            ComponentCallbacks2C1729540v01.a.LIZLLL(AwemePreloadMemoryOptExperiment.LIZ().LIZJ());
            C580930Mjg.LIZJ(ComponentCallbacks2C1729540v01.c, AwemePreloadMemoryOptExperiment.LIZ().LIZLLL());
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0ucO] */
    public AwemePreloadHandler() {
        boolean z = C1729080uzH.LIZ;
        C958610awa c958610awa = (C958610awa) ImAwemeCardOptimizeSetting.LIZIZ.getValue();
        C1729080uzH.LIZ = c958610awa.LIZ();
        C1729080uzH.LIZIZ = c958610awa.LIZJ();
    }

    @Override // X.InterfaceC1730520v1b
    public final boolean LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return C1729600v07.LJJIJ(msg);
    }

    public final void LIZJ(InterfaceC1729480uzv filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        ((ArrayList) this.LIZIZ).add(filter);
    }

    public final synchronized void LIZLLL(Message message) {
        this.LIZLLL.add(message.getUuid());
    }

    public final void LJFF(List<Message> list) {
        List<Message> listLIZ;
        if (this.LJIIIZ) {
            InterfaceC1715230ucw interfaceC1715230ucw = this.LJIIIIZZ;
            if (interfaceC1715230ucw != null && (listLIZ = interfaceC1715230ucw.LIZ()) != null && list != null) {
                list.addAll(listLIZ);
            }
            this.LJIIIZ = false;
        }
        ImTask.callInBackground("AwemePreloadHandler_handleMessageQueryAsync", new ACallableS127S0200000_34(this, list, 22));
    }

    public final synchronized void LJIIIZ(List<C1729490uzw> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            this.LIZLLL.remove(((C1729490uzw) it.next()).LIZ.getUuid());
        }
    }

    public static String LJII(Message message) {
        ReferenceInfo referenceInfo;
        Long l;
        if (C1729600v07.LJJIJL(message)) {
            Object contentObj = message.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
            }
            if (!(contentObj instanceof ShareAwemeContent)) {
                contentObj = null;
            }
            ShareAwemeContent shareAwemeContent = (ShareAwemeContent) contentObj;
            if (shareAwemeContent == null) {
                return null;
            }
            return shareAwemeContent.getCreateId();
        }
        if (!C576740Mcv.LIZJ(message) || (referenceInfo = message.getReferenceInfo()) == null || (l = referenceInfo.ref_message_type) == null || ((int) l.longValue()) != 8) {
            return null;
        }
        C576700Mcr.LIZ.getClass();
        RefMsgHint refMsgHintLJI = C576700Mcr.LJI(message);
        if (refMsgHintLJI == null) {
            return null;
        }
        BaseContent refMsgContent = refMsgHintLJI.getRefMsgContent();
        if (!(refMsgContent instanceof ShareAwemeContent)) {
            refMsgContent = null;
        }
        ShareAwemeContent shareAwemeContent2 = (ShareAwemeContent) refMsgContent;
        if (shareAwemeContent2 == null) {
            return null;
        }
        return shareAwemeContent2.getCreateId();
    }

    public static void LJ(AwemePreloadHandler awemePreloadHandler, List list) throws JSONException {
        awemePreloadHandler.getClass();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            boolean z = true;
            String str = null;
            int i = 0;
            while (it.hasNext()) {
                Message message = (Message) it.next();
                boolean z2 = C1729080uzH.LIZ;
                if (i < 20 && awemePreloadHandler.LIZ(message)) {
                    C1729490uzw c1729490uzw = new C1729490uzw(message, C1729600v07.LJIIIIZZ(message), null);
                    String str2 = c1729490uzw.LIZIZ;
                    if (str2 != null && str2.length() != 0) {
                        List<InterfaceC1729480uzv> list2 = awemePreloadHandler.LIZIZ;
                        if (!(list2 instanceof Collection) || !((ArrayList) list2).isEmpty()) {
                            Iterator it2 = ((ArrayList) list2).iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                if (((InterfaceC1729480uzv) it2.next()).LIZ(c1729490uzw)) {
                                    if (!awemePreloadHandler.LIZLLL.contains(c1729490uzw.LIZ.getUuid())) {
                                        i++;
                                        arrayList.add(c1729490uzw);
                                        C1715010uca.LIZ.put(message, Boolean.valueOf(C1732790v5G.LJIIIIZZ(message)));
                                    }
                                }
                            }
                        }
                    }
                    if (z) {
                        Message message2 = c1729490uzw.LIZ;
                        if (!message2.isSelf() && C1729600v07.LJJ(message2) && message2.getLocalExt().get("l:aweme_reply_and_comment_emoji_list") == null && Intrinsics.areEqual(ProfileManager.VERSION, message2.getExt().get("a:enable_recommend_emoji"))) {
                            arrayList.add(c1729490uzw);
                            str = c1729490uzw.LIZIZ;
                        } else {
                            str = null;
                        }
                        z = false;
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" querybatch aweme size ");
            sb.append(arrayList.size());
            IMLog.LIZ(StringBuilderCache.release(sb));
            if (arrayList.size() > 0) {
                awemePreloadHandler.LJIIIIZZ(str, arrayList, null);
            }
        }
    }

    @Override // X.InterfaceC1730520v1b
    public final void LIZIZ(List<Message> list, Function0<Unit> function0) {
        int i;
        ArrayList arrayList = new ArrayList();
        Iterator<Message> it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Message next = it.next();
            if (LIZ(next)) {
                C1729490uzw c1729490uzw = new C1729490uzw(next, C1729600v07.LJIIIIZZ(next), null);
                String strLJIIIIZZ = C1729600v07.LJIIIIZZ(next);
                if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0 && !this.LIZLLL.contains(next.getUuid())) {
                    List<InterfaceC1729480uzv> list2 = this.LIZIZ;
                    if (!(list2 instanceof Collection) || !((ArrayList) list2).isEmpty()) {
                        Iterator it2 = ((ArrayList) list2).iterator();
                        while (it2.hasNext()) {
                            if (((InterfaceC1729480uzv) it2.next()).LIZ(c1729490uzw)) {
                                arrayList.add(new C1729490uzw(next, strLJIIIIZZ, null));
                                break;
                            }
                        }
                    }
                    List<InterfaceC1729480uzv> list3 = this.LIZJ;
                    if (!(list3 instanceof Collection) || !((ArrayList) list3).isEmpty()) {
                        Iterator it3 = ((ArrayList) list3).iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            } else if (((InterfaceC1729480uzv) it3.next()).LIZ(c1729490uzw)) {
                                arrayList.add(new C1729490uzw(next, null, strLJIIIIZZ));
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            function0.invoke();
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = (arrayList.size() - 1) / 20;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                Observable observableFlatMap = Observable.just(arrayList.subList(i * 20, Math.min(i2 * 20, arrayList.size()))).flatMap(new AFunctionS466S0100000_34(new Function1<List<C1729490uzw>, ObservableSource<? extends String>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler$loadAwemeMessageInfo$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ ObservableSource<? extends String> invoke(List<C1729490uzw> list4) {
                        final List<C1729490uzw> data = list4;
                        Intrinsics.checkNotNullParameter(data, "data");
                        final AwemePreloadHandler awemePreloadHandler = this.this$0;
                        return Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler$loadAwemeMessageInfo$2.1
                            @Override // io.reactivex.ObservableOnSubscribe
                            public final void subscribe(final ObservableEmitter<String> it4) throws JSONException {
                                Intrinsics.checkNotNullParameter(it4, "it");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("queryBatch ");
                                sb.append(data.size());
                                IMLog.i(StringBuilderCache.release(sb));
                                AwemePreloadHandler awemePreloadHandler2 = awemePreloadHandler;
                                List<C1729490uzw> list5 = data;
                                Intrinsics.checkNotNull(list5);
                                awemePreloadHandler2.LJIIIIZZ(null, list5, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler.loadAwemeMessageInfo.2.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        it4.onNext("");
                                        it4.onComplete();
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        });
                    }
                }, 10));
                Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
                arrayList2.add(observableFlatMap);
                if (i == size) {
                    break;
                } else {
                    i = i2;
                }
            }
        }
        ((CompositeDisposable) this.LJFF.getValue()).add(Observable.merge(arrayList2).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(196), 62), new AConsumerS121S0100000_34(AFLambdaS383S0000000_25.get$arr$(406), 62), new AActionS594S0100000_34(function0, 5)));
    }

    public final void LJI(Message message, Object obj, String str) {
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("target is null msgId: ");
            sb.append(message.getMsgId());
            IMLog.i(StringBuilderCache.release(sb));
        }
        C1732790v5G.LIZ.getClass();
        String strLIZLLL = C1732790v5G.LIZLLL(message);
        String str2 = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        String strLJ = C1732790v5G.LJ(message);
        if (strLJ == null) {
            strLJ = "";
        }
        boolean zLJIIJ = C1732790v5G.LJIIJ(message, obj, str, "aweme_preloader");
        String strLIZLLL2 = C1732790v5G.LIZLLL(message);
        if (strLIZLLL2 == null) {
            strLIZLLL2 = "";
        }
        String strLJ2 = C1732790v5G.LJ(message);
        if (strLJ2 != null) {
            str2 = strLJ2;
        }
        if (!strLIZLLL.equals(strLIZLLL2) || !Intrinsics.areEqual(strLJ, str2) || zLJIIJ) {
            IMLog.i("update aweme state");
            this.LJ.setValue(message);
            this.LJIIIZ = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0124 A[EXC_TOP_SPLITTER, PHI: r8
      0x0124: PHI (r8v8 com.ss.android.ugc.aweme.feed.model.Aweme) = (r8v7 com.ss.android.ugc.aweme.feed.model.Aweme), (r8v16 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:46:0x0108, B:50:0x011a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r30, java.util.List r31, kotlin.jvm.functions.Function0 r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler.LJIIIIZZ(java.lang.String, java.util.List, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008a A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.ss.android.ugc.aweme.feed.model.Aweme] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.ss.android.ugc.aweme.im.sdk.chat.model.AwemeFilter] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(java.lang.String r15, java.util.List r16, java.util.List r17, java.util.List r18) {
        /*
            r14 = this;
            java.lang.String r2 = ":"
            boolean r0 = X.C1729080uzH.LIZ
            if (r0 != 0) goto L7
            return
        L7:
            java.util.Iterator r7 = r16.iterator()
        Lb:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r3 = r7.next()
            X.0uzw r3 = (X.C1729490uzw) r3
            java.lang.String r8 = r3.LIZIZ
            if (r8 != 0) goto L1d
            java.lang.String r8 = r3.LIZJ
        L1d:
            r13 = 0
            if (r8 == 0) goto L8a
            r0 = 2
            r10 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r8, r2, r10, r0, r13)     // Catch: java.lang.Exception -> L39
            if (r0 == 0) goto L45
            java.lang.String[] r9 = new java.lang.String[]{r2}     // Catch: java.lang.Exception -> L39
            r12 = 6
            r11 = r10
            java.util.List r0 = kotlin.text.StringsKt.split$default(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L39
            java.lang.Object r5 = r0.get(r10)     // Catch: java.lang.Exception -> L39
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L39
            goto L46
        L39:
            r6 = move-exception
            java.lang.String r5 = "c.s.a.u.aw.i.bu.cha.roo.pre1.aw.awe87"
            java.lang.String r4 = "ume"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r4, r1, r0)
        L45:
            r5 = r8
        L46:
            if (r18 == 0) goto L68
            java.util.Iterator r1 = r18.iterator()
        L4c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r4 = r1.next()
            com.ss.android.ugc.aweme.im.sdk.chat.model.AwemeFilter r4 = (com.ss.android.ugc.aweme.im.sdk.chat.model.AwemeFilter) r4
            java.lang.String r0 = r4.getAwemeId()
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L4c
        L62:
            com.bytedance.im.core.model.Message r0 = r3.LIZ
            r14.LJI(r0, r4, r15)
            goto Lb
        L68:
            java.lang.String r0 = "findFilterById is null"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            if (r17 == 0) goto L8a
            java.util.Iterator r1 = r17.iterator()
        L73:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r4 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            java.lang.String r0 = r4.getAid()
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L73
            goto L62
        L8a:
            com.bytedance.im.core.model.Message r0 = r3.LIZ
            r14.LJI(r0, r13, r15)
            goto Lb
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemePreloadHandler.LJIIJ(java.lang.String, java.util.List, java.util.List, java.util.List):void");
    }
}
