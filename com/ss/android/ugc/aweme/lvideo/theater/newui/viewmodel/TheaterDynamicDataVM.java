package com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel;

import X.C09HY;
import X.C09L5;
import X.C2388209Hh;
import X.C410370FwG;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.lvideo.EntEntityBlockType;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp.LvTheaterDynamicABExp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterSkinConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class TheaterDynamicDataVM extends C09HY<JSONObject, JSONObject> {
    public JSONObject k;
    public JSONObject l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<C09L5> f11161m = new ArrayList<>();

    @Override // X.C09HY
    public final List<Object> Yk1() {
        return this.f11161m;
    }

    @Override // X.C09HY
    public final String al1() {
        C2388209Hh c2388209Hh = C2388209Hh.LIZ;
        JSONObject jSONObject = this.k;
        c2388209Hh.getClass();
        return C2388209Hh.LJI(jSONObject, MiPushMessage.KEY_TITLE);
    }

    @Override // X.C09HY
    public final EntTheaterSkinConfig bl1() {
        C2388209Hh c2388209Hh = C2388209Hh.LIZ;
        JSONObject jSONObject = this.k;
        c2388209Hh.getClass();
        JSONObject jSONObjectLJFF = C2388209Hh.LJFF(jSONObject, "skin_config");
        if (jSONObjectLJFF != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJFF);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            try {
                return (EntTheaterSkinConfig) new Gson().fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, EntTheaterSkinConfig.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "toEntTheaterSkinConfig", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public final LogPbBean gl1() {
        C2388209Hh c2388209Hh = C2388209Hh.LIZ;
        JSONObject jSONObject = this.k;
        c2388209Hh.getClass();
        JSONObject jSONObjectLJFF = C2388209Hh.LJFF(jSONObject, "log_pb");
        if (jSONObjectLJFF != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJFF);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            try {
                return (LogPbBean) new Gson().fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, LogPbBean.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.JsonUtils", "toLogPbBean", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public final void hl1(Function0<Unit> function0) {
        if (this.i.getValue() != LoadState.Refreshing) {
            LoadState value = this.i.getValue();
            LoadState loadState = LoadState.Loading;
            if (value != loadState) {
                C2388209Hh c2388209Hh = C2388209Hh.LIZ;
                JSONObject jSONObject = this.l;
                c2388209Hh.getClass();
                if (C2388209Hh.LIZJ(jSONObject)) {
                    this.i.setValue(loadState);
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(this.j), null, new TheaterDynamicDataVM$loadMoreRecommend$1(this, function0, null), 2, null);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object il1(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<X.C09L5>>> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshHistory$1
            if (r0 == 0) goto L65
            r4 = r12
            com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshHistory$1 r4 = (com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshHistory$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L65
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r2 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L29
            if (r0 != r1) goto L6b
            kotlin.ResultKt.throwOnFailure(r2)
        L22:
            kotlin.Result r2 = (kotlin.Result) r2
            java.lang.Object r0 = r2.m1875unboximpl()
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r2)
            r4.L$0 = r11
            r4.label = r1
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r4)
            r2.<init>(r0, r1)
            r2.initCancellability()
            kotlinx.coroutines.CoroutineScope r5 = androidx.lifecycle.ViewModelKt.getViewModelScope(r11)
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            X.09HZ r0 = r11.j
            kotlin.coroutines.CoroutineContext r6 = r1.plus(r0)
            r7 = 0
            com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshHistory$2$1 r8 = new com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshHistory$2$1
            r8.<init>(r11, r2, r7)
            r9 = 2
            r10 = r7
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            java.lang.Object r2 = r2.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto L62
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        L62:
            if (r2 != r3) goto L22
            return r3
        L65:
            com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshHistory$1 r4 = new com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM$refreshHistory$1
            r4.<init>(r11, r12)
            goto L12
        L6b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM.il1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void fl1(List list) {
        Object obj;
        Object next;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        List<Object> list2;
        if (list != null && !LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                obj = null;
                List<Object> list3 = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                JSONObject jSONObject3 = ((C09L5) next2).LIZJ;
                if (jSONObject3 != null) {
                    C2388209Hh.LIZ.getClass();
                    if (C2388209Hh.LIZLLL(jSONObject3, "block_type") == EntEntityBlockType.HOT_LIVE.getValue()) {
                        JSONArray jSONArrayLJ = C2388209Hh.LJ(jSONObject3, "item_list");
                        if (jSONArrayLJ != null) {
                            list3 = BtmExtKt.toList(jSONArrayLJ);
                        }
                        if (!C410370FwG.LIZ(list3)) {
                            arrayList.add(next2);
                        }
                    }
                }
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    JSONObject jSONObject4 = ((C09L5) next).LIZJ;
                    if (jSONObject4 != null) {
                        C2388209Hh.LIZ.getClass();
                        if (C2388209Hh.LIZLLL(jSONObject4, "block_type") != EntEntityBlockType.BANNER.getValue()) {
                            continue;
                        } else {
                            JSONArray jSONArrayLJ2 = C2388209Hh.LJ(jSONObject4, "item_list");
                            if (jSONArrayLJ2 != null) {
                                list2 = BtmExtKt.toList(jSONArrayLJ2);
                            } else {
                                list2 = null;
                            }
                            if (!C410370FwG.LIZ(list2)) {
                                break;
                            }
                        }
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C09L5 c09l5 = (C09L5) next;
            if (c09l5 != null && (jSONObject2 = c09l5.LIZJ) != null) {
                C2388209Hh.LIZ.getClass();
                JSONArray jSONArrayLJ3 = C2388209Hh.LJ(jSONObject2, "item_list");
                if (jSONArrayLJ3 != null) {
                    C2388209Hh.LIZIZ(jSONArrayLJ3, AFLambdaS356S0000000_4.get$arr$(430));
                }
            }
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next3 = it3.next();
                JSONObject jSONObject5 = ((C09L5) next3).LIZJ;
                if (jSONObject5 != null) {
                    C2388209Hh.LIZ.getClass();
                    if (C2388209Hh.LJIIIIZZ(jSONObject5)) {
                        obj = next3;
                        break;
                    }
                }
            }
            C09L5 c09l52 = (C09L5) obj;
            if (c09l52 != null && (jSONObject = c09l52.LIZJ) != null) {
                C2388209Hh.LIZ.getClass();
                JSONArray jSONArrayLJ4 = C2388209Hh.LJ(jSONObject, "item_list");
                if (jSONArrayLJ4 != null) {
                    C2388209Hh.LIZIZ(jSONArrayLJ4, AFLambdaS356S0000000_4.get$arr$(431));
                }
            }
        }
    }

    @Override // X.C09HY
    public final void cl1(Function0 function0, Function0 afterRefresh, boolean z) {
        Intrinsics.checkNotNullParameter(afterRefresh, "afterRefresh");
        if (LvTheaterDynamicABExp.LIZ()) {
            PageState value = this.h.getValue();
            PageState pageState = PageState.Loading;
            if (value != pageState) {
                PageState value2 = this.h.getValue();
                PageState pageState2 = PageState.Refresh;
                if (value2 != pageState2) {
                    if (!z) {
                        pageState = pageState2;
                    }
                    if (this.h.getValue() == pageState) {
                        return;
                    }
                    this.h.setValue(pageState);
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(this.j), null, new TheaterDynamicDataVM$refreshPage$1(this, afterRefresh, function0, null), 2, null);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void el1(boolean r12, java.lang.Object r13, boolean r14, kotlin.jvm.functions.Function0<kotlin.Unit> r15, java.util.List<X.C09L5> r16) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM.el1(boolean, java.lang.Object, boolean, kotlin.jvm.functions.Function0, java.util.List):void");
    }
}
