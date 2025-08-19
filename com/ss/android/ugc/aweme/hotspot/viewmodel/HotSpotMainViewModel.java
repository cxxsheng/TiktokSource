package com.ss.android.ugc.aweme.hotspot.viewmodel;

import X.C0QWN;
import X.C1119650f8K;
import X.C1319460kKb;
import X.C1319580kKn;
import X.C1319610kKq;
import X.C1319870kLG;
import X.C1319960kLP;
import X.C1320070kLa;
import X.C1320120kLf;
import X.C776000UPj;
import X.InterfaceC1319930kLM;
import Y.AConsumerS97S0100000_9;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.discover.model.HotSpotTimeLineItemVideo;
import com.ss.android.ugc.aweme.discover.model.HotSpotTimeLineOldItem;
import com.ss.android.ugc.aweme.discover.model.SearchTimeLineResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotRepo;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes22.dex */
public final class HotSpotMainViewModel extends ViewModel {
    public InterfaceC1319930kLM A;
    public boolean B;
    public boolean C;
    public boolean D;
    public long E;
    public boolean F;
    public boolean G;
    public boolean a;
    public C1320070kLa c;
    public C1319610kKq d;
    public List<HotSpotBoardTabStruct> g;
    public boolean h;
    public HotSpotParam i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10430m;
    public volatile HotSearchItem n;
    public boolean p;
    public boolean q;
    public HotSearchItem r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10431t;
    public boolean u;
    public boolean v;
    public boolean x;
    public Function1<? super String, C1319580kKn> b = AFLambdaS386S0000000_28.get$arr$(68);
    public final HotSpotRepo e = C1119650f8K.LIZ;
    public final HashMap<String, C1319580kKn> f = new HashMap<>();
    public FeedParam j = new FeedParam();
    public final MutableLiveData<Boolean> k = new MutableLiveData<>();
    public final NextLiveData<HotSearchItem> l = new NextLiveData<>();
    public final CopyOnWriteArrayList<HotSearchItem> o = new CopyOnWriteArrayList<>();
    public boolean w = true;
    public final C1319870kLG y = new C1319870kLG();
    public final HashSet<Aweme> z = new HashSet<>();

    public final HotSpotParam bl1() {
        HotSpotParam hotSpotParam = this.i;
        if (hotSpotParam != null) {
            return hotSpotParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hotSpotParam");
        return null;
    }

    public final int cl1() {
        if (this.r != null) {
            return 1;
        }
        if (this.p) {
            return 2;
        }
        if (!this.a) {
            return 0;
        }
        return 3;
    }

    public final void hl1() {
        if (this.D && System.currentTimeMillis() - this.E < 1000) {
            return;
        }
        this.D = true;
        this.E = System.currentTimeMillis();
        Yk1(new C1320120kLf(null, null, null, null, null, false, null, 4, 0, 767), false, false, AFLambdaS326S0000000_28.get$arr$(358));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void il1() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        int iIndexOf;
        MutableLiveData<HotSearchItem> mutableLiveData;
        MutableLiveData mutableLiveData2;
        if (!this.v) {
            return;
        }
        C1320070kLa c1320070kLa = this.c;
        HotSearchItem value = null;
        if (c1320070kLa != null && (mutableLiveData2 = c1320070kLa.s) != null) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) mutableLiveData2.getValue();
        } else {
            copyOnWriteArrayList = null;
        }
        C1319610kKq c1319610kKq = this.d;
        if (c1319610kKq != null && (mutableLiveData = c1319610kKq.w) != null) {
            value = mutableLiveData.getValue();
        }
        if (copyOnWriteArrayList != null && (iIndexOf = copyOnWriteArrayList.indexOf(value)) >= 0 && copyOnWriteArrayList.size() - iIndexOf < 3) {
            fl1(50, copyOnWriteArrayList.size(), new ALambdaS501S0200000_28(copyOnWriteArrayList, (CopyOnWriteArrayList<HotSearchItem>) this, (HotSpotMainViewModel) 43));
        }
    }

    public final synchronized C1319580kKn el1(String it) {
        C1319580kKn c1319580kKnInvoke;
        Intrinsics.checkNotNullParameter(it, "it");
        HashMap<String, C1319580kKn> map = this.f;
        c1319580kKnInvoke = map.get(it);
        if (c1319580kKnInvoke == null) {
            c1319580kKnInvoke = this.b.invoke(it);
            map.put(it, c1319580kKnInvoke);
        }
        return c1319580kKnInvoke;
    }

    public final synchronized C1319580kKn dl1(HotSpotBoardTabStruct channelInfo) {
        C1319580kKn c1319580kKnInvoke;
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        String strLIZIZ = C1319460kKb.LIZIZ(channelInfo.getMBoardType(), channelInfo.getMBoardSubType());
        HashMap<String, C1319580kKn> map = this.f;
        c1319580kKnInvoke = map.get(strLIZIZ);
        if (c1319580kKnInvoke == null) {
            c1319580kKnInvoke = this.b.invoke(strLIZIZ);
            map.put(strLIZIZ, c1319580kKnInvoke);
        }
        return c1319580kKnInvoke;
    }

    public final CopyOnWriteArrayList<HotSearchItem> al1(List<HotSpotTimeLineOldItem> list) {
        HotSearchItem hotspotInfo;
        CopyOnWriteArrayList<HotSearchItem> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        if (list != null) {
            for (HotSpotTimeLineOldItem hotSpotTimeLineOldItem : list) {
                HotSearchItem hotSearchItem = new HotSearchItem();
                if (hotSpotTimeLineOldItem.getType() == 0) {
                    HotSpotTimeLineItemVideo timeLineItemVideo = hotSpotTimeLineOldItem.getTimeLineItemVideo();
                    if (timeLineItemVideo != null) {
                        hotSearchItem.setTimeLineItemAwemeId(timeLineItemVideo.getAwemeId());
                        hotSearchItem.setWord(hotSpotTimeLineOldItem.getDesc());
                    }
                } else if (hotSpotTimeLineOldItem.getType() == 2 && (hotspotInfo = hotSpotTimeLineOldItem.getHotspotInfo()) != null) {
                    hotSearchItem = hotspotInfo;
                }
                if (hotSpotTimeLineOldItem.getType() == 0 || hotSpotTimeLineOldItem.getType() == 2) {
                    hotSearchItem.setTimeLineItemType(hotSpotTimeLineOldItem.getType());
                    hotSearchItem.channelInfo = C1319960kLP.LIZIZ(bl1());
                    hotSearchItem.setPosition(0);
                    copyOnWriteArrayList.add(hotSearchItem);
                }
            }
            if (this.n != null) {
                Iterator<HotSearchItem> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next().setParentWord(this.n);
                }
            } else {
                synchronized (this.o) {
                    Iterator<HotSearchItem> it2 = copyOnWriteArrayList.iterator();
                    while (it2.hasNext()) {
                        HotSearchItem next = it2.next();
                        HotSearchItem hotSearchItem2 = new HotSearchItem();
                        hotSearchItem2.setWord(bl1().getParentWord());
                        next.setParentWord(hotSearchItem2);
                        this.o.add(next);
                    }
                }
            }
        }
        return copyOnWriteArrayList;
    }

    public final void jl1(HotSearchItem item, HotSpotBoardTabStruct hotSpotBoardTabStruct) {
        List<HotSearchItem> list;
        Intrinsics.checkNotNullParameter(item, "item");
        if (hotSpotBoardTabStruct == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(item);
            sb.append(" 当前channel为空");
            CrashlyticsWrapper.catchException(new RuntimeException(StringBuilderCache.release(sb)));
            return;
        }
        HotSearchEntity hotSearchEntity = dl1(hotSpotBoardTabStruct).d;
        if (hotSearchEntity != null) {
            list = hotSearchEntity.getList();
        } else {
            list = null;
        }
        String str = HotSpotUtils.LIZ;
        CopyOnWriteArrayList<HotSearchItem> copyOnWriteArrayListLJ = HotSpotUtils.LJ(list, this.f10431t);
        C1320070kLa c1320070kLa = this.c;
        if (c1320070kLa != null) {
            c1320070kLa.ql1(copyOnWriteArrayListLJ, false);
        }
        C1319610kKq c1319610kKq = this.d;
        if (c1319610kKq != null) {
            C0QWN.LIZIZ(c1319610kKq.y, hotSpotBoardTabStruct);
        }
    }

    public final void gl1(FeedParam param, HotSpotParam hotSpotParam) {
        int i;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(hotSpotParam, "hotSpotParam");
        this.j = param;
        this.i = hotSpotParam;
        hotSpotParam.getFromNewNearbyTag();
        if (hotSpotParam.getBoardType() == 1) {
            this.h = true;
        }
        this.f10431t = hotSpotParam.isFromSearchTimeLine();
        if (this.f10430m) {
            fl1(50, 0, new ALambdaS912S0100000_28(this, 169));
        }
        HotSpotBoardTabStruct hotSpotBoardTabStructLIZIZ = C1319960kLP.LIZIZ(hotSpotParam);
        String sentenceId = hotSpotParam.getSentenceId();
        String hotSearch = param.getHotSearch();
        String hotSearch2 = "";
        if (hotSearch == null) {
            hotSearch = "";
        }
        String parentWord = hotSpotParam.getParentWord();
        if (parentWord == null) {
            parentWord = "";
        }
        if (param.getTrending().booleanValue()) {
            hotSearch2 = param.getHotSearch();
        }
        Intrinsics.checkNotNull(hotSearch2);
        String hotListParam = hotSpotParam.getHotListParam();
        if (hotSpotParam.getWordType() == 14) {
            i = 1;
        } else {
            i = 0;
        }
        Yk1(new C1320120kLf(hotSearch, parentWord, sentenceId, hotSearch2, hotSpotBoardTabStructLIZIZ, true, hotListParam, 0, i, 320), false, false, AFLambdaS326S0000000_28.get$arr$(358));
        if (!this.f10431t || this.f10430m) {
            HotSpotBoardTabStruct hotSpotBoardTabStruct = new HotSpotBoardTabStruct();
            hotSpotBoardTabStruct.setMBoardType(bl1().getBoardType());
            hotSpotBoardTabStruct.setMBoardSubType(bl1().getBoardSubType());
            hotSpotBoardTabStruct.setMHideListName(bl1().hideListName);
            ol1(8, null, hotSpotBoardTabStruct, this, this.j.getHotSearch(), "", false);
            C1320070kLa c1320070kLa = this.c;
            if (c1320070kLa != null) {
                c1320070kLa.refresh();
            }
        }
    }

    public final void fl1(int i, int i2, Function1<? super SearchTimeLineResponse, ? extends CopyOnWriteArrayList<HotSearchItem>> then) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(then, "then");
        long j = 0;
        try {
            String parentId = bl1().getParentId();
            if (parentId != null) {
                j = Long.parseLong(parentId);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.vie1.hot42", "gseatilin1li", "java/lang/Exception", ProfileManager.VERSION);
        }
        Single<SearchTimeLineResponse> singleLIZJ = this.e.LIZJ(new C776000UPj(j, i, i2));
        ALambdaS501S0200000_28 aLambdaS501S0200000_28 = new ALambdaS501S0200000_28(this, (HotSpotMainViewModel) then, (Function1<? super SearchTimeLineResponse, ? extends CopyOnWriteArrayList<HotSearchItem>>) 42);
        final AFLambdaS377S0000000_19 error = AFLambdaS377S0000000_19.get$arr$(356);
        Intrinsics.checkNotNullParameter(singleLIZJ, "<this>");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullExpressionValue(singleLIZJ.subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS903S0100000_19(aLambdaS501S0200000_28, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 484), 26), new AConsumerS97S0100000_9((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotUtilsKt$execute$disposable$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = error;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 26)), "subscribe(...)");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055 A[PHI: r4
      0x0055: PHI (r4v1 X.0kLc) = (r4v2 X.0kLc), (r4v2 X.0kLc), (r4v3 X.0kLc) binds: [B:17:0x0034, B:19:0x0038, B:15:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void kl1(com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel r6, java.lang.String r7, java.lang.String r8) {
        /*
            X.0kKq r0 = r6.d
            r3 = 0
            if (r0 == 0) goto L1c
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.discover.model.HotSearchItem> r0 = r0.w
            if (r0 == 0) goto L1c
            java.lang.Object r5 = r0.getValue()
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r5 = (com.ss.android.ugc.aweme.discover.model.HotSearchItem) r5
            if (r5 == 0) goto L1d
            java.lang.String r0 = r5.getWord()
            boolean r0 = android.text.TextUtils.equals(r7, r0)
            if (r0 != 0) goto L1d
        L1b:
            return
        L1c:
            r5 = r3
        L1d:
            X.0kLa r2 = r6.c
            r0 = 0
            if (r2 == 0) goto L8c
            java.lang.String r1 = X.C1320040kLX.LIZ(r0, r7, r8)
            X.0kLc r4 = r2.cl1(r1)
            if (r4 != 0) goto L55
        L2c:
            com.ss.android.ugc.aweme.search.model.HotSpotParam r1 = r6.bl1()
            boolean r1 = X.C786970UnE.LIZ(r1)
            if (r1 != 0) goto L55
            X.0kLM r1 = r6.A
            if (r1 != 0) goto L55
            if (r5 == 0) goto L40
            int r0 = r5.getVideoCount()
        L40:
            X.0kKq r2 = r6.d
            if (r2 == 0) goto L1b
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r2.z
            java.lang.Object r1 = r1.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L8e
            int r1 = r1.intValue()
            if (r1 != r0) goto L8e
            return
        L55:
            X.0kLa r2 = r6.c
            if (r2 == 0) goto L62
            r1 = 3
            java.lang.String r1 = X.C1320040kLX.LIZ(r1, r7, r8)
            X.0kLc r3 = r2.cl1(r1)
        L62:
            if (r4 == 0) goto L8a
            X.0kLh r1 = r4.LIZ
            boolean r1 = r1.LIZ
            if (r1 == 0) goto L87
            int r2 = r4.LIZLLL
            int r1 = r4.LIZJ
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r1)
        L72:
            if (r3 == 0) goto L82
            X.0kLh r0 = r3.LIZ
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L84
            int r1 = r3.LIZLLL
            int r0 = r3.LIZJ
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
        L82:
            int r0 = r0 + r2
            goto L40
        L84:
            int r0 = r3.LIZJ
            goto L82
        L87:
            int r2 = r4.LIZJ
            goto L72
        L8a:
            r2 = 0
            goto L72
        L8c:
            r4 = r3
            goto L2c
        L8e:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r2.z
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C0QWN.LIZIZ(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel.kl1(com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if (r6 == null) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void nl1(com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel r16, java.lang.String r17, java.lang.String r18) {
        /*
            r10 = 0
            r3 = r16
            r3.getClass()
            java.lang.String r0 = "s"
            r9 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r3.f10430m
            r2 = 1
            r7 = 0
            if (r0 == 0) goto L1f
            r3.f10431t = r7
            X.0kLa r0 = r3.c
            if (r0 == 0) goto L1b
            r0.x = r7
        L1b:
            r3.f10430m = r7
            r3.x = r2
        L1f:
            X.0kLa r0 = r3.c
            r13 = 0
            r4 = r18
            if (r0 == 0) goto L86
            androidx.lifecycle.MutableLiveData r0 = r0.s
            if (r0 == 0) goto L86
            java.lang.Object r5 = r0.getValue()
            java.util.concurrent.CopyOnWriteArrayList r5 = (java.util.concurrent.CopyOnWriteArrayList) r5
            if (r5 == 0) goto L86
            java.util.Iterator r8 = r5.iterator()
        L36:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lb7
            java.lang.Object r6 = r8.next()
            r1 = r6
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r1 = (com.ss.android.ugc.aweme.discover.model.HotSearchItem) r1
            java.lang.String r0 = r1.getWord()
            boolean r0 = android.text.TextUtils.equals(r0, r9)
            if (r0 == 0) goto L36
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r1.getParentWord()
            if (r0 == 0) goto Lb5
            java.lang.String r0 = r0.getWord()
        L57:
            boolean r0 = android.text.TextUtils.equals(r0, r4)
            if (r0 == 0) goto L36
        L5d:
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r6 = (com.ss.android.ugc.aweme.discover.model.HotSearchItem) r6
            if (r6 != 0) goto Lb9
            java.util.Iterator r5 = r5.iterator()
        L65:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lb3
            java.lang.Object r6 = r5.next()
            r1 = r6
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r1 = (com.ss.android.ugc.aweme.discover.model.HotSearchItem) r1
            java.lang.String r0 = r1.getWord()
            boolean r0 = android.text.TextUtils.equals(r0, r9)
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r0 = r1.getParentWord()
            if (r0 != 0) goto L65
        L82:
            com.ss.android.ugc.aweme.discover.model.HotSearchItem r6 = (com.ss.android.ugc.aweme.discover.model.HotSearchItem) r6
            if (r6 != 0) goto Lb9
        L86:
            boolean r0 = r3.B
            if (r0 != 0) goto Lb2
            r3.B = r2
            X.0kLf r8 = new X.0kLf
            X.0kKq r0 = r3.d
            if (r0 == 0) goto L9c
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct> r0 = r0.y
            if (r0 == 0) goto L9c
            java.lang.Object r13 = r0.getValue()
            com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct r13 = (com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct) r13
        L9c:
            r14 = 0
            r18 = 1002(0x3ea, float:1.404E-42)
            r11 = r10
            r12 = r10
            r15 = r10
            r16 = r14
            r17 = r14
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            kotlin.jvm.internal.ALambdaS73S2100000_28 r1 = new kotlin.jvm.internal.ALambdaS73S2100000_28
            r0 = 1
            r1.<init>(r3, r9, r4, r0)
            r3.Yk1(r8, r2, r2, r1)
        Lb2:
            return
        Lb3:
            r6 = r13
            goto L82
        Lb5:
            r0 = r13
            goto L57
        Lb7:
            r6 = r13
            goto L5d
        Lb9:
            r3.B = r7
            java.lang.String r7 = ""
            r8 = 0
            r10 = 8
            r5 = r9
            r9 = r2
            r4 = r3
            r6 = r6
            ml1(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel.nl1(com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct] */
    public final void Yk1(final C1320120kLf requestParam, final boolean z, boolean z2, final Function0<Unit> then) {
        final CopyOnWriteArrayList copyOnWriteArrayList;
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(then, "then");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = requestParam.LJ;
        objectRef.element = r0;
        if (r0 == 0) {
            objectRef.element = new HotSpotBoardTabStruct();
        }
        final C1319580kKn c1319580kKnDl1 = dl1((HotSpotBoardTabStruct) objectRef.element);
        C1320070kLa c1320070kLa = this.c;
        if (c1320070kLa != null && (mutableLiveData = c1320070kLa.s) != null) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) mutableLiveData.getValue();
        } else {
            copyOnWriteArrayList = null;
        }
        InterfaceC1319930kLM interfaceC1319930kLM = this.A;
        final Function1<HotSearchListResponse, Unit> function1 = new Function1<HotSearchListResponse, Unit>() { // from class: com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel$getAllSpots$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code restructure failed: missing block: B:100:0x018a, code lost:
            
                r3 = new com.ss.android.ugc.aweme.discover.model.HotSearchItem();
                r2 = r5;
                r1 = r6;
                r3.setWord(r2.LIZ);
                r3.setHistory(true);
                r3.setOffline(true);
                r3.setSentenceId(r2.LIZJ);
             */
            /* JADX WARN: Code restructure failed: missing block: B:101:0x01a3, code lost:
            
                if (r7 != null) goto L113;
             */
            /* JADX WARN: Code restructure failed: missing block: B:102:0x01a5, code lost:
            
                r0 = r1.element;
             */
            /* JADX WARN: Code restructure failed: missing block: B:103:0x01a9, code lost:
            
                r3.channelInfo = r0;
                r8.add(r3);
             */
            /* JADX WARN: Code restructure failed: missing block: B:113:0x01ca, code lost:
            
                r0 = r7;
             */
            /* JADX WARN: Code restructure failed: missing block: B:98:0x0186, code lost:
            
                if (r8.isEmpty() != false) goto L104;
             */
            /* JADX WARN: Code restructure failed: missing block: B:99:0x0188, code lost:
            
                if (r3 >= 0) goto L104;
             */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.discover.model.HotSearchListResponse r12) {
                /*
                    Method dump skipped, instructions count: 469
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel$getAllSpots$2.invoke(java.lang.Object):java.lang.Object");
            }
        };
        c1319580kKnDl1.getClass();
        HotSearchListResponse value = c1319580kKnDl1.a.getValue();
        if (value != null && !z2 && requestParam.LJIIIIZZ != 4) {
            function1.invoke(value);
            return;
        }
        if (interfaceC1319930kLM != null) {
            interfaceC1319930kLM.LIZIZ();
            if (!c1319580kKnDl1.i) {
                return;
            }
            interfaceC1319930kLM.LJ(new Function2<List<? extends HotSearchItem>, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotChannelViewModel$getChannelSpots$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends HotSearchItem> list, Boolean bool) {
                    HotSearchEntity data;
                    List<HotSearchItem> list2;
                    List<? extends HotSearchItem> listEmptyList;
                    List<? extends HotSearchItem> list3 = list;
                    boolean zBooleanValue = bool.booleanValue();
                    C1319580kKn c1319580kKn = c1319580kKnDl1;
                    c1319580kKn.i = zBooleanValue;
                    if (requestParam.LJIIIIZZ == 4) {
                        HotSearchListResponse hotSearchListResponse = c1319580kKn.e;
                        if (hotSearchListResponse != null && (data = hotSearchListResponse.getData()) != null && (list2 = data.getList()) != null) {
                            if (list3 != null) {
                                listEmptyList = list3;
                            } else {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            list2.addAll(listEmptyList);
                        }
                        HotSearchListResponse hotSearchListResponseYk1 = c1319580kKnDl1.e;
                        if (hotSearchListResponseYk1 == null) {
                            hotSearchListResponseYk1 = C1319580kKn.Yk1(list3);
                        }
                        C1319580kKn c1319580kKn2 = c1319580kKnDl1;
                        Function1<HotSearchListResponse, Unit> function12 = function1;
                        c1319580kKn2.getClass();
                        c1319580kKn2.Zk1(hotSearchListResponseYk1, function12, C1319580kKn.Yk1(list3));
                    } else {
                        c1319580kKn.Zk1(C1319580kKn.Yk1(list3), function1, null);
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        HotSpotUtilsKt.LIZ(c1319580kKnDl1.j.LIZ(requestParam), new ALambdaS501S0200000_28(c1319580kKnDl1, (C1319580kKn) function1, (Function1<? super HotSearchListResponse, Unit>) 41));
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0154, code lost:
    
        r6.addAll(r9, r5);
        r7.ql1(r6, false);
        r0 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c8 A[EDGE_INSN: B:136:0x00c8->B:55:0x00c8 BREAK  A[LOOP:2: B:102:0x019d->B:139:0x019d]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void ll1(int r16, com.ss.android.ugc.aweme.discover.model.HotSearchItem r17, com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel r18, final java.lang.String r19, java.lang.String r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel.ll1(int, com.ss.android.ugc.aweme.discover.model.HotSearchItem, com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void ml1(com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel r10, java.lang.String r11, com.ss.android.ugc.aweme.discover.model.HotSearchItem r12, java.lang.String r13, boolean r14, boolean r15, int r16) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel.ml1(com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel, java.lang.String, com.ss.android.ugc.aweme.discover.model.HotSearchItem, java.lang.String, boolean, boolean, int):void");
    }

    public static void ol1(int i, HotSearchItem hotSearchItem, HotSpotBoardTabStruct hotSpotBoardTabStruct, HotSpotMainViewModel hotSpotMainViewModel, String str, String str2, boolean z) {
        InterfaceC1319930kLM interfaceC1319930kLM;
        String sentenceId;
        HotSpotBoardTabStruct hotSpotBoardTabStruct2;
        String strLIZJ;
        C1319610kKq c1319610kKq;
        HotSpotBoardTabStruct hotSpotBoardTabStruct3 = hotSpotBoardTabStruct;
        String visibleId = str2;
        if ((i & 4) != 0) {
            visibleId = "";
        }
        if ((i & 8) != 0) {
            z = true;
        }
        if ((i & 16) != 0) {
            hotSpotBoardTabStruct3 = null;
        }
        hotSpotMainViewModel.getClass();
        Intrinsics.checkNotNullParameter(visibleId, "visibleId");
        if (str != null) {
            if (hotSearchItem != null && (c1319610kKq = hotSpotMainViewModel.d) != null) {
                C0QWN.LIZ(c1319610kKq.w, hotSearchItem);
            }
            if (z && ((interfaceC1319930kLM = hotSpotMainViewModel.A) == null || (strLIZJ = interfaceC1319930kLM.LIZJ()) == null || strLIZJ.length() == 0)) {
                HotSpotRepo hotSpotRepo = hotSpotMainViewModel.e;
                if (hotSearchItem == null || (sentenceId = hotSearchItem.getSentenceId()) == null) {
                    sentenceId = hotSpotMainViewModel.bl1().getSentenceId();
                }
                String strLIZ = C1319960kLP.LIZ(hotSpotMainViewModel.j, hotSpotMainViewModel.bl1());
                if (hotSearchItem != null && (hotSpotBoardTabStruct2 = hotSearchItem.channelInfo) != null) {
                    hotSpotBoardTabStruct3 = hotSpotBoardTabStruct2;
                }
                HotSpotUtilsKt.LIZ(hotSpotRepo.LIZIZ(str, sentenceId, visibleId, strLIZ, hotSpotBoardTabStruct3), new ALambdaS912S0100000_28(hotSpotMainViewModel, 170));
            }
            C1319610kKq c1319610kKq2 = hotSpotMainViewModel.d;
            if (c1319610kKq2 != null && str.length() != 0 && !TextUtils.equals(c1319610kKq2.v.getValue(), str)) {
                C0QWN.LIZIZ(c1319610kKq2.v, str);
            }
        }
    }
}
