package kotlin.jvm.internal;

import X.C2219181Bmb;
import X.C2222501Brx;
import X.C2222511Bry;
import X.C2222901Bsb;
import X.C2222911Bsc;
import X.C2222921Bsd;
import X.C2223141Bsz;
import X.C2226341By9;
import X.C2226461ByL;
import X.C2226471ByM;
import X.C2226501ByP;
import X.C2226531ByS;
import X.C2226541ByT;
import X.C2226751Byo;
import X.InterfaceC2222531Bs0;
import Y.AComparatorS78S0000000_25;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.lynx.OneBullet;
import com.bytedance.bdp.app.miniapp.lynx.view.CardView;
import com.bytedance.bdp.app.miniapp.reader.ReaderEventListener;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.app.miniapp.reader.ui.page.v2.content.ChapterContentReaderPage;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.tt.miniapp.lynx.BulletLocation;
import com.tt.miniapp.lynx.IBulletLifecycleListener;
import com.tt.miniapp.modal.DialogV2;
import com.tt.miniapp.modal.ModalDialogV2;
import com.tt.miniapp.modal.ModelAndActionSheetStack;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.reader.model.custom_view.general.GeneralElement;
import com.tt.miniapp.reader.model.custom_view.page.ChapterRepeatPageElement;
import com.tt.miniapp.reader.model.custom_view.page.GlobalRepeatPageElement;
import com.tt.miniapp.reader.model.custom_view.page.PageElement;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS164S0400000_47 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0400000_47(C2226751Byo c2226751Byo, C2226471ByM c2226471ByM, BulletContext bulletContext, C2226461ByL c2226461ByL, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2226751Byo;
        this.l1 = c2226471ByM;
        this.l3 = bulletContext;
        this.l2 = c2226461ByL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0400000_47(PageFactory pageFactory, C2222501Brx c2222501Brx, C2222511Bry c2222511Bry, Context context, int i) {
        super(0);
        this.$t = i;
        this.l3 = pageFactory;
        this.l0 = c2222501Brx;
        this.l1 = c2222511Bry;
        this.l2 = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS164S0400000_47 aLambdaS164S0400000_47) {
        C2219181Bmb.LJ((Context) aLambdaS164S0400000_47.l1, (IAwemeCert.FaceLivenessParams) aLambdaS164S0400000_47.l3, (IAwemeCert.FaceLiveProxyCallback) aLambdaS164S0400000_47.l0, (IAwemeCert.IFaceDetectViewDelegate) aLambdaS164S0400000_47.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS164S0400000_47 aLambdaS164S0400000_47) {
        CardView cardView = (CardView) aLambdaS164S0400000_47.l0;
        Uri uri = Uri.parse(((C2226541ByT) aLambdaS164S0400000_47.l3).LIZIZ.LJFF);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(\n                 …ema\n                    )");
        cardView.loadUri(uri, null, (BulletContext) aLambdaS164S0400000_47.l1, null, (IBulletLifeCycle) aLambdaS164S0400000_47.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS164S0400000_47 aLambdaS164S0400000_47) {
        CardView cardView = (CardView) aLambdaS164S0400000_47.l1;
        Uri uri = Uri.parse(((C2226501ByP) aLambdaS164S0400000_47.l0).LJFF);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(bdpBulletContext.schema)");
        cardView.loadUri(uri, null, (BulletContext) aLambdaS164S0400000_47.l2, null, (C2226531ByS) aLambdaS164S0400000_47.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS164S0400000_47 aLambdaS164S0400000_47) {
        ChapterContentReaderPage chapterContentReaderPage = (ChapterContentReaderPage) aLambdaS164S0400000_47.l1;
        GeneralElement generalElement = (GeneralElement) aLambdaS164S0400000_47.l2;
        chapterContentReaderPage.LJIJI(generalElement, (View) aLambdaS164S0400000_47.l3, ((C2222921Bsd) aLambdaS164S0400000_47.l0).LIZIZ, generalElement.getPaddingLeft(), ((GeneralElement) aLambdaS164S0400000_47.l2).getPaddingRight());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS164S0400000_47 aLambdaS164S0400000_47) {
        ChapterContentReaderPage chapterContentReaderPage = (ChapterContentReaderPage) aLambdaS164S0400000_47.l1;
        GeneralElement generalElement = (GeneralElement) aLambdaS164S0400000_47.l2;
        chapterContentReaderPage.LJIJI(generalElement, (View) aLambdaS164S0400000_47.l3, ((C2222921Bsd) aLambdaS164S0400000_47.l0).LIZIZ, generalElement.getPaddingLeft(), ((GeneralElement) aLambdaS164S0400000_47.l2).getPaddingRight());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS164S0400000_47 aLambdaS164S0400000_47) {
        C2226751Byo c2226751Byo = (C2226751Byo) aLambdaS164S0400000_47.l0;
        Uri uri = Uri.parse(((C2226471ByM) aLambdaS164S0400000_47.l1).LJ);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(bulletContext.schema)");
        c2226751Byo.loadUri(uri, null, (BulletContext) aLambdaS164S0400000_47.l3, null, (C2226461ByL) aLambdaS164S0400000_47.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS164S0400000_47 aLambdaS164S0400000_47) throws JSONException {
        boolean z = OneBullet.LIZ;
        OneBullet.LJ("ma_publish_to_tma_event", (JsEventSubscriber) aLambdaS164S0400000_47.l3, ((C2226501ByP) aLambdaS164S0400000_47.l1).LIZ);
        OneBullet.LJ("ma_publish_to_client_event", (JsEventSubscriber) aLambdaS164S0400000_47.l3, ((C2226501ByP) aLambdaS164S0400000_47.l1).LIZ);
        IBulletLifecycleListener iBulletLifecycleListener = (IBulletLifecycleListener) aLambdaS164S0400000_47.l2;
        if (iBulletLifecycleListener != null) {
            iBulletLifecycleListener.onOpen();
        }
        C2226341By9.LJ(C2226341By9.LIZ, ((C2226501ByP) aLambdaS164S0400000_47.l1).LIZIZ, null, "onOpen", 6);
        C2226341By9.LJFF((BdpAppContext) aLambdaS164S0400000_47.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS164S0400000_47 aLambdaS164S0400000_47) {
        ViewGroup viewGroup = ((C2226501ByP) aLambdaS164S0400000_47.l0).LJIILIIL;
        if (viewGroup instanceof AppbrandSinglePage) {
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type com.tt.miniapp.page.AppbrandSinglePage");
            ((AppbrandSinglePage) viewGroup).addBulletContainers((CardView) aLambdaS164S0400000_47.l1, (BulletLocation) aLambdaS164S0400000_47.l3);
            ((C2226501ByP) aLambdaS164S0400000_47.l0).LJIILJJIL = true;
        } else if (viewGroup instanceof AppbrandViewWindowRoot) {
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type com.tt.miniapp.page.AppbrandViewWindowRoot");
            ((AppbrandViewWindowRoot) viewGroup).addBulletContainers((CardView) aLambdaS164S0400000_47.l1, (BulletLocation) aLambdaS164S0400000_47.l3, (IBulletLifecycleListener) aLambdaS164S0400000_47.l2, ((C2226501ByP) aLambdaS164S0400000_47.l0).LJIIJ);
            ((C2226501ByP) aLambdaS164S0400000_47.l0).LJIILJJIL = true;
        } else {
            IBulletLifecycleListener iBulletLifecycleListener = (IBulletLifecycleListener) aLambdaS164S0400000_47.l2;
            if (iBulletLifecycleListener != null) {
                iBulletLifecycleListener.onLoadFailed("unbelivable");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS164S0400000_47 aLambdaS164S0400000_47) {
        PageFactory pageFactory = (PageFactory) aLambdaS164S0400000_47.l3;
        String str = ((C2222501Brx) aLambdaS164S0400000_47.l0).LIZ.LIZ;
        int i = ((C2222511Bry) aLambdaS164S0400000_47.l1).LJ;
        C2222911Bsc c2222911BscLJIILJJIL = pageFactory.LJIILJJIL(i, 2, pageFactory.LJIILL(str), pageFactory.LJIILLIIL(i, str), str);
        if (c2222911BscLJIILJJIL != null) {
            List<PageElement> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(((PageFactory) aLambdaS164S0400000_47.l3).LJIIJJI), new AComparatorS78S0000000_25(20));
            PageFactory pageFactory2 = (PageFactory) aLambdaS164S0400000_47.l3;
            Context context = (Context) aLambdaS164S0400000_47.l2;
            C2222501Brx c2222501Brx = (C2222501Brx) aLambdaS164S0400000_47.l0;
            for (PageElement pageElement : listSortedWith) {
                if ((pageElement instanceof GlobalRepeatPageElement) && C2222901Bsb.LIZIZ((GlobalRepeatPageElement) pageElement, c2222911BscLJIILJJIL.LIZLLL, c2222911BscLJIILJJIL.LIZ, c2222911BscLJIILJJIL.LIZIZ)) {
                    pageFactory2.LJIIJ(context, pageElement, c2222501Brx.LIZ.LIZ);
                } else if ((pageElement instanceof ChapterRepeatPageElement) && C2222901Bsb.LIZ((ChapterRepeatPageElement) pageElement, c2222911BscLJIILJJIL.LIZ, c2222911BscLJIILJJIL.LIZIZ)) {
                    pageFactory2.LJIIJ(context, pageElement, c2222501Brx.LIZ.LIZ);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS164S0400000_47 aLambdaS164S0400000_47) {
        PageFactory pageFactory = (PageFactory) aLambdaS164S0400000_47.l3;
        String str = ((C2222501Brx) aLambdaS164S0400000_47.l0).LIZ.LIZ;
        int i = ((C2222511Bry) aLambdaS164S0400000_47.l1).LJ;
        C2222911Bsc c2222911BscLJIIL = pageFactory.LJIIL(i, 2, pageFactory.LJIILL(str), pageFactory.LJIILLIIL(i, str), str);
        if (c2222911BscLJIIL != null) {
            List<PageElement> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(((PageFactory) aLambdaS164S0400000_47.l3).LJIIJJI), new AComparatorS78S0000000_25(21));
            PageFactory pageFactory2 = (PageFactory) aLambdaS164S0400000_47.l3;
            Context context = (Context) aLambdaS164S0400000_47.l2;
            C2222501Brx c2222501Brx = (C2222501Brx) aLambdaS164S0400000_47.l0;
            for (PageElement pageElement : listSortedWith) {
                if ((pageElement instanceof GlobalRepeatPageElement) && C2222901Bsb.LIZIZ((GlobalRepeatPageElement) pageElement, c2222911BscLJIIL.LIZLLL, c2222911BscLJIIL.LIZ, c2222911BscLJIIL.LIZIZ)) {
                    pageFactory2.LJIIJ(context, pageElement, c2222501Brx.LIZ.LIZ);
                } else if ((pageElement instanceof ChapterRepeatPageElement) && C2222901Bsb.LIZ((ChapterRepeatPageElement) pageElement, c2222911BscLJIIL.LIZ, c2222911BscLJIIL.LIZIZ)) {
                    pageFactory2.LJIIJ(context, pageElement, c2222501Brx.LIZ.LIZ);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v65, types: [T, com.tt.miniapp.modal.ModalDialogV2] */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS164S0400000_47 aLambdaS164S0400000_47) {
        FrameLayout dialogContainer = ((MiniAppViewService) ((BdpAppContext) aLambdaS164S0400000_47.l1).getService(MiniAppViewService.class)).getViewWindowRoot().getDialogContainer();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ModalDialogV2.Builder builder = ModalDialogV2.Builder.builder((Activity) aLambdaS164S0400000_47.l0, dialogContainer);
        builder.title(((BdpModalConfig) aLambdaS164S0400000_47.l3).title);
        builder.titleSize(((BdpModalConfig) aLambdaS164S0400000_47.l3).titleSize);
        builder.titleBold(((BdpModalConfig) aLambdaS164S0400000_47.l3).titleBold);
        builder.content(((BdpModalConfig) aLambdaS164S0400000_47.l3).content);
        builder.contentSize(((BdpModalConfig) aLambdaS164S0400000_47.l3).contentSize);
        builder.contentBold(((BdpModalConfig) aLambdaS164S0400000_47.l3).contentBold);
        Integer num = ((BdpModalConfig) aLambdaS164S0400000_47.l3).contentMaxLine;
        Intrinsics.checkNotNullExpressionValue(num, "modalConfig.contentMaxLine");
        builder.contentMaxLine(num.intValue());
        builder.confirmBold(((BdpModalConfig) aLambdaS164S0400000_47.l3).confirmBold);
        builder.showCancel(((BdpModalConfig) aLambdaS164S0400000_47.l3).showCancel);
        builder.cancelable(((BdpModalConfig) aLambdaS164S0400000_47.l3).cancelable);
        builder.negativeBtnText(((BdpModalConfig) aLambdaS164S0400000_47.l3).cancelText);
        builder.positiveBtnText(((BdpModalConfig) aLambdaS164S0400000_47.l3).confirmText);
        builder.negativeBtnTextColor(((BdpModalConfig) aLambdaS164S0400000_47.l3).cancelColor);
        builder.positiveBtnTextColor(((BdpModalConfig) aLambdaS164S0400000_47.l3).confirmColor);
        builder.editable(((BdpModalConfig) aLambdaS164S0400000_47.l3).editable);
        builder.placeholderText(((BdpModalConfig) aLambdaS164S0400000_47.l3).placeholderText);
        builder.imageSrc(((BdpModalConfig) aLambdaS164S0400000_47.l3).imageBitmap);
        builder.isFromSDK(((BdpModalConfig) aLambdaS164S0400000_47.l3).isFromSDK);
        final BdpShowModalCallback bdpShowModalCallback = (BdpShowModalCallback) aLambdaS164S0400000_47.l2;
        final BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS164S0400000_47.l1;
        builder.onNegativeBtnClickListener(new ModalDialogV2.OnNegativeBtnClickListener() { // from class: com.tt.miniapp.modal.ShowModalHelper$show$1$1
            @Override // com.tt.miniapp.modal.ModalDialogV2.OnNegativeBtnClickListener
            public final void onClick() {
                DialogV2 dialogV2 = objectRef.element;
                if (dialogV2 != null) {
                    ModelAndActionSheetStack modelAndActionSheetStackObtain = ModelAndActionSheetStack.Companion.obtain(bdpAppContext.getAppInfo().getAppId());
                    if (modelAndActionSheetStackObtain != null) {
                        modelAndActionSheetStackObtain.remove(dialogV2);
                    }
                }
                bdpShowModalCallback.onCancelClick();
            }
        });
        final BdpShowModalCallback bdpShowModalCallback2 = (BdpShowModalCallback) aLambdaS164S0400000_47.l2;
        final BdpAppContext bdpAppContext2 = (BdpAppContext) aLambdaS164S0400000_47.l1;
        builder.onPositiveBtnClickListener(new ModalDialogV2.OnPositiveBtnClickListener() { // from class: com.tt.miniapp.modal.ShowModalHelper$show$1$2
            @Override // com.tt.miniapp.modal.ModalDialogV2.OnPositiveBtnClickListener
            public void onClick() {
                DialogV2 dialogV2 = objectRef.element;
                if (dialogV2 != null) {
                    ModelAndActionSheetStack modelAndActionSheetStackObtain = ModelAndActionSheetStack.Companion.obtain(bdpAppContext2.getAppInfo().getAppId());
                    if (modelAndActionSheetStackObtain != null) {
                        modelAndActionSheetStackObtain.remove(dialogV2);
                    }
                }
                bdpShowModalCallback2.onConfirmClick();
            }

            @Override // com.tt.miniapp.modal.ModalDialogV2.OnPositiveBtnClickListener
            public void onClickWithContent(String str) {
                DialogV2 dialogV2 = objectRef.element;
                if (dialogV2 != null) {
                    ModelAndActionSheetStack modelAndActionSheetStackObtain = ModelAndActionSheetStack.Companion.obtain(bdpAppContext2.getAppInfo().getAppId());
                    if (modelAndActionSheetStackObtain != null) {
                        modelAndActionSheetStackObtain.remove(dialogV2);
                    }
                }
                bdpShowModalCallback2.onConfirmClickWithContent(str);
            }
        });
        objectRef.element = builder.build();
        ModelAndActionSheetStack modelAndActionSheetStackObtain = ModelAndActionSheetStack.Companion.obtain(((BdpAppContext) aLambdaS164S0400000_47.l1).getAppInfo().getAppId());
        if (modelAndActionSheetStackObtain != null) {
            modelAndActionSheetStackObtain.prepare((BdpAppContext) aLambdaS164S0400000_47.l1, dialogContainer, (DialogV2) objectRef.element);
        }
        ((DialogV2) objectRef.element).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS164S0400000_47 aLambdaS164S0400000_47) throws JSONException {
        Integer numValueOf;
        Integer numValueOf2;
        float f;
        float f2;
        ImageView imageView;
        Drawable drawable;
        ImageView imageView2;
        Drawable drawable2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Rect rect = new Rect();
        View volumeImageView = ((ChapterContentReaderPage) aLambdaS164S0400000_47.l3).getVolumeImageView();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if ((volumeImageView instanceof ImageView) && (imageView2 = (ImageView) volumeImageView) != null && (drawable2 = imageView2.getDrawable()) != null) {
            numValueOf = Integer.valueOf(drawable2.getIntrinsicWidth());
        } else {
            numValueOf = null;
        }
        View volumeImageView2 = ((ChapterContentReaderPage) aLambdaS164S0400000_47.l3).getVolumeImageView();
        if ((volumeImageView2 instanceof ImageView) && (imageView = (ImageView) volumeImageView2) != null && (drawable = imageView.getDrawable()) != null) {
            numValueOf2 = Integer.valueOf(drawable.getIntrinsicHeight());
        } else {
            numValueOf2 = null;
        }
        View volumeImageView3 = ((ChapterContentReaderPage) aLambdaS164S0400000_47.l3).getVolumeImageView();
        Intrinsics.checkNotNull(volumeImageView3);
        volumeImageView3.getGlobalVisibleRect(rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (numValueOf != null && numValueOf2 != null && iWidth > 0 && iHeight > 0) {
            C2223141Bsz c2223141Bsz = (C2223141Bsz) aLambdaS164S0400000_47.l1;
            Rect rect2 = new Rect(0, 0, (int) c2223141Bsz.LIZ, (int) c2223141Bsz.LIZIZ);
            if (rect.left < rect2.right && rect.right > rect2.left && rect.top < rect2.bottom && rect.bottom > rect2.top) {
                Rect rect3 = new Rect(0, 0, numValueOf.intValue(), numValueOf2.intValue());
                Rect rect4 = new Rect(0, 0, iWidth, iHeight);
                int iWidth2 = rect4.width();
                int iHeight2 = rect4.height();
                int iWidth3 = rect3.width();
                int iHeight3 = rect3.height();
                if (iWidth3 > iHeight3) {
                    f = iWidth2;
                    f2 = iWidth3;
                } else {
                    f = iHeight2;
                    f2 = iHeight3;
                }
                float f3 = f / f2;
                int i = (int) (iWidth3 * f3);
                int i2 = (int) (iHeight3 * f3);
                int i3 = ((rect4.left + rect4.right) - i) / 2;
                int i4 = ((rect4.top + rect4.bottom) - i2) / 2;
                Rect rect5 = new Rect(i3, i4, i + i3, i2 + i4);
                int iWidth4 = rect5.width();
                int iHeight4 = rect5.height();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sensitive_word_detect", false);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.pag.v2.con4.ChapterContentReaderPage$3$onSuccess$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
                ((InterfaceC2222531Bs0) aLambdaS164S0400000_47.l2).LIZ(ReaderEventListener.ViewType.Image, jCurrentTimeMillis, iWidth4, iHeight4, ((C2222501Brx) aLambdaS164S0400000_47.l0).LIZ.LJI, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0400000_47(ChapterContentReaderPage chapterContentReaderPage, GeneralElement generalElement, View view, C2222921Bsd c2222921Bsd, int i) {
        super(0);
        this.$t = i;
        this.l1 = chapterContentReaderPage;
        this.l2 = generalElement;
        this.l3 = view;
        this.l0 = c2222921Bsd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0400000_47(ChapterContentReaderPage chapterContentReaderPage, C2223141Bsz c2223141Bsz, InterfaceC2222531Bs0 interfaceC2222531Bs0, C2222501Brx c2222501Brx, int i) {
        super(0);
        this.$t = i;
        this.l3 = chapterContentReaderPage;
        this.l1 = c2223141Bsz;
        this.l2 = interfaceC2222531Bs0;
        this.l0 = c2222501Brx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0400000_47(CardView cardView, C2226501ByP c2226501ByP, BulletContext bulletContext, C2226531ByS c2226531ByS, int i) {
        super(0);
        this.$t = i;
        this.l1 = cardView;
        this.l0 = c2226501ByP;
        this.l2 = bulletContext;
        this.l3 = c2226531ByS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0400000_47(JsEventSubscriber jsEventSubscriber, C2226501ByP c2226501ByP, IBulletLifecycleListener iBulletLifecycleListener, BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l3 = jsEventSubscriber;
        this.l1 = c2226501ByP;
        this.l2 = iBulletLifecycleListener;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0400000_47(CardView cardView, C2226541ByT c2226541ByT, BulletContext bulletContext, IBulletLifeCycle iBulletLifeCycle, int i) {
        super(0);
        this.$t = i;
        this.l0 = cardView;
        this.l3 = c2226541ByT;
        this.l1 = bulletContext;
        this.l2 = iBulletLifeCycle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0400000_47(Context context, IAwemeCert.FaceLivenessParams faceLivenessParams, IAwemeCert.FaceLiveProxyCallback faceLiveProxyCallback, IAwemeCert.IFaceDetectViewDelegate iFaceDetectViewDelegate, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l3 = faceLivenessParams;
        this.l0 = faceLiveProxyCallback;
        this.l2 = iFaceDetectViewDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0400000_47(C2226501ByP c2226501ByP, CardView cardView, BulletLocation bulletLocation, IBulletLifecycleListener iBulletLifecycleListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2226501ByP;
        this.l1 = cardView;
        this.l3 = bulletLocation;
        this.l2 = iBulletLifecycleListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS164S0400000_47(BdpAppContext bdpAppContext, Activity activity, BdpModalConfig bdpModalConfig, BdpShowModalCallback bdpShowModalCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.l0 = activity;
        this.l3 = bdpModalConfig;
        this.l2 = bdpShowModalCallback;
    }
}
