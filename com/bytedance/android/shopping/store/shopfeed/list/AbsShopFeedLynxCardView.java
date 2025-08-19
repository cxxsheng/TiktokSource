package com.bytedance.android.shopping.store.shopfeed.list;

import X.C0XNL;
import X.C620302Ni;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.ECLynxUpdateParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class AbsShopFeedLynxCardView extends FrameLayout {
    public ImageView a;
    public FrameLayout b;
    public Function1<? super Integer, Unit> c;
    public ECLynxCard d;

    public Map LIZIZ(ShopFeedItemCard card, String passThroughParams, boolean z) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(passThroughParams, "passThroughParams");
        return null;
    }

    public final ImageView getLoadingImageView() {
        return this.a;
    }

    public final FrameLayout getLynxContainer() {
        return this.b;
    }

    public final Function1<Integer, Unit> getOnLoadLynxSuccessCallback() {
        return this.c;
    }

    public final void setLoadingImageView(ImageView imageView) {
        this.a = imageView;
    }

    public final void setLynxContainer(FrameLayout frameLayout) {
        this.b = frameLayout;
    }

    public final void setOnLoadLynxSuccessCallback(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.c = function1;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.shopfeed.lis.AbsShopFeedLynxCardView", "com_bytedance_android_shopping_store_shopfeed_list_AbsShopFeedLynxCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(String event, JSONObject params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("AbsShopFeedLynxCardView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("item: ");
        sb.append(hashCode());
        sb.append(", sendJsEvent, event: ");
        sb.append(event);
        sb.append(", params: ");
        sb.append(params);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        ECLynxCard eCLynxCard = this.d;
        if (eCLynxCard != null) {
            eCLynxCard.sendEventByJSON(event, params);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsShopFeedLynxCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = AFLambdaS365S0000000_12.get$arr$(65);
    }

    public final void LIZ(ShopFeedItemCard card, String passThroughParams, final int i, boolean z) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(passThroughParams, "passThroughParams");
        FrameLayout frameLayout = this.b;
        if (frameLayout == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String itemId = card.getItemId();
        String str = "";
        if (itemId == null) {
            itemId = "";
        }
        linkedHashMap.put("item_id", itemId);
        linkedHashMap.put("card_index", Integer.valueOf(i));
        String lynxCardData = card.getLynxCardData();
        if (lynxCardData == null) {
            lynxCardData = "";
        }
        linkedHashMap.put("lynx_item_data", lynxCardData);
        linkedHashMap.put("is_current_show", Boolean.valueOf(z));
        linkedHashMap.put("pass_through_params", passThroughParams);
        Map mapLIZIZ = LIZIZ(card, passThroughParams, z);
        if (mapLIZIZ != null) {
            String strLIZIZ = C620302Ni.LIZIZ(mapLIZIZ);
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            linkedHashMap.put(MiPushMessage.KEY_EXTRA, strLIZIZ);
        }
        ECLynxCard eCLynxCard = this.d;
        if (eCLynxCard != null) {
            IECLynxCard.DefaultImpls.updateData$default(eCLynxCard, ECLynxUpdateParam.Companion.fromMap(linkedHashMap), false, 2, null);
            return;
        }
        this.d = new ECLynxCard();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String lynxCardSchema = card.getLynxCardSchema();
        if (lynxCardSchema != null) {
            str = lynxCardSchema;
        }
        ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, str, frameLayout);
        builder.ecLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        builder.initData(C620302Ni.LIZIZ(linkedHashMap));
        builder.lifecycle(new IECLynxCardLifeCycle() { // from class: X.0NK0
            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onRealSuccess() {
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onDestroy() {
                IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onFirstScreen() {
                IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadStart() {
                IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onRuntimeReady() {
                IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadSuccess() {
                ImageView loadingImageView = this.a.getLoadingImageView();
                if (loadingImageView != null) {
                    loadingImageView.setVisibility(8);
                }
                this.a.getOnLoadLynxSuccessCallback().invoke(Integer.valueOf(i));
                ECLogService.INSTANCE.tag("AbsShopFeedLynxCardView").d("bindData onLoadSuccess");
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void createViewDuration(long j) {
                IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onCreateKitViewEnd(long j) {
                IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onPreCreateView(boolean z2) {
                IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z2);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onReceivedError(LynxServiceError lynxServiceError) {
                IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTimingSetup(Map<String, ? extends Object> map) {
                IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void useCache(String str2) {
                IECLynxCardLifeCycle.DefaultImpls.useCache(this, str2);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTransDataTime(long j, long j2) {
                IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str2) {
                Intrinsics.checkNotNullParameter(type, "type");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("AbsShopFeedLynxCardView");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bindData onLoadFailed errType: ");
                sb.append(type);
                sb.append(", errorCode: ");
                sb.append(num);
                sb.append(" errMsg: ");
                sb.append(str2);
                eCLoggerTag.d(StringBuilderCache.release(sb));
            }
        });
        ECLynxLoadParam eCLynxLoadParamBuild = builder.build();
        ECLynxCard eCLynxCard2 = this.d;
        if (eCLynxCard2 == null) {
            return;
        }
        eCLynxCard2.load(eCLynxLoadParamBuild);
    }
}
