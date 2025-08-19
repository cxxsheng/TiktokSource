package com.ixigua.create.publish.video.coverpick.other;

import X.C0LW6;
import X.C0LX0;
import X.C0LX3;
import X.C0MIA;
import X.C1770200w3b;
import X.C2317371Fga;
import X.C548330LVs;
import X.C548570LWq;
import X.C548600LWt;
import X.C548610LWu;
import X.C548650LWy;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ixigua.create.publish.video.coverpick.other.entity.VideoAttachment;
import com.ixigua.create.publish.video.coverpick.view.CoverFrameScroller;
import com.ixigua.create.publish.video.coverpick.view.CoverFrameTrackLayout;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes6.dex */
public final class PickFrameHolder implements CoroutineScope {
    public static final int l;
    public final HorizontalScrollContainer a;
    public final CoverFrameScroller b;
    public final CoverFrameTrackLayout c;
    public final VideoAttachment d;
    public final Function1<Long, Unit> e;
    public final CoroutineContext f;
    public final C548570LWq g;
    public final VideoFrameCache h;
    public int i;
    public final ImageView j;
    public final Function2<Integer, Integer, Unit> k;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f;
    }

    static {
        int i = C548610LWu.LIZ;
        l = C548610LWu.LIZ / 2;
    }

    public final void LIZ() {
        VideoFrameCache videoFrameCache = this.h;
        C548570LWq request = this.g;
        videoFrameCache.getClass();
        Intrinsics.checkNotNullParameter(request, "request");
        BuildersKt__Builders_commonKt.launch$default(videoFrameCache, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new VideoFrameCache$removeRequest$1(videoFrameCache, request, null), 2, null);
        this.h.i = true;
    }

    @DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.other.PickFrameHolder$3", f = "PickFrameHolder.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ixigua.create.publish.video.coverpick.other.PickFrameHolder$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PickFrameHolder.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Long lBoxLong;
            String string;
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
                ArrayList arrayList = new ArrayList();
                if (TextUtils.isEmpty(PickFrameHolder.this.d.e)) {
                    PickFrameHolder pickFrameHolder = PickFrameHolder.this;
                    pickFrameHolder.getClass();
                    C1770200w3b c1770200w3b = new C1770200w3b(0);
                    VideoAttachment videoAttachment = pickFrameHolder.d;
                    long j = videoAttachment.k;
                    c1770200w3b.LIZLLL = j;
                    c1770200w3b.LJIILIIL = videoAttachment.f8207m;
                    c1770200w3b.LJIIL = videoAttachment.l;
                    c1770200w3b.LJIILL = 1.0f;
                    c1770200w3b.LJ = j;
                    Uri uri = videoAttachment.h;
                    if (uri == null || (string = uri.toString()) == null) {
                        string = "";
                    }
                    c1770200w3b.LJIIJJI = string;
                    arrayList.add(c1770200w3b);
                    lBoxLong = Boxing.boxLong(((C1770200w3b) arrayList.get(0)).LIZLLL);
                } else {
                    C0MIA c0miaLIZ = C0LX3.LIZ(PickFrameHolder.this.d);
                    List<C1770200w3b> list = c0miaLIZ.LJIIJ;
                    if (list != null) {
                        Boxing.boxBoolean(arrayList.addAll(list));
                    }
                    lBoxLong = Boxing.boxLong(c0miaLIZ.LIZLLL);
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(PickFrameHolder.this, arrayList, lBoxLong, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.other.PickFrameHolder$3$2", f = "PickFrameHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ixigua.create.publish.video.coverpick.other.PickFrameHolder$3$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Long $duration;
            public final /* synthetic */ List<C1770200w3b> $list;
            public int label;
            public final /* synthetic */ PickFrameHolder this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(PickFrameHolder pickFrameHolder, List<C1770200w3b> list, Long l, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = pickFrameHolder;
                this.$list = list;
                this.$duration = l;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$list, this.$duration, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                long jLongValue;
                EditScroller editScroller;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    PickFrameHolder pickFrameHolder = this.this$0;
                    CoverFrameTrackLayout coverFrameTrackLayout = pickFrameHolder.c;
                    List<C1770200w3b> segmentList = this.$list;
                    int scrollX = pickFrameHolder.b.getScrollX();
                    coverFrameTrackLayout.getClass();
                    Intrinsics.checkNotNullParameter(segmentList, "segmentList");
                    if (!coverFrameTrackLayout.d) {
                        coverFrameTrackLayout.addView(coverFrameTrackLayout.b, new RelativeLayout.LayoutParams(-2, -2));
                        coverFrameTrackLayout.setClipChildren(false);
                        coverFrameTrackLayout.d = true;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(coverFrameTrackLayout.b);
                    ((ArrayList) coverFrameTrackLayout.a).clear();
                    ((ArrayList) coverFrameTrackLayout.c).clear();
                    ((ArrayList) coverFrameTrackLayout.c).addAll(segmentList);
                    Iterator it = ((ArrayList) coverFrameTrackLayout.c).iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C548650LWy c548650LWy = new C548650LWy(coverFrameTrackLayout.getContext());
                        c548650LWy.setScrollHandler(coverFrameTrackLayout.j);
                        c548650LWy.setIndex(i);
                        c548650LWy.setCache(coverFrameTrackLayout.i);
                        ((ArrayList) coverFrameTrackLayout.a).add(c548650LWy);
                        int i3 = coverFrameTrackLayout.g + 1;
                        coverFrameTrackLayout.g = i3;
                        c548650LWy.setId(i3);
                        SceneContextHookUtil.setViewInvokePoint(c548650LWy, "com.ixigua.create.publish.video.coverpick.view.CoverFrameTrackLayout.reload()");
                        c548650LWy.LIZ((C1770200w3b) next, scrollX);
                        i = i2;
                    }
                    Iterator it2 = ((ArrayList) coverFrameTrackLayout.a).iterator();
                    int i4 = 0;
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        View view = (View) next2;
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                        if (i4 != 0) {
                            layoutParams.addRule(1, ((View) ((ArrayList) coverFrameTrackLayout.a).get(i4 - 1)).getId());
                        }
                        coverFrameTrackLayout.b.addView(view, layoutParams);
                        i4 = i5;
                    }
                    int size = ((ArrayList) coverFrameTrackLayout.c).size();
                    int i6 = coverFrameTrackLayout.e;
                    if (i6 >= 0 && i6 < size) {
                        ((View) ((ArrayList) coverFrameTrackLayout.a).get(i6)).bringToFront();
                    }
                    View view2 = new View(coverFrameTrackLayout.getContext());
                    view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C2317371Fga.LIZ.getResources(), R.color.__res_0x7f06250a));
                    coverFrameTrackLayout.b.addView(view2, new RelativeLayout.LayoutParams(-1, C548610LWu.LIZ));
                    C548570LWq c548570LWq = this.this$0.g;
                    List<C1770200w3b> list = this.$list;
                    c548570LWq.getClass();
                    Intrinsics.checkNotNullParameter(list, "<set-?>");
                    c548570LWq.LIZLLL = list;
                    VideoFrameCache videoFrameCache = this.this$0.h;
                    if (videoFrameCache.c.compareAndSet(false, true)) {
                        BuildersKt__Builders_commonKt.launch$default(videoFrameCache, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new VideoFrameCache$refresh$1(videoFrameCache, null), 2, null);
                    }
                    HorizontalScrollContainer horizontalScrollContainer = this.this$0.a;
                    Long l = this.$duration;
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    int childCount = horizontalScrollContainer.getChildCount();
                    for (int i7 = 0; i7 < childCount; i7++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(horizontalScrollContainer, i7);
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof EditScroller) && (editScroller = (EditScroller) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                            editScroller.e = jLongValue;
                            editScroller.f = (int) (jLongValue * editScroller.g);
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PickFrameHolder(HorizontalScrollContainer scrollContainer, CoverFrameScroller videoScroller, CoverFrameTrackLayout videoTrackLayout, VideoAttachment videoAttachment, CoroutineContext context, RatioRelativeLayout ratioRelativeLayout, Function1<? super Long, Unit> seekToMethod) {
        Intrinsics.checkNotNullParameter(scrollContainer, "scrollContainer");
        Intrinsics.checkNotNullParameter(videoScroller, "videoScroller");
        Intrinsics.checkNotNullParameter(videoTrackLayout, "videoTrackLayout");
        Intrinsics.checkNotNullParameter(videoAttachment, "videoAttachment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ratioRelativeLayout, "ratioRelativeLayout");
        Intrinsics.checkNotNullParameter(seekToMethod, "seekToMethod");
        this.a = scrollContainer;
        this.b = videoScroller;
        this.c = videoTrackLayout;
        this.d = videoAttachment;
        this.e = seekToMethod;
        this.f = context;
        C548570LWq c548570LWq = new C548570LWq(videoTrackLayout, C548610LWu.LIZ);
        this.g = c548570LWq;
        VideoFrameCache videoFrameCache = new VideoFrameCache(context);
        this.h = videoFrameCache;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 11);
        this.k = aLambdaS950S0100000_13;
        ratioRelativeLayout.setBackgroundResource(R.drawable.__res_0x7f0874d3);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ratioRelativeLayout, R.id.xop);
        C548330LVs c548330LVsLIZ = C0LW6.LIZ();
        if (c548330LVsLIZ != null) {
            int i = C548600LWt.LIZ;
            int i2 = C548600LWt.LIZIZ;
            c548330LVsLIZ.LIZ = i;
            c548330LVsLIZ.LIZIZ = i2;
        }
        BuildersKt__Builders_commonKt.launch$default(videoFrameCache, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new VideoFrameCache$addRequest$1(videoFrameCache, c548570LWq, null), 2, null);
        videoScroller.setMustUpdateScrollXListener(new ALambdaS897S0100000_13(this, 59));
        videoScroller.setScrollChangeListener(aLambdaS950S0100000_13);
        videoTrackLayout.setCache(videoFrameCache);
        videoTrackLayout.setVideoTrackListener(new C0LX0() { // from class: X.0LWv
            @Override // X.C0LX0
            public final void LJJJ(int i3, int i4, boolean z, boolean z2, boolean z3) {
                this.a.a.LJJJ(i3, i4, z, z2, z3);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass3(null), 2, null);
    }
}
