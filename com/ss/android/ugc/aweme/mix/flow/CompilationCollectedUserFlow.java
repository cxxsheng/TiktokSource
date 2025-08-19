package com.ss.android.ugc.aweme.mix.flow;

import X.C554320Lhr;
import X.C554370Lhw;
import Y.AActionS577S0100000_13;
import Y.AConsumerS100S0100000_13;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.mix.model.MixCollectedUserResponse;
import com.ss.android.ugc.aweme.mix.model.MixCollectedUserStruct;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class CompilationCollectedUserFlow extends BaseDataFlowViewModel<MixCollectedUserStruct, C554370Lhw<MixCollectedUserStruct>> {
    public final Function1<MixCollectedUserStruct, String> A;
    public final Lazy B;
    public String C;
    public String D;
    public String E;
    public final String u;
    public boolean v;
    public CompositeDisposable w;
    public long x;
    public int y;
    public final Set<String> z;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw<MixCollectedUserStruct> ql1() {
        final Function1<MixCollectedUserStruct, String> function1 = this.A;
        return new C554370Lhw<MixCollectedUserStruct>(function1) { // from class: X.0Lkl
            @Override // X.C554370Lhw
            public final void LIZLLL(List<MixCollectedUserStruct> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                Iterator<MixCollectedUserStruct> it = list.iterator();
                while (it.hasNext()) {
                    MixCollectedUserStruct next = it.next();
                    if (next.getUid() == null || Intrinsics.areEqual(next.getUid(), GeckoXAdapter.INVALID_BUCKET_ID)) {
                        it.remove();
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final boolean Yk1() {
        if (super.Yk1() && !this.v) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void fl1() {
        this.w.dispose();
        this.w = new CompositeDisposable();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void jl1() {
        this.w.dispose();
        this.w = new CompositeDisposable();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.w.dispose();
        this.w.clear();
        this.v = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) throws JSONException {
        CrashlyticsWrapper.log("CompilationCollected", "doLoadMoreDownwards()");
        Gl1(this.x, 1, new ALambdaS897S0100000_13(this, 562), new ALambdaS897S0100000_13(this, 563));
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) throws JSONException {
        CrashlyticsWrapper.log("CompilationCollected", "doRefresh()");
        Gl1(0L, 0, new ALambdaS897S0100000_13(this, 564), new ALambdaS897S0100000_13(this, 565));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationCollectedUserFlow(String mixId) {
        super(new C554320Lhr(false, false, false, false, 27));
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        this.u = mixId;
        this.w = new CompositeDisposable();
        this.z = new LinkedHashSet();
        this.A = AFLambdaS367S0000000_13.get$arr$(175);
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(393));
        this.C = "";
        this.D = "";
        this.E = "";
    }

    public final void Fl1(List<MixCollectedUserStruct> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String uid = ((MixCollectedUserStruct) obj).getUid();
                if (uid != null && uid.length() != 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String uid2 = ((MixCollectedUserStruct) it.next()).getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                arrayList2.add(uid2);
            }
            if (!arrayList2.isEmpty()) {
                this.z.addAll(arrayList2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void yl1(java.util.List<com.ss.android.ugc.aweme.mix.model.MixCollectedUserStruct> r9, boolean r10) {
        /*
            r8 = this;
            r6 = 0
            if (r9 == 0) goto L1a
            boolean r0 = r9.isEmpty()
            if (r0 != 0) goto L1a
            r0 = 0
        La:
            r5 = 0
            r4 = 6
            if (r0 == 0) goto L1c
            if (r10 == 0) goto L1c
            int r0 = r8.y
            if (r0 >= r4) goto L1c
            r8.v = r6
            r8.kl1(r5)
            return
        L1a:
            r0 = 1
            goto La
        L1c:
            if (r9 == 0) goto L4c
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r3 = r9.iterator()
        L27:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L46
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.mix.model.MixCollectedUserStruct r0 = (com.ss.android.ugc.aweme.mix.model.MixCollectedUserStruct) r0
            java.util.Set<java.lang.String> r1 = r8.z
            java.lang.String r0 = r0.getUid()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L27
            r7.add(r2)
            goto L27
        L46:
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L58
        L4c:
            if (r10 == 0) goto L58
            int r0 = r8.y
            if (r0 >= r4) goto L58
            r8.v = r6
            r8.kl1(r5)
            return
        L58:
            r8.y = r6
            super.yl1(r9, r10)
            r8.Fl1(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.flow.CompilationCollectedUserFlow.yl1(java.util.List, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void Dl1(List<MixCollectedUserStruct> list, boolean z, boolean z2) {
        if ((list == null || list.isEmpty()) && z && this.y < 6) {
            this.v = false;
            ml1(null);
        } else {
            this.y = 0;
            super.Dl1(list, z, false);
            Fl1(list);
        }
    }

    public final void Gl1(long j, int i, Function1<? super MixCollectedUserResponse, Unit> function1, Function1<? super Throwable, Unit> function12) throws JSONException {
        if (this.v) {
            return;
        }
        this.v = true;
        this.y++;
        JSONArray jSONArray = new JSONArray();
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) this.D, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == 1) {
            jSONArray.put(CollectionsKt___CollectionsKt.first((List) arrayList));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        this.D = "";
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mix_id", this.u);
            jSONObject.put("cursor", j);
            jSONObject.put("notice_id", this.C);
            jSONObject.put("count", 20);
            jSONObject.put("uid_list", jSONArray);
            jSONObject.put("enter_from", this.E);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.flo.com266", "lo", "java/lang/Exception", ProfileManager.VERSION);
        }
        Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        MixDetailApi mixDetailApi = (MixDetailApi) this.B.getValue();
        int i2 = this.y;
        String str = this.C;
        Intrinsics.checkNotNull(requestBodyCreate);
        this.w.add(mixDetailApi.getMixCollectedUserList(i, i2, str, requestBodyCreate).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnTerminate(new AActionS577S0100000_13(this, 4)).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS236S0300000_13(this, (CompilationCollectedUserFlow) function1, (Function1<? super MixCollectedUserResponse, Unit>) function12, (Function1<? super Throwable, Unit>) 27), 89), new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, (CompilationCollectedUserFlow) function12, (Function1<? super Throwable, Unit>) 114), 89)));
    }
}
