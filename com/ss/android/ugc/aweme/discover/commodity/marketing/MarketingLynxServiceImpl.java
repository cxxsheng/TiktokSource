package com.ss.android.ugc.aweme.discover.commodity.marketing;

import X.C1541590q6s;
import X.C877210YMq;
import X.InterfaceC373400Edj;
import X.InterfaceC893040Ytv;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService;
import com.ss.android.ugc.aweme.discover.model.pushtimecard.PushTimeLayoutData;
import com.ss.android.ugc.aweme.discover.model.pushtimecard.PushTimeLynxFeedOutData;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS139S0110000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class MarketingLynxServiceImpl implements MarketingLynxService {
    public BulletContainerView LIZ;
    public WeakReference<Context> LIZIZ;
    public WeakReference<ViewGroup> LIZJ;
    public int LJ;
    public String LJFF;
    public String LJI;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LIZLLL = 2;
    public int LJII = -2;
    public int LJIIIIZZ = -2;
    public String LJIILIIL = "left";
    public final JSONObject LJIILJJIL = new JSONObject();
    public final JSONObject LJIILL = new JSONObject();

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService
    public final int getNoShow() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService
    public final BulletContainerView getView() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService
    public final int lifeCycleStrategy() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService
    public final void release() {
        BulletContainerView bulletContainerView = this.LIZ;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        WeakReference<Context> weakReference = this.LIZIZ;
        if (weakReference != null) {
            weakReference.clear();
        }
        WeakReference<ViewGroup> weakReference2 = this.LIZJ;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        ThreadUtilsKt.runOnMainThread(new ALambdaS857S0100000_26(this, 99));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService
    public final MarketingLynxServiceImpl LIZ(boolean z) {
        String str;
        WeakReference<Context> weakReference;
        WeakReference<ViewGroup> weakReference2;
        WeakReference<Context> weakReference3;
        Context context;
        int i;
        ViewGroup viewGroup;
        BulletContainerView bulletContainerView;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS139S0110000_26(this, z, 0));
            return this;
        }
        String str2 = this.LJFF;
        if (str2 != null && str2.length() != 0 && 0 == 0 && (str = this.LJI) != null && str.length() != 0 && (weakReference = this.LIZIZ) != null && weakReference.get() != null && (weakReference2 = this.LIZJ) != null && weakReference2.get() != null && (weakReference3 = this.LIZIZ) != null && (context = weakReference3.get()) != 0) {
            if (this.LIZ != null) {
                WeakReference<ViewGroup> weakReference4 = this.LIZJ;
                if (weakReference4 != null && (viewGroup3 = weakReference4.get()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, this.LIZ);
                }
                BulletContainerView bulletContainerView2 = this.LIZ;
                if (bulletContainerView2 != null) {
                    bulletContainerView2.release();
                }
            }
            this.LIZ = new BulletContainerView(context, null, 0);
            int iLIZIZ = this.LJII;
            if (iLIZIZ > 0) {
                iLIZIZ = DimensUtilKt.LIZIZ(Integer.valueOf(iLIZIZ));
            }
            int iLIZIZ2 = this.LJIIIIZZ;
            if (iLIZIZ2 > 0) {
                iLIZIZ2 = DimensUtilKt.LIZIZ(Integer.valueOf(iLIZIZ2));
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLIZIZ, iLIZIZ2);
            layoutParams.topMargin = DimensUtilKt.LIZIZ(Integer.valueOf(this.LJIIJJI));
            layoutParams.bottomMargin = DimensUtilKt.LIZIZ(Integer.valueOf(this.LJIIL));
            layoutParams.leftMargin = DimensUtilKt.LIZIZ(Integer.valueOf(this.LJIIIZ));
            layoutParams.rightMargin = DimensUtilKt.LIZIZ(Integer.valueOf(this.LJIIJ));
            String str3 = this.LJIILIIL;
            if (!Intrinsics.areEqual(str3, "left") && Intrinsics.areEqual(str3, "right")) {
                i = 8388613;
            } else {
                i = 8388611;
            }
            layoutParams.gravity = i | 80;
            if (z) {
                WeakReference<ViewGroup> weakReference5 = this.LIZJ;
                if (weakReference5 != null && (viewGroup2 = weakReference5.get()) != null) {
                    viewGroup2.addView(this.LIZ, 0, layoutParams);
                }
            } else {
                WeakReference<ViewGroup> weakReference6 = this.LIZJ;
                if (weakReference6 != null && (viewGroup = weakReference6.get()) != null) {
                    viewGroup.addView(this.LIZ, layoutParams);
                }
            }
            if ((context instanceof Activity) && (context instanceof LifecycleOwner) && (bulletContainerView = this.LIZ) != null) {
                C1541590q6s c1541590q6s = new C1541590q6s((Activity) context);
                c1541590q6s.LJFF((LifecycleOwner) context);
                bulletContainerView.setActivityWrapper(c1541590q6s);
            }
            Uri uri = Uri.parse(this.LJI);
            BulletContainerView bulletContainerView3 = this.LIZ;
            if (bulletContainerView3 != null) {
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ != null) {
                    Intrinsics.checkNotNull(uri);
                    Uri uriLJIIIIZZ = iSearchBusinessServiceLIZIZ.LJIIIIZZ(uri, uri.getQueryParameter("dynamic"));
                    if (uriLJIIIIZZ != null) {
                        uri = uriLJIIIIZZ;
                    }
                }
                Intrinsics.checkNotNull(uri);
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                contextProviderFactory.registerHolder(InterfaceC373400Edj.class, new InterfaceC373400Edj() { // from class: X.0T6N
                    @Override // X.InterfaceC373400Edj
                    public final Map<String, Object> OD() throws JSONException {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator<String> itKeys = this.a.LJIILJJIL.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object obj = this.a.LJIILJJIL.get(next);
                            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                            linkedHashMap.put(next, obj);
                        }
                        return linkedHashMap;
                    }
                });
                contextProviderFactory.registerHolder(InterfaceC893040Ytv.class, new InterfaceC893040Ytv() { // from class: X.0cSv
                    @Override // X.InterfaceC893040Ytv
                    public final void LJIL(Class<?> bridge, JSONObject param) {
                        Intrinsics.checkNotNullParameter(bridge, "bridge");
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // X.InterfaceC893040Ytv
                    public final JSONObject LJJII(Class<?> cls, JSONObject jSONObject) {
                        C892770YtU.LIZ(cls, jSONObject);
                        return null;
                    }
                });
                LynxInitDataWrapper lynxInitDataWrapperFromString = LynxInitDataWrapper.Companion.fromString("");
                Iterator<String> itKeys = this.LJIILL.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    lynxInitDataWrapperFromString.put(next, this.LJIILL.get(next));
                }
                contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapperFromString);
                bulletContainerView3.loadUri(uri, null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.0gpu
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onLoadUriSuccess(uri2, iKitViewService);
                        ISearchBusinessService.LIZ.getClass();
                        ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
                        if (iSearchBusinessServiceLIZIZ2 != null) {
                            iSearchBusinessServiceLIZIZ2.LJJIIJ(uri2);
                        }
                    }
                });
            }
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService
    public final MarketingLynxService addGlobalProps(String key, Object obj) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null && (jSONObject = this.LJIILJJIL) != null) {
            jSONObject.putOpt(key, obj);
        }
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingLynxService
    public final MarketingLynxServiceImpl LIZIZ(Context context, ViewGroup viewGroup, PushTimeLynxFeedOutData pushTimeLynxFeedOutData, boolean z) throws JSONException {
        int iIntValue;
        int iIntValue2;
        String alignmentMode;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        Integer rightMargin;
        Integer leftMargin;
        Integer bottomMargin;
        Integer topMargin;
        Integer height;
        Integer width;
        if (context != null && viewGroup != null && pushTimeLynxFeedOutData != null) {
            this.LIZIZ = new WeakReference<>(context);
            this.LIZJ = new WeakReference<>(viewGroup);
            String rawData = pushTimeLynxFeedOutData.getRawData();
            String schema = pushTimeLynxFeedOutData.getSchema();
            String type = pushTimeLynxFeedOutData.getType();
            int iIntValue6 = 0;
            if (rawData != null && rawData.length() != 0 && schema != null && schema.length() != 0 && !IMExtensionsKt.isNonNullOrEmpty(this.LJFF)) {
                this.LJI = schema;
                this.LJFF = type;
                Integer lifeCycleStrategy = pushTimeLynxFeedOutData.getLifeCycleStrategy();
                if (lifeCycleStrategy != null) {
                    iIntValue = lifeCycleStrategy.intValue();
                } else {
                    iIntValue = 2;
                }
                this.LIZLLL = iIntValue;
                this.LJ = pushTimeLynxFeedOutData.getNoShow();
                PushTimeLayoutData layout = pushTimeLynxFeedOutData.getLayout();
                int iIntValue7 = -2;
                if (layout != null && (width = layout.getWidth()) != null) {
                    iIntValue2 = width.intValue();
                } else {
                    iIntValue2 = -2;
                }
                this.LJII = iIntValue2;
                if (layout != null && (height = layout.getHeight()) != null) {
                    iIntValue7 = height.intValue();
                }
                this.LJIIIIZZ = iIntValue7;
                if (z) {
                    if (layout != null && (topMargin = layout.getTopMargin()) != null) {
                        iIntValue3 = topMargin.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    this.LJIIJJI = iIntValue3;
                    if (layout != null && (bottomMargin = layout.getBottomMargin()) != null) {
                        iIntValue4 = bottomMargin.intValue();
                    } else {
                        iIntValue4 = 0;
                    }
                    this.LJIIL = iIntValue4;
                    if (layout != null && (leftMargin = layout.getLeftMargin()) != null) {
                        iIntValue5 = leftMargin.intValue();
                    } else {
                        iIntValue5 = 0;
                    }
                    this.LJIIIZ = iIntValue5;
                    if (layout != null && (rightMargin = layout.getRightMargin()) != null) {
                        iIntValue6 = rightMargin.intValue();
                    }
                    this.LJIIJ = iIntValue6;
                } else {
                    this.LJIIJJI = 0;
                    this.LJIIL = 0;
                    this.LJIIIZ = 0;
                    this.LJIIJ = 0;
                }
                if (layout == null || (alignmentMode = layout.getAlignmentMode()) == null) {
                    alignmentMode = "left";
                }
                this.LJIILIIL = alignmentMode;
                this.LJIILL.putOpt("schema", schema);
                this.LJIILL.putOpt("raw_data", rawData);
            }
        }
        return this;
    }
}
