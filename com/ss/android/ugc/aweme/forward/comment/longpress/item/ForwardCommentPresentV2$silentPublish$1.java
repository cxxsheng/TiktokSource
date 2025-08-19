package com.ss.android.ugc.aweme.forward.comment.longpress.item;

import X.C0LAK;
import X.C0LAL;
import android.content.Context;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.forward.exp.CommentShareTemplateLayout;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageViewExtraExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.Style;
import com.ss.android.ugc.aweme.services.share_story.layout.TextView;
import com.ss.android.ugc.aweme.services.share_story.layout.View;
import com.ss.android.ugc.aweme.services.share_story.tasks.ImageInfo;
import com.ss.android.ugc.aweme.services.share_story.tasks.ShareStoryFlowsKt;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.CombineKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentPresentV2$silentPublish$1", f = "ForwardCommentPresentV2.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ForwardCommentPresentV2$silentPublish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ Comment $comment;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C0LAK $listener;
    public final /* synthetic */ Map<String, String> $passMobs;
    public final /* synthetic */ String $postscript;
    public int label;
    public final /* synthetic */ C0LAL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForwardCommentPresentV2$silentPublish$1(C0LAL c0lal, Context context, Aweme aweme, Comment comment, String str, Map<String, String> map, C0LAK c0lak, Continuation<? super ForwardCommentPresentV2$silentPublish$1> continuation) {
        super(2, continuation);
        this.this$0 = c0lal;
        this.$context = context;
        this.$aweme = aweme;
        this.$comment = comment;
        this.$postscript = str;
        this.$passMobs = map;
        this.$listener = c0lak;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForwardCommentPresentV2$silentPublish$1(this.this$0, this.$context, this.$aweme, this.$comment, this.$postscript, this.$passMobs, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentPresentV2$startPreWorkflow$$inlined$combine$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UrlModel avatarThumb;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C0LAL c0lal = this.this$0;
            final Context context = this.$context;
            final Aweme aweme = this.$aweme;
            final Comment comment = this.$comment;
            final String str = this.$postscript;
            final Map<String, String> map = this.$passMobs;
            final String str2 = null;
            c0lal.getClass();
            final Flow[] flowArr = new Flow[4];
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(comment, "comment");
            List<String> urlList = null;
            flowArr[0] = FlowKt.flow(new CommentShareFlowsKt$composeCommentContentPng$1(comment, context, null));
            User author = aweme.getAuthor();
            if (author != null && (avatarThumb = author.getAvatarThumb()) != null) {
                urlList = avatarThumb.getUrlList();
            }
            flowArr[1] = ShareStoryFlowsKt.downloadImageFlow(context, urlList);
            flowArr[2] = ShareStoryFlowsKt.saveDrawableFlow(context, R.drawable.__res_0x7f0808b5);
            flowArr[3] = ShareStoryFlowsKt.saveDrawableFlow(context, R.drawable.__res_0x7f0808b4);
            final ?? r12 = new Flow<DynamicLayout>() { // from class: com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentPresentV2$startPreWorkflow$$inlined$combine$1

                @DebugMetadata(c = "com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentPresentV2$startPreWorkflow$$inlined$combine$1$3", f = "ForwardCommentPresentV2.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentPresentV2$startPreWorkflow$$inlined$combine$1$3, reason: invalid class name */
                public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super DynamicLayout>, Object[], Continuation<? super Unit>, Object> {
                    public final /* synthetic */ Aweme $aweme$inlined;
                    public final /* synthetic */ String $postscript$inlined;
                    public /* synthetic */ Object L$0;
                    public /* synthetic */ Object L$1;
                    public int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(Continuation continuation, Aweme aweme, String str) {
                        super(3, continuation);
                        this.$aweme$inlined = aweme;
                        this.$postscript$inlined = str;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(FlowCollector<? super DynamicLayout> flowCollector, Object[] objArr, Continuation<? super Unit> continuation) {
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.$aweme$inlined, this.$postscript$inlined);
                        anonymousClass3.L$0 = flowCollector;
                        anonymousClass3.L$1 = objArr;
                        return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        DynamicLayout dynamicLayout;
                        float width;
                        float height;
                        Constraints constraints;
                        ImageUrlStruct imageUrlStruct;
                        float fFloatValue;
                        Float width2;
                        String nickname;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            FlowCollector flowCollector = (FlowCollector) this.L$0;
                            Object[] objArr = (Object[]) this.L$1;
                            Object obj2 = objArr[0];
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj2;
                            Object obj3 = objArr[1];
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.share_story.tasks.ImageInfo");
                            String path = ((ImageInfo) obj3).getPath();
                            Object obj4 = objArr[2];
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj4;
                            Object obj5 = objArr[3];
                            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj5;
                            String str4 = (String) CommentShareTemplateLayout.LIZ.getValue();
                            Float height2 = null;
                            if (str4 != null) {
                                dynamicLayout = SerializerUtilKt.toDynamicLayout(str4);
                                if (dynamicLayout != null) {
                                    ImageView imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "originalUserPortrait");
                                    if (imageView != null) {
                                        imageView.setUrl(path);
                                    }
                                    ImageView imageView2 = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "shareIcon");
                                    if (imageView2 != null) {
                                        imageView2.setUrl(str2);
                                    }
                                    ImageView imageView3 = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "commentContentArrow");
                                    if (imageView3 != null) {
                                        imageView3.setUrl(str3);
                                    }
                                    TextView textView = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout, "originalUserName");
                                    if (textView != null) {
                                        User author = this.$aweme$inlined.getAuthor();
                                        if (author == null || (nickname = author.getNickname()) == null) {
                                            nickname = "";
                                        }
                                        textView.setContent(nickname);
                                    }
                                    ImageView imageView4 = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "commentContentText");
                                    float fFloatValue2 = 0.0f;
                                    if (imageView4 != null) {
                                        imageView4.setUrl(str);
                                        ImageViewExtraExtKt.setPostscript(imageView4, this.$postscript$inlined);
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inJustDecodeBounds = true;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
                                        Constraints constraints2 = imageView4.getConstraints();
                                        if (constraints2 != null && (width2 = constraints2.getWidth()) != null) {
                                            fFloatValue = width2.floatValue();
                                        } else {
                                            fFloatValue = 0.0f;
                                        }
                                        float f = fFloatValue * (options.outHeight / options.outWidth) * 0.5625f;
                                        Constraints constraints3 = imageView4.getConstraints();
                                        if (constraints3 != null) {
                                            constraints3.setHeight(Boxing.boxFloat(f));
                                        }
                                    }
                                    View viewFindViewById = DynamicLayoutExtKt.findViewById(dynamicLayout, "mainShareContent");
                                    if (viewFindViewById != null) {
                                        Video video = this.$aweme$inlined.getVideo();
                                        if (video != null) {
                                            width = video.getWidth();
                                        } else {
                                            width = 1.0f;
                                        }
                                        Video video2 = this.$aweme$inlined.getVideo();
                                        if (video2 != null) {
                                            height = video2.getHeight();
                                        } else {
                                            height = 1.0f;
                                        }
                                        List<ImageUrlStruct> list = this.$aweme$inlined.images;
                                        if (list != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                                            width = imageUrlStruct.width;
                                            height = imageUrlStruct.height;
                                        }
                                        Style style = viewFindViewById.getStyle();
                                        if (style != null) {
                                            style.setOriginalWidth(Boxing.boxFloat(1.0f));
                                            style.setOriginalHeight(Boxing.boxFloat((height * 0.5625f) / width));
                                        }
                                        Constraints constraints4 = viewFindViewById.getConstraints();
                                        if (constraints4 != null) {
                                            float fCoerceAtMost = (RangesKt___RangesKt.coerceAtMost(height, width / 0.75f) * 0.5625f) / width;
                                            Float width3 = constraints4.getWidth();
                                            if (width3 != null) {
                                                fFloatValue2 = width3.floatValue();
                                            }
                                            constraints4.setHeight(Boxing.boxFloat(fFloatValue2 * fCoerceAtMost));
                                        }
                                        View viewFindViewById2 = DynamicLayoutExtKt.findViewById(dynamicLayout, "shareContentContainer");
                                        if (viewFindViewById2 != null && (constraints = viewFindViewById2.getConstraints()) != null) {
                                            Constraints constraints5 = viewFindViewById.getConstraints();
                                            if (constraints5 != null) {
                                                height2 = constraints5.getHeight();
                                            }
                                            constraints.setHeight(height2);
                                        }
                                    }
                                }
                            } else {
                                dynamicLayout = null;
                            }
                            this.label = 1;
                            if (flowCollector.emit(dynamicLayout, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.Flow
                public final Object collect(FlowCollector<? super DynamicLayout> flowCollector, Continuation continuation) {
                    Flow[] flowArr2 = flowArr;
                    Object objCombineInternal = CombineKt.combineInternal(flowCollector, flowArr2, new ALambdaS849S0100000_18(flowArr2, 15), new AnonymousClass3(null, aweme, str), continuation);
                    if (objCombineInternal == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objCombineInternal;
                    }
                    return Unit.INSTANCE;
                }
            };
            Flow<Object> flow = new Flow<Object>() { // from class: com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentPresentV2$flowDynamicLayout$$inlined$map$1
                @Override // kotlinx.coroutines.flow.Flow
                public final Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
                    Object objCollect = r12.collect(new AnonymousClass2(flowCollector, aweme, map, comment, context, str2), continuation);
                    if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objCollect;
                    }
                    return Unit.INSTANCE;
                }

                /* renamed from: com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentPresentV2$flowDynamicLayout$$inlined$map$1$2, reason: invalid class name */
                /* loaded from: classes5.dex */
                public static final class AnonymousClass2<T> implements FlowCollector {
                    public final /* synthetic */ FlowCollector a;
                    public final /* synthetic */ Aweme b;
                    public final /* synthetic */ Map c;
                    public final /* synthetic */ Comment d;
                    public final /* synthetic */ Context e;
                    public final /* synthetic */ String f;

                    @DebugMetadata(c = "com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentPresentV2$flowDynamicLayout$$inlined$map$1$2", f = "ForwardCommentPresentV2.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                    /* renamed from: com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentPresentV2$flowDynamicLayout$$inlined$map$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        public Object L$0;
                        public int label;
                        public /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector, Aweme aweme, Map map, Comment comment, Context context, String str) {
                        this.a = flowCollector;
                        this.b = aweme;
                        this.c = map;
                        this.d = comment;
                        this.e = context;
                        this.f = str;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:53:0x0201  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r50, kotlin.coroutines.Continuation r51) {
                        /*
                            Method dump skipped, instructions count: 528
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentPresentV2$flowDynamicLayout$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }
            };
            final Context context2 = this.$context;
            final C0LAK c0lak = this.$listener;
            final Aweme aweme2 = this.$aweme;
            FlowCollector<? super Object> flowCollector = new FlowCollector() { // from class: X.0LAJ
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                    if (obj2 instanceof ShareImageToStoryModel) {
                        ToolsExternalBusinessServiceImpl.LJJJJZI().LJJIJLIJ(context2, (ShareImageToStoryModel) obj2, c0lak);
                    } else if (obj2 instanceof ShareVideoToStoryModel) {
                        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
                        Context context3 = context2;
                        Aweme aweme3 = aweme2;
                        ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) obj2;
                        C0LAK c0lak2 = c0lak;
                        String enterFrom = shareVideoToStoryModel.getEnterFrom();
                        if (enterFrom == null) {
                            enterFrom = "";
                        }
                        iToolsExternalBusinessServiceLJJJJZI.LJIIZILJ(context3, aweme3, c0lak2, shareVideoToStoryModel, enterFrom);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
