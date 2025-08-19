package com.ss.android.ugc.aweme.im.feedguide.friendinteraction.ui;

import X.C0XNL;
import X.C1079630e5m;
import X.C1079660e5p;
import X.C10881047g;
import X.C1733080v5j;
import Y.AConsumerS111S0100000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.IMFastChatEmoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.abtest.IMFastChatKeepShowExp;
import com.ss.android.ugc.aweme.im.abtest.IMFeedGuideBigFontV2Exp;
import com.ss.android.ugc.aweme.im.abtest.ImFriendFeedEmojiBarSetting;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.IMFastChatFragmentVM;
import com.ss.android.ugc.aweme.im.sdk.abtest.FriendFeedInteractionEmojiBarSetting;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.ugc.aweme.ItemSmartEmojiStruct;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FriendFeedEmojiBar extends FrameLayout {
    public final int a;
    public final Context b;
    public final View c;
    public final RecyclerView d;
    public Function3<? super View, ? super IMFastChatEmoji, ? super Integer, Unit> e;
    public final Lazy f;
    public final Context g;
    public final List<String> h;

    private final C1079630e5m getMAdapter() {
        return (C1079630e5m) this.f.getValue();
    }

    public final void LIZ() {
        setData(LJ(0, new LinkedHashSet()));
    }

    public final void LJI() {
        ((LinkedHashMap) getMAdapter().c).clear();
    }

    public final void LJIIIIZZ() {
        getMAdapter().setData(new ArrayList());
    }

    public final void LIZIZ() {
        List<C1079660e5p> list;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        Object[] objArr = (Object[]) FriendFeedInteractionEmojiBarSetting.LIZIZ.getValue();
        ArrayList arrayList2 = new ArrayList();
        if (objArr != null && (list = ArraysKt___ArraysKt.toList(objArr)) != null) {
            for (C1079660e5p c1079660e5p : list) {
                Drawable realDrawable = EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(this.b, c1079660e5p.LIZIZ());
                if (realDrawable != null) {
                    IMFastChatEmoji iMFastChatEmoji = new IMFastChatEmoji("familiar_favorite_reply");
                    iMFastChatEmoji.LJFF(c1079660e5p.LIZ());
                    iMFastChatEmoji.LJII(c1079660e5p.LIZIZ());
                    iMFastChatEmoji.LJI(realDrawable);
                    iMFastChatEmoji.LJIILJJIL(false);
                    arrayList2.add(iMFastChatEmoji);
                }
            }
        }
        arrayList.addAll(arrayList2);
        setData(arrayList);
    }

    public final void LJFF() {
        IMFastChatEmoji iMFastChatEmoji;
        if (getMAdapter().c.isEmpty() && this.c.getVisibility() == 0 && this.d.getChildCount() == getMAdapter().getItemCount()) {
            int itemCount = getMAdapter().getItemCount();
            for (int i = 0; i < itemCount; i++) {
                C1079630e5m mAdapter = getMAdapter();
                if (i >= 0) {
                    if (i < ((ArrayList) mAdapter.a).size() && (iMFastChatEmoji = (IMFastChatEmoji) ((ArrayList) mAdapter.a).get(i)) != null) {
                        getMAdapter().LLLLIL(i, iMFastChatEmoji);
                        IMModuleTag iMModuleTag = IMModuleTag.FAST_REPLY;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("FriendFeedEmojiBar 补偿调用埋点上报， ");
                        sb.append(iMFastChatEmoji.LJ());
                        sb.append(",position=");
                        sb.append(i);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    }
                } else {
                    mAdapter.getClass();
                }
            }
        }
    }

    public final void setOnEmojiClickListener(Function3<? super View, ? super IMFastChatEmoji, ? super Integer, Unit> function3) {
        this.e = function3;
    }

    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        getMAdapter().getClass();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.fee40.friendinteraction.ui.FriendFeedEmojiBar", "com_ss_android_ugc_aweme_im_feedguide_friendinteraction_ui_FriendFeedEmojiBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setData(List<IMFastChatEmoji> list) {
        ((LinkedHashMap) getMAdapter().c).clear();
        Lazy lazy = ImFriendFeedEmojiBarSetting.LIZ;
        if (((Boolean) ImFriendFeedEmojiBarSetting.LIZ.getValue()).booleanValue()) {
            getMAdapter().setData(new ArrayList());
            return;
        }
        if (list != null && !list.isEmpty()) {
            this.c.setVisibility(0);
            getMAdapter().b = this.e;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            int size = arrayList.size();
            List listSubList = arrayList;
            if (size >= 3) {
                listSubList = arrayList.subList(0, 3);
            }
            list.clear();
            list.addAll(listSubList);
            getMAdapter().setData(list);
            return;
        }
        this.c.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.ss.android.ugc.aweme.im.feedguide.friendinteraction.ui.FriendFeedEmojiBar] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    private final void setAWemeReplySmartEmoji(VideoItemParams videoItemParams) {
        List<ItemSmartEmojiStruct> list;
        int i;
        List<ItemSmartEmojiStruct> list2;
        Aweme aweme = videoItemParams.getAweme();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (aweme != null && (list = aweme.replySmartEmojis) != null && !list.isEmpty()) {
            if (aweme != null && (list2 = aweme.replySmartEmojis) != null) {
                i = 0;
                for (ItemSmartEmojiStruct itemSmartEmojiStruct : list2) {
                    if (!linkedHashSet.contains(itemSmartEmojiStruct.name)) {
                        Drawable realDrawable = EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(this.g, itemSmartEmojiStruct.name);
                        if (realDrawable != null) {
                            IMFastChatEmoji iMFastChatEmoji = new IMFastChatEmoji("familiar_favorite_reply");
                            iMFastChatEmoji.LJI(realDrawable);
                            iMFastChatEmoji.LJII(itemSmartEmojiStruct.name);
                            iMFastChatEmoji.LJFF(itemSmartEmojiStruct.content);
                            iMFastChatEmoji.LJIILJJIL(true);
                            arrayList.add(iMFastChatEmoji);
                            i++;
                            if (i >= this.a) {
                                int size = arrayList.size();
                                int i2 = this.a;
                                ArrayList arrayListSubList = arrayList;
                                if (size > i2) {
                                    arrayListSubList = arrayList.subList(0, i2);
                                }
                                setData(arrayListSubList);
                                return;
                            }
                        }
                        linkedHashSet.add(itemSmartEmojiStruct.name);
                    }
                }
            } else {
                i = 0;
            }
            if (arrayList.size() < this.a) {
                arrayList.addAll(LJ(i, linkedHashSet));
            }
            int size2 = arrayList.size();
            int i3 = this.a;
            ArrayList arrayListSubList2 = arrayList;
            if (size2 > i3) {
                arrayListSubList2 = arrayList.subList(0, i3);
            }
            setData(arrayListSubList2);
            return;
        }
        setData(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.disposables.Disposable LIZJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r19) {
        /*
            r18 = this;
            java.lang.String r0 = "videoItemParams"
            r15 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            boolean r1 = com.ss.android.ugc.aweme.im.sdk.abtest.FriendFeedFastChatPermanentExp.LIZ()
            r0 = 0
            r12 = r18
            if (r1 == 0) goto L14
            r12.setAWemeReplySmartEmoji(r15)
            return r0
        L14:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r15.getAweme()
            if (r1 == 0) goto L9c
            java.lang.String r5 = r1.getAid()
            if (r5 == 0) goto L9c
            kotlin.jvm.internal.Ref$BooleanRef r14 = new kotlin.jvm.internal.Ref$BooleanRef
            r14.<init>()
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMFastChatKeepShowExp.LIZ()
            if (r0 == 0) goto L47
            androidx.fragment.app.Fragment r2 = r15.fragment
            java.lang.String r0 = "getFragment(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.android.ugc.aweme.im.feedguide.friendinteraction.IMFastChatFragmentVM r0 = X.C10881047g.LIZ(r2)
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse r0 = r0.Yk1(r1)
            if (r0 == 0) goto L47
            io.reactivex.Observable r2 = io.reactivex.Observable.just(r0)
            r0 = 1
            r14.element = r0
            if (r2 != 0) goto L6f
        L47:
            r0 = 0
            com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService.createIIMInternalServicebyMonsterPlugin(r0)
            com.ss.android.ugc.aweme.im.service.service.IImEmojiService r0 = r0.getEmojiService()
            X.0v5j r4 = new X.0v5j
            r6 = 17
            r7 = 0
            java.lang.String r8 = "familiar_favorite_reply"
            r2 = 1000(0x3e8, double:4.94E-321)
            java.lang.Long r10 = java.lang.Long.valueOf(r2)
            r11 = 96
            r9 = r7
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            io.reactivex.Observable r2 = r0.LJIIJJI(r4)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r2 = r2.subscribeOn(r0)
        L6f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r2.observeOn(r0)
            kotlin.jvm.internal.ALambdaS23S1400000_24 r11 = new kotlin.jvm.internal.ALambdaS23S1400000_24
            r17 = 0
            r13 = r5
            r16 = r1
            r11.<init>(r12, r13, r14, r15, r16, r17)
            Y.AConsumerS111S0100000_24 r3 = new Y.AConsumerS111S0100000_24
            r0 = 49
            r3.<init>(r11, r0)
            kotlin.jvm.internal.ALambdaS149S1100000_24 r2 = new kotlin.jvm.internal.ALambdaS149S1100000_24
            r0 = 7
            r2.<init>(r12, r5, r0)
            Y.AConsumerS111S0100000_24 r1 = new Y.AConsumerS111S0100000_24
            r0 = 49
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
        L9c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.feedguide.friendinteraction.ui.FriendFeedEmojiBar.LIZJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams):io.reactivex.disposables.Disposable");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendFeedEmojiBar(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 3;
        this.b = context;
        this.c = View.inflate(context, R.layout.__res_0x7f0d1864, this);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hl4);
        this.d = recyclerView;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(485));
        this.g = AppContextManager.INSTANCE.getApplicationContext();
        this.h = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[赞]", "[比心]", "[看]"});
        recyclerView.setAdapter(getMAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.im.feedguide.friendinteraction.ui.FriendFeedEmojiBar$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }
        });
        if (IMFeedGuideBigFontV2Exp.LIZ()) {
            Intrinsics.checkNotNull(recyclerView);
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            UnitExtensionKt.setMargins(recyclerView, 0, 0, eCDensityUtil.getDp(6), 0);
            IMExtKt.LJIIL(eCDensityUtil.getDp(6), recyclerView);
        }
    }

    public static Disposable LJII(VideoItemParams videoItemParams, final Function1 callback) {
        String aid;
        AwemeEmojiReplyResponse awemeEmojiReplyResponseYk1;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        boolean z = false;
        if (IMFastChatKeepShowExp.LIZ()) {
            Fragment fragment = videoItemParams.fragment;
            Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
            IMFastChatFragmentVM iMFastChatFragmentVMLIZ = C10881047g.LIZ(fragment);
            if (iMFastChatFragmentVMLIZ != null && (awemeEmojiReplyResponseYk1 = iMFastChatFragmentVMLIZ.Yk1(aweme)) != null) {
                List<String> emojiList = awemeEmojiReplyResponseYk1.getEmojiList();
                if (emojiList == null || emojiList.isEmpty()) {
                    z = true;
                }
                callback.invoke(Boolean.valueOf(!z));
                return null;
            }
        }
        return IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getEmojiService().LJIIJJI(new C1733080v5j(aid, 17, null, "familiar_favorite_reply", null, 1000L, 96)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS247S0300000_24(callback, (Function1<? super Boolean, Unit>) videoItemParams, (VideoItemParams) aweme, (Aweme) 42), 49), new AConsumerS111S0100000_24(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.feedguide.friendinteraction.ui.FriendFeedEmojiBar$queryCanShowEmojiByContentFilter$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                callback.invoke(Boolean.TRUE);
                return Unit.INSTANCE;
            }
        }, 49));
    }

    public final List<IMFastChatEmoji> LJ(int i, Set<String> set) {
        ArrayList arrayList = new ArrayList();
        for (String str : EmojiServiceProxy.get().LJIJJ()) {
            if (!set.contains(str)) {
                Drawable realDrawable = EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(this.g, str);
                if (realDrawable != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(str);
                    sb.append(str);
                    String strRelease = StringBuilderCache.release(sb);
                    IMFastChatEmoji iMFastChatEmoji = new IMFastChatEmoji("familiar_favorite_reply");
                    iMFastChatEmoji.LJI(realDrawable);
                    iMFastChatEmoji.LJII(str);
                    iMFastChatEmoji.LJFF(strRelease);
                    iMFastChatEmoji.LJIILJJIL(false);
                    arrayList.add(iMFastChatEmoji);
                    i++;
                    if (i >= this.a) {
                        return arrayList;
                    }
                }
                set.add(str);
            }
        }
        for (String str2 : this.h) {
            if (!set.contains(str2)) {
                Drawable realDrawable2 = EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(this.g, str2);
                if (realDrawable2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str2);
                    sb2.append(str2);
                    sb2.append(str2);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    IMFastChatEmoji iMFastChatEmoji2 = new IMFastChatEmoji("familiar_favorite_reply");
                    iMFastChatEmoji2.LJI(realDrawable2);
                    iMFastChatEmoji2.LJII(str2);
                    iMFastChatEmoji2.LJFF(strRelease2);
                    iMFastChatEmoji2.LJIILJJIL(false);
                    arrayList.add(iMFastChatEmoji2);
                    i++;
                    if (i >= this.a) {
                        return arrayList;
                    }
                }
                set.add(str2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c9  */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.ss.android.ugc.aweme.im.feedguide.friendinteraction.ui.FriendFeedEmojiBar] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(boolean r12, java.lang.String r13, com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse r14) {
        /*
            r11 = this;
            if (r14 == 0) goto L52
            com.ss.android.ugc.aweme.base.api.BaseResponse$ServerTimeExtra r0 = r14.extra
            if (r0 == 0) goto L52
            java.lang.String r7 = r0.logid
        L8:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.LinkedHashSet r6 = new java.util.LinkedHashSet
            r6.<init>()
            r4 = 1
            r3 = 0
            if (r12 == 0) goto Lc9
            if (r14 == 0) goto Ldc
            java.util.List r1 = r14.getEmojiList()
            if (r1 == 0) goto Lb3
            java.util.ArrayList r9 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r9.<init>(r0)
            java.util.Iterator r8 = r1.iterator()
        L2d:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r2 = r8.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 91
            r1.append(r0)
            r1.append(r2)
            r0 = 93
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r9.add(r0)
            goto L2d
        L52:
            r7 = 0
            goto L8
        L54:
            java.util.Iterator r10 = r9.iterator()
        L58:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lb3
            java.lang.Object r9 = r10.next()
            java.lang.String r9 = (java.lang.String) r9
            boolean r0 = r6.contains(r9)
            if (r0 != 0) goto L58
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r9)
            r0.append(r9)
            r0.append(r9)
            java.lang.String r8 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            com.ss.android.ugc.aweme.emoji.service.IEmojiService r0 = com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy.get()
            com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter r1 = r0.getSmartAdapter()
            android.content.Context r0 = r11.b
            android.graphics.drawable.Drawable r2 = r1.getRealDrawable(r0, r9)
            if (r2 == 0) goto L58
            com.ss.android.ugc.aweme.comment.model.IMFastChatEmoji r1 = new com.ss.android.ugc.aweme.comment.model.IMFastChatEmoji
            java.lang.String r0 = "familiar_favorite_reply"
            r1.<init>(r0)
            r1.LJII(r9)
            r1.LJFF(r8)
            r1.LJI(r2)
            r1.LJIILJJIL(r4)
            r1.LJIIL(r7)
            r1.LJIILIIL(r13)
            r5.add(r1)
            r6.add(r9)
            int r1 = r5.size()
            int r0 = r11.a
            if (r1 < r0) goto L58
            goto Ldc
        Lb3:
            java.util.List r0 = r14.getEmojiList()
            if (r0 == 0) goto Lc3
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != 0) goto Lc9
            if (r14 == 0) goto Ldc
        Lc3:
            boolean r0 = r14.LJJLIIIJLLLLLLLZ()
            if (r0 != r4) goto Ldc
        Lc9:
            int r1 = r5.size()
            int r0 = r11.a
            if (r1 >= r0) goto Ldc
            int r0 = r5.size()
            java.util.List r0 = r11.LJ(r0, r6)
            r5.addAll(r0)
        Ldc:
            int r1 = r5.size()
            int r0 = r11.a
            if (r1 <= r0) goto Le8
            java.util.List r5 = r5.subList(r3, r0)
        Le8:
            r11.setData(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.feedguide.friendinteraction.ui.FriendFeedEmojiBar.LIZLLL(boolean, java.lang.String, com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse):void");
    }
}
