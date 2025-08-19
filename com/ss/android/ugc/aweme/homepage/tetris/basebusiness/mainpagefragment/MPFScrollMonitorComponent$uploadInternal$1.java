package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.C21629519e6;
import X.C2208591BPi;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.UploadReason;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFScrollMonitorComponent$uploadInternal$1", f = "MPFScrollMonitorComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class MPFScrollMonitorComponent$uploadInternal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $currentAweme;
    public final /* synthetic */ String $currentBottomTab;
    public final /* synthetic */ String $currentTopTab;
    public final /* synthetic */ boolean $isMainPager;
    public final /* synthetic */ UploadReason $reason;
    public final /* synthetic */ List<String> $snapshot;
    public final /* synthetic */ long $uploadMillis;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MPFScrollMonitorComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPFScrollMonitorComponent$uploadInternal$1(Aweme aweme, boolean z, String str, String str2, MPFScrollMonitorComponent mPFScrollMonitorComponent, long j, List<String> list, UploadReason uploadReason, Continuation<? super MPFScrollMonitorComponent$uploadInternal$1> continuation) {
        super(2, continuation);
        this.$currentAweme = aweme;
        this.$isMainPager = z;
        this.$currentBottomTab = str;
        this.$currentTopTab = str2;
        this.this$0 = mPFScrollMonitorComponent;
        this.$uploadMillis = j;
        this.$snapshot = list;
        this.$reason = uploadReason;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MPFScrollMonitorComponent$uploadInternal$1 mPFScrollMonitorComponent$uploadInternal$1 = new MPFScrollMonitorComponent$uploadInternal$1(this.$currentAweme, this.$isMainPager, this.$currentBottomTab, this.$currentTopTab, this.this$0, this.$uploadMillis, this.$snapshot, this.$reason, continuation);
        mPFScrollMonitorComponent$uploadInternal$1.L$0 = obj;
        return mPFScrollMonitorComponent$uploadInternal$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String aid;
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentAweme: ");
            Aweme aweme = this.$currentAweme;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "null";
            }
            sb.append(aid);
            sb.append(" isPhoto: ");
            sb.append(C21629519e6.LJJJJI(this.$currentAweme));
            sb.append("; isInMainPager: ");
            sb.append(this.$isMainPager);
            sb.append("; currentBottomTab: ");
            sb.append(this.$currentBottomTab);
            sb.append("; currentTopTab: ");
            sb.append(this.$currentTopTab);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MPFScrollMonitorComponent[");
            MPFScrollMonitorComponent mPFScrollMonitorComponent = this.this$0;
            long j = this.$uploadMillis;
            mPFScrollMonitorComponent.getClass();
            try {
                objCreateFailure = ((SimpleDateFormat) mPFScrollMonitorComponent.f.getValue()).format(new Date(j));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tet.bas8.mai8.mpf1", "con1mil1tti", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str == null) {
                str = "";
            }
            sb2.append(str);
            sb2.append(']');
            String strRelease2 = StringBuilderCache.release(sb2);
            List<String> list = this.$snapshot;
            if (!(!list.isEmpty())) {
                list = null;
            }
            if (list != null) {
                this.this$0.getClass();
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (int i2 = 28; i2 <= list.size(); i2 += 28) {
                    arrayList.add(CollectionsKt___CollectionsKt.joinToString$default(list.subList(i, i2), "\n", null, null, 0, null, null, 62, null));
                    i = i2;
                }
                if (i < list.size()) {
                    arrayList.add(CollectionsKt___CollectionsKt.joinToString$default(list.subList(i, list.size()), "\n", null, null, 0, null, null, 62, null));
                }
                MPFScrollMonitorComponent mPFScrollMonitorComponent2 = this.this$0;
                UploadReason uploadReason = this.$reason;
                Iterator it = arrayList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str2 = (String) next;
                    if (i3 == 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease2);
                        sb3.append("-0 uploadReason: ");
                        sb3.append(uploadReason.getValue());
                        sb3.append(", extraInfo: ");
                        sb3.append(strRelease);
                        sb3.append('\n');
                        sb3.append(str2);
                        String strRelease3 = StringBuilderCache.release(sb3);
                        mPFScrollMonitorComponent2.getClass();
                        C2208591BPi.LIZIZ.LIZLLL("PageSwitch", strRelease3);
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease2);
                        sb4.append('-');
                        sb4.append(i3);
                        sb4.append(" \n");
                        sb4.append(str2);
                        String strRelease4 = StringBuilderCache.release(sb4);
                        mPFScrollMonitorComponent2.getClass();
                        C2208591BPi.LIZIZ.LIZLLL("PageSwitch", strRelease4);
                    }
                    i3 = i4;
                }
            } else {
                MPFScrollMonitorComponent mPFScrollMonitorComponent3 = this.this$0;
                UploadReason uploadReason2 = this.$reason;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease2);
                sb5.append(" uploadReason: ");
                sb5.append(uploadReason2.getValue());
                sb5.append(", extraInfo: ");
                sb5.append(strRelease);
                String strRelease5 = StringBuilderCache.release(sb5);
                mPFScrollMonitorComponent3.getClass();
                C2208591BPi.LIZIZ.LIZLLL("PageSwitch", strRelease5);
            }
            List<IHomeScrollMonitorHandler> list2 = (List) this.this$0.i.getValue();
            UploadReason uploadReason3 = this.$reason;
            MPFScrollMonitorComponent mPFScrollMonitorComponent4 = this.this$0;
            for (IHomeScrollMonitorHandler iHomeScrollMonitorHandler : list2) {
                String strLIZ = iHomeScrollMonitorHandler.LIZ(uploadReason3, mPFScrollMonitorComponent4.getActivity());
                if (strLIZ != null && strLIZ.length() != 0) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease2);
                    sb6.append('-');
                    sb6.append(iHomeScrollMonitorHandler.getClass().getSimpleName());
                    sb6.append(", ");
                    sb6.append(strLIZ);
                    C2208591BPi.LIZIZ.LIZLLL("PageSwitch", StringBuilderCache.release(sb6));
                }
            }
            MPFScrollMonitorComponent mPFScrollMonitorComponent5 = this.this$0;
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("extra_info", strRelease), TuplesKt.to("upload_reason", this.$reason.getValue()), TuplesKt.to("has_log", Boxing.boxBoolean(!this.$snapshot.isEmpty())));
            mPFScrollMonitorComponent5.getClass();
            try {
                ApmAgent.monitorEvent("home_scroll_monitor", new JSONObject(mapMapOf), null, null);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ho.tet.bas8.mai8.mpf1", "upsla2ioaf1a", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
