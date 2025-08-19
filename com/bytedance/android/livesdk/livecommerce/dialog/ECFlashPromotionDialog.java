package com.bytedance.android.livesdk.livecommerce.dialog;

import X.C1800306uc;
import X.C332590Cu6;
import X.InterfaceC623490OQu;
import X.InterfaceC623500OQv;
import Y.ACListenerS51S0100000_14;
import android.R;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import com.bytedance.android.ec.core.utils.EComTargetImageLoadListener;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.livesdk.livecommerce.dialog.ECFlashPromotionDialog;
import com.bytedance.android.livesdk.livecommerce.utils.LiveBstReport;
import com.bytedance.android.livesdk.livecommerce.view.ECPriceView;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public class ECFlashPromotionDialog extends AppCompatDialog {
    public Disposable aboveBadgeDispose;
    public View dialogView;
    public Disposable leftBadgeDispose;
    public TextView mBuyTextView;
    public ImageView mCloseImageView;
    public InterfaceC623490OQu mCloseListener;
    public ECUIPromotion mECUIPromotion;
    public ECNetImageView mFlashImageView;
    public InterfaceC623500OQv mGoBuyListener;
    public TextView mPromotionBadge;
    public TextView mPromotionCountTextView;
    public ECNetImageView mPromotionImageView;
    public ECPriceView mPromotionPriceView;
    public TextView mPromotionTitleTextView;

    public static /* synthetic */ Map LIZ(Map map) {
        lambda$bindNewBst$0(map);
        return map;
    }

    private int getPicRadius() {
        return 2;
    }

    public static /* synthetic */ Map lambda$bindNewBst$0(Map map) {
        return map;
    }

    public View getBuyTextView() {
        return this.mBuyTextView;
    }

    public View getDialogView() {
        return this.dialogView;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.aboveBadgeDispose;
        if (disposable != null && !disposable.isDisposed()) {
            this.aboveBadgeDispose.dispose();
        }
        Disposable disposable2 = this.leftBadgeDispose;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.leftBadgeDispose.dispose();
        }
    }

    public void setCloseListener(InterfaceC623490OQu interfaceC623490OQu) {
        this.mCloseListener = interfaceC623490OQu;
    }

    public void setGoBuyListener(InterfaceC623500OQv interfaceC623500OQv) {
        this.mGoBuyListener = interfaceC623500OQv;
    }

    public ECFlashPromotionDialog(Context context) {
        super(context);
        init(context);
    }

    private void setDialogWidth(Context context) {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -2;
            attributes.height = -2;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }

    private void init(Context context) {
        View viewInflate = View.inflate(context, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0dc6, null);
        this.dialogView = viewInflate;
        setContentView(viewInflate);
        this.mPromotionBadge = (TextView) findViewById(com.ss.android.ugc.aweme.R.id._21g_res_0x7f0abc60);
        this.mPromotionImageView = (ECNetImageView) findViewById(com.ss.android.ugc.aweme.R.id.nd0);
        this.mFlashImageView = (ECNetImageView) findViewById(com.ss.android.ugc.aweme.R.id.m2s);
        this.mPromotionTitleTextView = (TextView) findViewById(com.ss.android.ugc.aweme.R.id._21l_res_0x7f0abc65);
        this.mPromotionPriceView = (ECPriceView) findViewById(com.ss.android.ugc.aweme.R.id.hea);
        this.mPromotionCountTextView = (TextView) findViewById(com.ss.android.ugc.aweme.R.id._21h_res_0x7f0abc61);
        this.mBuyTextView = (TextView) findViewById(com.ss.android.ugc.aweme.R.id._2cj_res_0x7f0ab870);
        this.mCloseImageView = (ImageView) findViewById(com.ss.android.ugc.aweme.R.id.iv_close);
        setCanceledOnTouchOutside(false);
        ImageView imageView = this.mCloseImageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS51S0100000_14(this, 5));
        }
        TextView textView = this.mBuyTextView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS51S0100000_14(this, 6));
        }
        setDialogWidth(context);
    }

    public void setData(ECUIPromotion eCUIPromotion) {
        this.mECUIPromotion = eCUIPromotion;
        if (eCUIPromotion == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (this.mECUIPromotion.getRitTag() != null) {
            List<ECRitTag> list = this.mECUIPromotion.getRitTag().get("live_room_product_title_before");
            if (list != null && !list.isEmpty() && list.get(0).getTextIcon() != null) {
                arrayList2.add(list.get(0).getTextIcon());
            }
            List<ECRitTag> list2 = this.mECUIPromotion.getRitTag().get("live_room_pop_usertargetflash");
            if (list2 != null && !list2.isEmpty() && list2.get(0).getTextIcon() != null) {
                arrayList.add(list2.get(0).getTextIcon());
            }
            if (!arrayList.isEmpty()) {
                this.mPromotionBadge.setVisibility(0);
                this.aboveBadgeDispose = C332590Cu6.LIZ(arrayList, " ", 0.0f, ((ECUrlModel) arrayList.get(0)).getHeight(), this.mPromotionBadge, false);
            }
            if (!arrayList2.isEmpty()) {
                this.leftBadgeDispose = C332590Cu6.LIZ(arrayList2, eCUIPromotion.title, 4.0f, ((ECUrlModel) arrayList2.get(0)).getHeight(), this.mPromotionTitleTextView, false);
            } else {
                this.mPromotionTitleTextView.setText(eCUIPromotion.title);
            }
        } else {
            this.mPromotionTitleTextView.setText(eCUIPromotion.title);
        }
        this.mPromotionPriceView.setPriceText(eCUIPromotion.mo263getPrice());
        this.mPromotionCountTextView.setText(PluginResourcesKt.string(getContext(), com.ss.android.ugc.aweme.R.string.__res_0x7f112940, Long.valueOf(eCUIPromotion.stockNum)));
        this.mBuyTextView.setText(eCUIPromotion.buttonLabel);
        ECLiveImageUtils.loadPromotionSmallImage(this.mPromotionImageView, eCUIPromotion.getImageUrl(), getPicRadius(), getPicRadius(), 0, 0, com.ss.android.ugc.aweme.R.drawable.__res_0x7f081a38, null);
        ECLiveImageUtils.ECNetImageInfo eCNetImageInfo = new ECLiveImageUtils.ECNetImageInfo();
        eCNetImageInfo.autoPlayAnimations = true;
        eCNetImageInfo.url = eCUIPromotion.flashIcon;
        eCNetImageInfo.height = C1800306uc.LIZ(16.0f);
        eCNetImageInfo.width = -2;
        eCNetImageInfo.disablePlaceholder = true;
        eCNetImageInfo.disableFade = true;
        ECLiveImageUtils.bindImageToTargetSize(this.mFlashImageView, eCNetImageInfo, (EComTargetImageLoadListener) null);
    }

    public ECFlashPromotionDialog(Context context, int i) {
        super(context, i);
        init(context);
    }

    public void bindNewBst(ECUIPromotion eCUIPromotion, final Map<String, String> map) {
        BstItemBuilder bstItemBuilder = new BstItemBuilder(this.dialogView);
        bstItemBuilder.setBtm("c29961.d60805");
        bstItemBuilder.setEvent("livesdk_show_product");
        bstItemBuilder.setRuleKey("live_shopping");
        bstItemBuilder.setUniqueKey(eCUIPromotion);
        bstItemBuilder.setReporter(new LiveBstReport(new Function0() { // from class: X.0OQq
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Map map2 = map;
                ECFlashPromotionDialog.LIZ(map2);
                return map2;
            }
        }, null));
        BstSDK.INSTANCE.autoShowTrack(BtmUtilsKt.LJII(bstItemBuilder));
    }
}
