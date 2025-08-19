package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish;

import X.C1070480dr1;
import X.C1207810hQW;
import X.C1211450hWO;
import X.C1219660hjd;
import X.C1219670hje;
import X.C1219690hjg;
import X.C1219720hjj;
import X.InterfaceC1210720hVD;
import X.InterfaceC1210740hVF;
import X.InterfaceC1210770hVI;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish$Companion$shareVideo$6", f = "SearchAiVideoPublish.kt", i = {0}, l = {234}, m = "invokeSuspend", n = {"startGetShareInfoTimeMills"}, s = {"J$0"})
/* loaded from: classes20.dex */
public final class SearchAiVideoPublish$Companion$shareVideo$6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ ProgressBar $circularProgress;
    public final /* synthetic */ C1207810hQW $context;
    public final /* synthetic */ InterfaceC1210740hVF $debugBoard;
    public final /* synthetic */ boolean $disableNLE;
    public final /* synthetic */ String $effectId;
    public final /* synthetic */ Ref.ObjectRef<Map<String, String>> $extraParams;
    public final /* synthetic */ Ref.BooleanRef $isRenderingVideo;
    public final /* synthetic */ boolean $needCustomCover;
    public final /* synthetic */ Function1<String, Unit> $onError;
    public final /* synthetic */ PopupWindow $popupWindow;
    public final /* synthetic */ Ref.ObjectRef<Job> $progressJob;
    public final /* synthetic */ TextView $progressText;
    public final /* synthetic */ String $query;
    public final /* synthetic */ FrameLayout $root;
    public final /* synthetic */ Ref.ObjectRef<InterfaceC1210720hVD> $screenShotModel;
    public final /* synthetic */ String $searchId;
    public final /* synthetic */ long $startTime;
    public long J$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchAiVideoPublish$Companion$shareVideo$6(InterfaceC1210740hVF interfaceC1210740hVF, String str, String str2, long j, C1207810hQW c1207810hQW, FragmentActivity fragmentActivity, Ref.BooleanRef booleanRef, Function1<? super String, Unit> function1, Ref.ObjectRef<InterfaceC1210720hVD> objectRef, FrameLayout frameLayout, String str3, boolean z, Ref.ObjectRef<Map<String, String>> objectRef2, boolean z2, ProgressBar progressBar, TextView textView, Ref.ObjectRef<Job> objectRef3, PopupWindow popupWindow, Continuation<? super SearchAiVideoPublish$Companion$shareVideo$6> continuation) {
        super(2, continuation);
        this.$debugBoard = interfaceC1210740hVF;
        this.$searchId = str;
        this.$query = str2;
        this.$startTime = j;
        this.$context = c1207810hQW;
        this.$activity = fragmentActivity;
        this.$isRenderingVideo = booleanRef;
        this.$onError = function1;
        this.$screenShotModel = objectRef;
        this.$root = frameLayout;
        this.$effectId = str3;
        this.$needCustomCover = z;
        this.$extraParams = objectRef2;
        this.$disableNLE = z2;
        this.$circularProgress = progressBar;
        this.$progressText = textView;
        this.$progressJob = objectRef3;
        this.$popupWindow = popupWindow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAiVideoPublish$Companion$shareVideo$6(this.$debugBoard, this.$searchId, this.$query, this.$startTime, this.$context, this.$activity, this.$isRenderingVideo, this.$onError, this.$screenShotModel, this.$root, this.$effectId, this.$needCustomCover, this.$extraParams, this.$disableNLE, this.$circularProgress, this.$progressText, this.$progressJob, this.$popupWindow, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, X.0hjj] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        long jCurrentTimeMillis;
        final String strLIZLLL;
        InterfaceC1210770hVI interfaceC1210770hVILLILLJJLI;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC1210740hVF interfaceC1210740hVF = this.$debugBoard;
            if (interfaceC1210740hVF != null) {
                interfaceC1210740hVF.LIZ("请求ShareInfo");
            }
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            SearchAiVideoPublish$Companion$shareVideo$6$shareInfo$1 searchAiVideoPublish$Companion$shareVideo$6$shareInfo$1 = new SearchAiVideoPublish$Companion$shareVideo$6$shareInfo$1(this.$searchId, this.$needCustomCover, this.$extraParams, null);
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, searchAiVideoPublish$Companion$shareVideo$6$shareInfo$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final C1211450hWO c1211450hWO = (C1211450hWO) objWithContext;
        if (c1211450hWO != null) {
            strLIZLLL = c1211450hWO.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        InterfaceC1210740hVF interfaceC1210740hVF2 = this.$debugBoard;
        if (interfaceC1210740hVF2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("请求ShareInfo时延：");
            sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            interfaceC1210740hVF2.LIZ(StringBuilderCache.release(sb));
        }
        if (c1211450hWO != null && c1211450hWO.LJ() != null) {
            final long jCurrentTimeMillis3 = System.currentTimeMillis();
            InterfaceC1210740hVF interfaceC1210740hVF3 = this.$debugBoard;
            if (interfaceC1210740hVF3 != null) {
                interfaceC1210740hVF3.LIZ("开始生成长图");
            }
            this.$screenShotModel.element = new C1219720hjj();
            InterfaceC1210720hVD interfaceC1210720hVD = this.$screenShotModel.element;
            if (interfaceC1210720hVD != null) {
                C1219660hjd c1219660hjd = new C1219660hjd();
                c1219660hjd.LIZ = c1211450hWO.LJ();
                FrameLayout frameLayout = this.$root;
                final String str = this.$searchId;
                final String str2 = this.$query;
                final long j = this.$startTime;
                final C1207810hQW c1207810hQW = this.$context;
                final FragmentActivity fragmentActivity = this.$activity;
                final Ref.BooleanRef booleanRef = this.$isRenderingVideo;
                final Function1<String, Unit> function1 = this.$onError;
                final InterfaceC1210740hVF interfaceC1210740hVF4 = this.$debugBoard;
                final String str3 = this.$effectId;
                final boolean z = this.$disableNLE;
                final ProgressBar progressBar = this.$circularProgress;
                final TextView textView = this.$progressText;
                final Ref.ObjectRef<InterfaceC1210720hVD> objectRef = this.$screenShotModel;
                final Ref.ObjectRef<Job> objectRef2 = this.$progressJob;
                final PopupWindow popupWindow = this.$popupWindow;
                final boolean z2 = this.$needCustomCover;
                Function2<Bitmap, C1219690hjg, Unit> function2 = new Function2<Bitmap, C1219690hjg, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish$Companion$shareVideo$6.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x00db  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x01ae  */
                    /* JADX WARN: Type inference failed for: r20v0, types: [X.0hV4] */
                    @Override // kotlin.jvm.functions.Function2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.graphics.Bitmap r53, X.C1219690hjg r54) throws org.json.JSONException, java.io.FileNotFoundException {
                        /*
                            Method dump skipped, instructions count: 816
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish$Companion$shareVideo$6.AnonymousClass2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                };
                final Function1<String, Unit> function12 = this.$onError;
                final String str4 = this.$searchId;
                final String str5 = this.$query;
                final long j2 = this.$startTime;
                final C1207810hQW c1207810hQW2 = this.$context;
                final FragmentActivity fragmentActivity2 = this.$activity;
                final Ref.BooleanRef booleanRef2 = this.$isRenderingVideo;
                interfaceC1210720hVD.LIZ(frameLayout, c1219660hjd, new C1219670hje(true, null, null, 25), function2, new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.publish.SearchAiVideoPublish$Companion$shareVideo$6.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str6) throws JSONException {
                        int iIntValue = num.intValue();
                        Function1<String, Unit> function13 = function12;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("produce picture error: ");
                        sb2.append(C1070480dr1.LIZ(iIntValue));
                        function13.invoke(StringBuilderCache.release(sb2));
                        if (iIntValue != 6) {
                            SearchAiVideoPublish.Companion.LIZIZ(str4, str5, 0, System.currentTimeMillis() - j2, null, C1070480dr1.LIZ(iIntValue), c1207810hQW2, fragmentActivity2, booleanRef2.element);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            ISearchService.LIZ.getClass();
            ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
            if (iSearchServiceLIZIZ != null && (interfaceC1210770hVILLILLJJLI = iSearchServiceLIZIZ.LLILLJJLI()) != null) {
                interfaceC1210770hVILLILLJJLI.LIZIZ(this.$activity, this.$effectId);
            }
            return Unit.INSTANCE;
        }
        SearchAiVideoPublish.Companion.LIZIZ(this.$searchId, this.$query, 0, System.currentTimeMillis() - this.$startTime, null, "postLink == null, check network", this.$context, this.$activity, this.$isRenderingVideo.element);
        SearchTool.LIZIZ("postLink == null, check network");
        this.$onError.invoke("postLink == null, check network");
        return Unit.INSTANCE;
    }
}
