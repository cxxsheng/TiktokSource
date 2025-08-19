package com.bytedance.android.shopping.anchorv4.tracker;

import X.C0CYT;
import X.C335110CyA;
import X.InterfaceC328930CoC;
import Y.AConsumerS95S0100000_7;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.anchorv4.data.api.AnchorV4Api;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class AnchorV4TrackerImpl {
    public final AnchorV4VM LIZ;
    public InterfaceC328930CoC LIZIZ;
    public final Set<String> LIZJ;
    public Map<String, ? extends Object> LIZLLL;
    public Map<String, ? extends Object> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public final void LIZJ() {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C0CYT c0cyt : (List) this.LJII.getValue()) {
            if (!((Set) this.LJFF.getValue()).contains(StringsKt__StringsKt.split$default((CharSequence) c0cyt.LIZ(), new String[]{"_i"}, false, 0, 6, (Object) null).get(0)) && linkedHashSet.add(c0cyt.LIZIZ())) {
                arrayList.add(c0cyt);
            }
        }
        ((List) this.LJII.getValue()).clear();
        ((List) this.LJII.getValue()).addAll(arrayList);
        for (C0CYT c0cyt2 : (List) this.LJII.getValue()) {
            InterfaceC328930CoC interfaceC328930CoC = this.LIZIZ;
            if (interfaceC328930CoC != null) {
                interfaceC328930CoC.nk0(null, "pdp_module_std_missing", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("current_event", c0cyt2.LIZIZ()), TuplesKt.to("btm", c0cyt2.LIZ()), TuplesKt.to(Scene.SCENE_SERVICE, "Android")));
            }
        }
        AnchorV4Api.LIZ.getClass();
        SchedulerUtilKt.io2main(C335110CyA.LIZIZ.saveEventRelations(ECHybridGsonUtilKt.toJSONObject(this.LJI.getValue()))).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(93), 36), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(94), 36));
    }

    public final AnchorV4TrackerImpl LJFF(String str) {
        if (CollectionsKt___CollectionsKt.contains(this.LIZJ, str)) {
            return null;
        }
        return this;
    }

    public AnchorV4TrackerImpl(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.LIZ = anchorV4VM;
        this.LIZJ = new LinkedHashSet();
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(322));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(321));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(323));
        anchorV4VM.H0 = this;
    }

    public static void LJ(AnchorV4TrackerImpl anchorV4TrackerImpl, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        anchorV4TrackerImpl.LIZ(eventName, true, "", false, null);
    }

    public final void LIZLLL(View view, String btmId, PageFinder pageFinder) {
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        if (pageFinder == null) {
            if (view != null) {
                try {
                    pageFinder = PageFinder.via(view);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.tra8.AnchorV4TrackerImpl", "pushBtmId", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                    return;
                }
            } else {
                return;
            }
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        Intrinsics.checkNotNull(pageFinder);
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(btmId, pageFinder);
        if (mapCreateReportParams != null && !mapCreateReportParams.isEmpty() && mapCreateReportParams != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(mapCreateReportParams);
            Map<String, ? extends Object> map = this.LIZLLL;
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            this.LIZLLL = linkedHashMap;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0181, code lost:
    
        r15 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r22, boolean r23, java.lang.String r24, boolean r25, com.bytedance.android.btm.api.model.PageFinder r26) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl.LIZ(java.lang.String, boolean, java.lang.String, boolean, com.bytedance.android.btm.api.model.PageFinder):void");
    }
}
