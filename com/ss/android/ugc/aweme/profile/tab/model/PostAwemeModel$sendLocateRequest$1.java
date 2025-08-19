package com.ss.android.ugc.aweme.profile.tab.model;

import X.C00E8;
import X.C10K4;
import X.C10RI;
import X.C1233740i6L;
import X.C199822130f;
import X.C19D3;
import X.C2262581DaP;
import X.C2262601DaR;
import X.C815490Vs8;
import X.InterfaceC410620Fwf;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.experiment.PostLocateMagicNumberBiasSetting;
import com.ss.android.ugc.aweme.profile.experiment.PostLocateMagicNumberExp;
import com.ss.android.ugc.aweme.profile.experiment.PreloadPostLocateExp;
import com.ss.android.ugc.aweme.profile.tab.api.PostAwemeRepo;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocatePreLoadKevaUtil;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS11S0400100_48;
import kotlin.jvm.internal.ALambdaS27S0300100_48;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$sendLocateRequest$1", f = "PostAwemeModel.kt", i = {0, 0}, l = {300, 306}, m = "invokeSuspend", n = {"requestParams", "startReqTime"}, s = {"L$0", "J$0"})
/* loaded from: classes44.dex */
public final class PostAwemeModel$sendLocateRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2262581DaP $params;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ PostAwemeModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostAwemeModel$sendLocateRequest$1(PostAwemeModel postAwemeModel, C2262581DaP c2262581DaP, Continuation<? super PostAwemeModel$sendLocateRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = postAwemeModel;
        this.$params = c2262581DaP;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PostAwemeModel$sendLocateRequest$1(this.this$0, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$sendLocateRequest$1$1", f = "PostAwemeModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$sendLocateRequest$1$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super FeedItemList>, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super FeedItemList> flowCollector, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$sendLocateRequest$1$3", f = "PostAwemeModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$sendLocateRequest$1$3, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super FeedItemList>, Throwable, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super FeedItemList> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass3(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$sendLocateRequest$1$2", f = "PostAwemeModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel$sendLocateRequest$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super FeedItemList>, Throwable, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C2262581DaP $params;
        public final /* synthetic */ long $startReqTime;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ PostAwemeModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PostAwemeModel postAwemeModel, long j, C2262581DaP c2262581DaP, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.this$0 = postAwemeModel;
            this.$startReqTime = j;
            this.$params = c2262581DaP;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super FeedItemList> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$startReqTime, this.$params, continuation);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.L$0;
                PostAwemeModel postAwemeModel = this.this$0;
                long j = this.$startReqTime;
                C2262581DaP c2262581DaP = this.$params;
                postAwemeModel.getClass();
                if (c2262581DaP.LJIIIIZZ) {
                    Lazy lazy = PreloadPostLocateExp.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("刚刚看过预加载失败。msg=");
                    sb.append(th.getMessage());
                    PreloadPostLocateExp.LIZIZ(StringBuilderCache.release(sb));
                }
                postAwemeModel.u = false;
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                String str = c2262581DaP.LIZIZ;
                if (str == null) {
                    str = "";
                }
                C199822130f.LIZ(0, jCurrentTimeMillis, -1, str, false);
                C19D3.LIZ(new ALambdaS27S0300100_48(c2262581DaP, postAwemeModel, jCurrentTimeMillis, th, 2));
                if (postAwemeModel.y) {
                    if (th instanceof Exception) {
                        Iterator it = ((ArrayList) postAwemeModel.I).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC410620Fwf) it.next()).onFailed((Exception) th);
                        }
                    }
                } else {
                    Lazy lazy2 = PreloadPostLocateExp.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("预加载失败，errMsg=");
                    sb2.append(th.getMessage());
                    PreloadPostLocateExp.LIZIZ(StringBuilderCache.release(sb2));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C2262601DaR c2262601DaRLJJLI;
        long jCurrentTimeMillis;
        String strRelease;
        String strRelease2;
        int i;
        boolean z;
        Object extData;
        Integer num;
        Object[] objArr;
        Object objLIZIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    ResultKt.throwOnFailure(objLIZIZ);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = this.J$0;
            c2262601DaRLJJLI = (C2262601DaR) this.L$0;
            ResultKt.throwOnFailure(objLIZIZ);
        } else {
            ResultKt.throwOnFailure(objLIZIZ);
            c2262601DaRLJJLI = this.this$0.LJJLI();
            jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = PostLocatePreLoadKevaUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has_post_locate_net_");
            sb.append("0");
            ((Keva) PostLocatePreLoadKevaUtil.LIZ.getValue()).storeBoolean(StringBuilderCache.release(sb), true);
            PostAwemeRepo postAwemeRepo = this.this$0.B;
            HashMap map = new HashMap();
            map.put("time_list_query", "0");
            map.put("publish_video_strategy_type", String.valueOf(C815490Vs8.LIZ()));
            map.put("source", "0");
            int[] iArrLIZ = C10K4.LIZ(101);
            int[] iArrLIZ2 = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
            String str = "";
            int iIntValue = 0;
            if (iArrLIZ == null) {
                strRelease = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iArrLIZ[0]);
                sb2.append('_');
                sb2.append(iArrLIZ[1]);
                strRelease = StringBuilderCache.release(sb2);
            }
            map.put("user_avatar_shrink", strRelease);
            if (iArrLIZ2 == null) {
                strRelease2 = "";
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(iArrLIZ2[0]);
                sb3.append('_');
                sb3.append(iArrLIZ2[1]);
                strRelease2 = StringBuilderCache.release(sb3);
            }
            map.put("video_cover_shrink", strRelease2);
            map.put("max_cursor", String.valueOf(c2262601DaRLJJLI.LIZLLL));
            if (TextUtils.isEmpty(c2262601DaRLJJLI.LIZJ)) {
                map.put("user_id", c2262601DaRLJJLI.LIZIZ);
            } else {
                map.put("sec_user_id", c2262601DaRLJJLI.LIZJ);
            }
            if (PostLocatePreLoadKevaUtil.LIZ() && PreloadPostLocateExp.LIZ()) {
                if (!c2262601DaRLJJLI.LJJIFFI) {
                    objArr = "0";
                } else {
                    objArr = ProfileManager.VERSION;
                }
                map.put("is_preload", objArr);
            }
            map.put("count", String.valueOf(c2262601DaRLJJLI.LJ));
            if (((Boolean) PostLocateMagicNumberExp.LIZ.getValue()).booleanValue()) {
                String str2 = c2262601DaRLJJLI.LJI;
                if (str2 != null) {
                    str = str2;
                }
                int iIntValue2 = C00E8.LIZ;
                if (iIntValue2 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("是测试版本，直接返回测试数字: ");
                    sb4.append(iIntValue2);
                    PostLocateMagicNumberExp.LIZ(StringBuilderCache.release(sb4));
                } else {
                    try {
                        SmartService service = SmartServiceManager.Companion.instance().getService("smart_post_locate_magic_number_predict");
                        if (service != null && service.enable()) {
                            SmartInputData smartInputData = new SmartInputData(0, 1, null);
                            smartInputData.importantMap().putAll(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("aid", str)));
                            SmartOutputData smartOutputDataRunSync = service.runSync(smartInputData);
                            if (smartOutputDataRunSync != null) {
                                extData = smartOutputDataRunSync.getExtData("magic_number");
                            } else {
                                extData = null;
                            }
                            if (extData instanceof Integer) {
                                num = (Integer) extData;
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                PostLocateMagicNumberExp.LIZ("刚刚看过魔数预测失败。走默认值0");
                            }
                        } else {
                            PostLocateMagicNumberExp.LIZ("刚刚看过魔数，预测服务失败！");
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.sma.pos18", "gmagnum1", "java/lang/Throwable", ProfileManager.VERSION);
                        PostLocateMagicNumberExp.LIZ("预测异常了");
                        C10RI.LIZIZ(th);
                    }
                    if (iIntValue <= 0) {
                        iIntValue = CameraPositionSearchWaitTime.DEFAULT;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("最终返回的结果。magicNum=");
                    sb5.append(iIntValue);
                    PostLocateMagicNumberExp.LIZ(StringBuilderCache.release(sb5));
                    iIntValue2 = iIntValue;
                }
                if (c2262601DaRLJJLI.LJJIFFI) {
                    iIntValue2 += ((Number) PostLocateMagicNumberBiasSetting.LIZ.getValue()).intValue();
                }
                map.put("locate_query_dynamic_threshold", String.valueOf(iIntValue2));
            }
            map.put("show_live_replay_strategy", String.valueOf(C1233740i6L.LIZ()));
            map.put("is_order_flow", String.valueOf(FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL()));
            String str3 = c2262601DaRLJJLI.LJIIIZ;
            if (Intrinsics.areEqual(str3, "general_search")) {
                i = 3;
            } else if (Intrinsics.areEqual(str3, "following")) {
                i = 6;
            } else {
                i = 2;
            }
            map.put("page_from", String.valueOf(i));
            map.put("location_permission", String.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
            if (!TextUtils.isEmpty(c2262601DaRLJJLI.LJI)) {
                map.put("locate_item_id", c2262601DaRLJJLI.LJI);
                if (c2262601DaRLJJLI.LJIIIIZZ) {
                    map.put("locate_query", "true");
                }
            }
            long j = c2262601DaRLJJLI.LJII;
            if (j >= 0) {
                map.put("locate_item_cursor", String.valueOf(j));
            }
            map.put("post_serial_strategy", "0");
            this.L$0 = c2262601DaRLJJLI;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            objLIZIZ = postAwemeRepo.LIZIZ(map);
            if (objLIZIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Flow flowOnCompletion = FlowKt.onCompletion(FlowKt.m3542catch(FlowKt.onStart((Flow) objLIZIZ, new AnonymousClass1(null)), new AnonymousClass2(this.this$0, jCurrentTimeMillis, this.$params, null)), new AnonymousClass3(null));
        final PostAwemeModel postAwemeModel = this.this$0;
        final C2262581DaP c2262581DaP = this.$params;
        final long j2 = jCurrentTimeMillis;
        final C2262601DaR c2262601DaR = c2262601DaRLJJLI;
        FlowCollector flowCollector = new FlowCollector() { // from class: X.1DaO
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                int locateFrom;
                FeedItemList feedItemList = (FeedItemList) obj2;
                PostAwemeModel postAwemeModel2 = postAwemeModel;
                C2262581DaP c2262581DaP2 = c2262581DaP;
                long j3 = j2;
                C2262601DaR c2262601DaR2 = c2262601DaR;
                int size = 0;
                postAwemeModel2.u = false;
                List<Aweme> items = postAwemeModel2.getItems();
                if (items != null) {
                    size = items.size();
                }
                String str4 = "";
                if (postAwemeModel2.y) {
                    if (feedItemList != null) {
                        postAwemeModel2.LJJJJZI(feedItemList);
                    }
                } else {
                    PreloadPostLocateExp.LIZIZ("预加载成功，数据缓存成功");
                    String str5 = c2262581DaP2.LIZIZ;
                    if (str5 == null) {
                        str5 = "";
                    }
                    postAwemeModel2.x = new Pair<>(str5, feedItemList);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - j3;
                String str6 = c2262581DaP2.LIZIZ;
                if (str6 != null) {
                    str4 = str6;
                }
                if (feedItemList != null) {
                    locateFrom = feedItemList.getLocateFrom();
                } else {
                    locateFrom = -1;
                }
                C199822130f.LIZ(size, jCurrentTimeMillis2, locateFrom, str4, true);
                C19D3.LIZ(new ALambdaS11S0400100_48(postAwemeModel2, c2262581DaP2, jCurrentTimeMillis2, feedItemList, c2262601DaR2, 1));
                if (postAwemeModel2.y) {
                    Iterator it = ((ArrayList) postAwemeModel2.I).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC410620Fwf) it.next()).onSuccess();
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.L$0 = null;
        this.label = 2;
        if (flowOnCompletion.collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
