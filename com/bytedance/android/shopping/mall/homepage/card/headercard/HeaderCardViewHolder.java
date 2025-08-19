package com.bytedance.android.shopping.mall.homepage.card.headercard;

import X.AbstractC590900Mzl;
import X.C0N3O;
import X.C590830Mze;
import X.C591350N1e;
import X.C591990N3q;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.model.SkinConfig;
import com.bytedance.android.shopping.mall.homepage.card.headercard.HeaderCardViewHolder;
import com.bytedance.android.shopping.mall.homepage.card.headercard.HeaderCardViewHolder$sendDataToPageCard$1;
import com.bytedance.android.shopping.mall.homepage.card.headercard.components.ToolAreaComponent;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.BtmData;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class HeaderCardViewHolder extends BaseViewHolder {
    public static final /* synthetic */ int u = 0;
    public final View p;
    public final C590830Mze q;
    public HeaderCardData r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final List<AbstractC590900Mzl<HeaderCardData>> f7172t;

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final boolean needScrollEvent() {
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onHide() {
        super.onHide();
        TimonTransmit.android_view_View_post(this.p, new Runnable() { // from class: X.0Mzg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.l2("list", "", false);
            }
        });
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onShow() {
        super.onShow();
        TimonTransmit.android_view_View_post(this.p, new Runnable() { // from class: X.0Mzh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.l2("list", "", true);
            }
        });
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onCreate() {
        IECNativeHomeHost iECNativeHomeHost;
        super.onCreate();
        this.q.G1(this.p);
        ActivityResultCaller activityResultCallerLLLIIL = this.q.b.LIZIZ.LLLIIL();
        if ((activityResultCallerLLLIIL instanceof IECNativeHomeHost) && (iECNativeHomeHost = (IECNativeHomeHost) activityResultCallerLLLIIL) != null) {
            iECNativeHomeHost.MC(new AnonymousClass1(this));
        }
        Iterator<AbstractC590900Mzl<HeaderCardData>> it = this.f7172t.iterator();
        while (it.hasNext()) {
            it.next().onCreate();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onRelease() {
        IECNativeHomeHost iECNativeHomeHost;
        super.onRelease();
        Iterator<AbstractC590900Mzl<HeaderCardData>> it = this.f7172t.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
        ActivityResultCaller activityResultCallerLLLIIL = this.q.b.LIZIZ.LLLIIL();
        if ((activityResultCallerLLLIIL instanceof IECNativeHomeHost) && (iECNativeHomeHost = (IECNativeHomeHost) activityResultCallerLLLIIL) != null) {
            iECNativeHomeHost.aN(new AnonymousClass2(this));
        }
        this.q.onRelease();
    }

    /* renamed from: com.bytedance.android.shopping.mall.homepage.card.headercard.HeaderCardViewHolder$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, HeaderCardViewHolder.class, "onThemeChange", "onThemeChange(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            HeaderCardViewHolder headerCardViewHolder = (HeaderCardViewHolder) this.receiver;
            headerCardViewHolder.q.f = z;
            Iterator it = ((ArrayList) headerCardViewHolder.f7172t).iterator();
            while (it.hasNext()) {
                ((AbstractC590900Mzl) it.next()).LIZLLL();
            }
        }
    }

    /* renamed from: com.bytedance.android.shopping.mall.homepage.card.headercard.HeaderCardViewHolder$onRelease$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, HeaderCardViewHolder.class, "onThemeChange", "onThemeChange(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            HeaderCardViewHolder headerCardViewHolder = (HeaderCardViewHolder) this.receiver;
            headerCardViewHolder.q.f = z;
            Iterator it = ((ArrayList) headerCardViewHolder.f7172t).iterator();
            while (it.hasNext()) {
                ((AbstractC590900Mzl) it.next()).LIZLLL();
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public final View tryFindElementByName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.p.findViewWithTag(name);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    public HeaderCardViewHolder(View cardView, C590830Mze mallContext) {
        super(cardView);
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        this.p = cardView;
        this.q = mallContext;
        this.s = "";
        ArrayList arrayList = new ArrayList();
        this.f7172t = arrayList;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            arrayList.add(new ToolAreaComponent(cardView, mallContext));
            arrayList.add(new C0N3O(cardView, mallContext));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onPageVisibleChange(boolean z, String source, String pageSource) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        l2(source, pageSource, z);
    }

    public final void l2(String str, String str2, boolean z) {
        boolean firstBind;
        ECHybridListItemVO itemData;
        ECHybridListItemVO itemData2;
        if (z && (itemData2 = getItemData()) != null) {
            firstBind = itemData2.getFirstBind();
        } else {
            firstBind = false;
        }
        boolean z2 = this.q.h;
        if (firstBind && z && !z2) {
            TimonTransmit.android_view_View_post(this.p, new Runnable() { // from class: X.0Mvx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLJIIIIZZ;
                    HeaderCardViewHolder headerCardViewHolder = this.a;
                    ECHybridListItemVO itemData3 = headerCardViewHolder.getItemData();
                    if (itemData3 != null && (strLJIIIIZZ = itemData3.LJIIIIZZ()) != null && strLJIIIIZZ.length() != 0) {
                        int itemViewType = headerCardViewHolder.getItemViewType();
                        String str3 = headerCardViewHolder.s;
                        CoroutineScope coroutineScope = headerCardViewHolder.q.o;
                        if (coroutineScope == null) {
                            return;
                        }
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new HeaderCardViewHolder$sendDataToPageCard$1(headerCardViewHolder, strLJIIIIZZ, itemViewType, str3, null), 3, null);
                    }
                }
            });
        }
        this.q.P0(Boolean.valueOf(z2), z, firstBind);
        Lazy lazy = ECMallLogUtil.LIZ;
        C591990N3q c591990N3q = C591990N3q.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("headerCard_visible: ");
        sb.append(z);
        sb.append(", source:");
        sb.append(str);
        sb.append(", pageSource:");
        sb.append(str2);
        sb.append(", isCacheData:");
        sb.append(z2);
        sb.append(", isFirstShow:");
        sb.append(firstBind);
        ECMallLogUtil.LIZLLL(c591990N3q, StringBuilderCache.release(sb));
        if (firstBind && (itemData = getItemData()) != null) {
            itemData.I = false;
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        String string;
        Object obj2;
        String str;
        HeaderCardData.MiddleArea middleArea;
        HeaderCardData.ChannelCards activityList;
        HeaderCardData.MiddleArea middleArea2;
        HeaderCardData.ChannelCards activityList2;
        String bffEcomSceneId;
        ECHybridListItemVO itemData;
        HashMap<String, Object> mapLJFF;
        HashMap<String, Object> mapLJFF2;
        Object obj3;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        super.onBind(obj, itemId, eCHybridListItemConfig);
        ECHybridListItemVO itemData2 = getItemData();
        BtmData btmData = null;
        if (itemData2 != null && (mapLJFF2 = itemData2.LJFF()) != null && (obj3 = mapLJFF2.get("isCacheData")) != null) {
            string = obj3.toString();
        } else {
            string = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(string, ProfileManager.VERSION);
        ECHybridListItemVO itemData3 = getItemData();
        if (itemData3 != null && (mapLJFF = itemData3.LJFF()) != null) {
            obj2 = mapLJFF.get("skin");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
            str = "";
        }
        boolean z = true;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (str.length() > 0 && !Intrinsics.areEqual(str, this.s)) {
                this.s = str;
                this.q.n = (SkinConfig) C591350N1e.LIZJ().fromJson(this.s, SkinConfig.class);
                Lazy lazy = ECMallLogUtil.LIZ;
                C591990N3q c591990N3q = C591990N3q.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HeaderCardViewHolder onBind skin parse cost=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                ECMallLogUtil.LIZLLL(c591990N3q, StringBuilderCache.release(sb));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.hea1.hea28", "obi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (getLastItemData() == getItemData() && ((itemData = getItemData()) == null || !Intrinsics.areEqual(itemData.E, Boolean.TRUE))) {
            Lazy lazy2 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C591990N3q.LIZIZ, "HeaderCardViewHolder onBind fail, data not change");
            return;
        }
        if (obj == this.r) {
            Lazy lazy3 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C591990N3q.LIZIZ, "HeaderCardViewHolder onBind fail, current mode not change");
            return;
        }
        if (!(obj instanceof HeaderCardData)) {
            Lazy lazy4 = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZIZ(C591990N3q.LIZIZ, "HeaderCardViewHolder onBind fail, data is not HeaderCardData");
            return;
        }
        HeaderCardData headerCardData = (HeaderCardData) obj;
        this.r = headerCardData;
        C590830Mze c590830Mze = this.q;
        c590830Mze.h = zAreEqual;
        c590830Mze.l = headerCardData;
        if (headerCardData != null && (bffEcomSceneId = headerCardData.getBffEcomSceneId()) != null && bffEcomSceneId.length() != 0) {
            c590830Mze.e = bffEcomSceneId;
        }
        HeaderCardData headerCardData2 = this.r;
        if (headerCardData2 != null && (middleArea = headerCardData2.getMiddleArea()) != null && (activityList = middleArea.getActivityList()) != null && activityList.getBtmData() != null) {
            HeaderCardData headerCardData3 = this.r;
            if (headerCardData3 != null && (middleArea2 = headerCardData3.getMiddleArea()) != null && (activityList2 = middleArea2.getActivityList()) != null) {
                btmData = activityList2.getBtmData();
            }
        } else {
            HeaderCardData headerCardData4 = this.r;
            if (headerCardData4 != null) {
                btmData = headerCardData4.getBtmData();
            }
        }
        C590830Mze c590830Mze2 = this.q;
        if (btmData != null) {
            c590830Mze2.j = btmData;
        } else {
            c590830Mze2.getClass();
        }
        Iterator it = ((ArrayList) this.f7172t).iterator();
        while (it.hasNext()) {
            ((AbstractC590900Mzl) it.next()).LIZ(this.r, itemId);
        }
        ECHybridListItemVO itemData4 = getItemData();
        if (itemData4 != null) {
            itemData4.E = Boolean.FALSE;
        }
        Lazy lazy5 = ECMallLogUtil.LIZ;
        C591990N3q c591990N3q2 = C591990N3q.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("HeaderCardViewHolder onBind success isCacheData=");
        sb2.append(zAreEqual);
        sb2.append(", skin is empty: ");
        if (str.length() != 0) {
            z = false;
        }
        sb2.append(z);
        ECMallLogUtil.LIZLLL(c591990N3q2, StringBuilderCache.release(sb2));
    }
}
