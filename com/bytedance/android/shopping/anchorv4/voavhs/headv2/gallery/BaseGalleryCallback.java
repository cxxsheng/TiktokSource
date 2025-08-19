package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery;

import X.C326080Cjb;
import X.C330320CqR;
import X.C330730Cr6;
import X.C332170CtQ;
import X.InterfaceC327460Clp;
import X.InterfaceC327940Cmb;
import X.InterfaceC330420Cqb;
import X.InterfaceC332230CtW;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.nav.ShareComponent;
import com.bytedance.android.shopping.anchorv4.nav.ShareMeta;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsMeta;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public class BaseGalleryCallback implements InterfaceC332230CtW {
    public final AnchorV4VM LIZ;
    public final GalleryFromType LIZIZ;

    @Override // X.InterfaceC332230CtW
    public Rect LIZ(C332170CtQ c332170CtQ) {
        return null;
    }

    @Override // X.InterfaceC332230CtW
    public void LJIIIIZZ(C332170CtQ c332170CtQ, C330730Cr6 c330730Cr6) {
    }

    @Override // X.InterfaceC332230CtW
    public void LJIIIZ(int i, C332170CtQ c332170CtQ, boolean z) {
    }

    @Override // X.InterfaceC332230CtW
    public final AnchorV4VM getAnchorV4VM() {
        return this.LIZ;
    }

    @Override // X.InterfaceC332230CtW
    public final GalleryFromType getFromType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC332230CtW
    public final String LIZJ() {
        String[] selectSkuKeys;
        SkuRestoreState skuRestoreState = this.LIZ.k;
        if (skuRestoreState != null && (selectSkuKeys = skuRestoreState.getSelectSkuKeys()) != null) {
            return (String) ArraysKt___ArraysKt.firstOrNull(selectSkuKeys);
        }
        return null;
    }

    @Override // X.InterfaceC332230CtW
    public final GalleryVO LIZLLL() {
        return (GalleryVO) this.LIZ.xl1(AFLambdaS359S0000000_7.get$arr$(133));
    }

    @Override // X.InterfaceC332230CtW
    public final ActionContext LJI() {
        C326080Cjb c326080CjbG5;
        SlcContext slcContext;
        InterfaceC330420Cqb interfaceC330420CqbMl1 = this.LIZ.ml1();
        if (interfaceC330420CqbMl1 != null && (c326080CjbG5 = interfaceC330420CqbMl1.G5()) != null && (slcContext = c326080CjbG5.LIZJ) != null) {
            return slcContext.getActionContext();
        }
        return null;
    }

    @Override // X.InterfaceC332230CtW
    public final boolean LJ() {
        TopRightControlsMeta topRightControlsMeta;
        AnchorV4VM anchorV4VM = this.LIZ;
        InterfaceC327940Cmb interfaceC327940Cmb = anchorV4VM.P1;
        if (interfaceC327940Cmb != null) {
            if (interfaceC327940Cmb.LJ()) {
                return true;
            }
            return false;
        }
        TopRightControlsVO topRightControlsVO = anchorV4VM.I;
        if (topRightControlsVO != null && (topRightControlsMeta = topRightControlsVO.getTopRightControlsMeta()) != null && topRightControlsMeta.getShareMeta() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC332230CtW
    public final void LJII(boolean z) {
        C330320CqR c330320CqRXx;
        InterfaceC330420Cqb interfaceC330420CqbMl1 = this.LIZ.ml1();
        if (interfaceC330420CqbMl1 != null && (c330320CqRXx = interfaceC330420CqbMl1.xx()) != null) {
            c330320CqRXx.LIZLLL = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC332230CtW
    public final void LIZIZ(View view) throws JSONException {
        ShareMeta shareMeta;
        TopRightControlsMeta topRightControlsMeta;
        Intrinsics.checkNotNullParameter(view, "view");
        AnchorV4VM anchorV4VM = this.LIZ;
        InterfaceC327940Cmb interfaceC327940Cmb = anchorV4VM.P1;
        if (interfaceC327940Cmb != null) {
            interfaceC327940Cmb.LJI(view);
            return;
        }
        TopRightControlsVO topRightControlsVO = anchorV4VM.I;
        String productId = null;
        if (topRightControlsVO != null && (topRightControlsMeta = topRightControlsVO.getTopRightControlsMeta()) != null && (shareMeta = topRightControlsMeta.getShareMeta()) != null) {
            shareMeta.fillCommonMeta(this.LIZ.bl1());
        } else {
            shareMeta = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        if (shareMeta != null) {
            productId = shareMeta.getProductId();
        }
        sb.append(productId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        if (shareMeta == null) {
            return;
        }
        ShareMeta shareMetaCopy = shareMeta.copy(shareMeta.productId, shareMeta.promotionId, shareMeta.itemId, shareMeta.authorId, shareMeta.secAuthorId, shareMeta.promotionSource, shareMeta.shopId, shareMeta.liveRoomId, shareMeta.followStatus, shareMeta.sourcePage, shareMeta.enterMethod, shareMeta.sourceMethod, shareMeta.carrierSource, shareMeta.adLogExtra, shareMeta.isLuban, shareMeta.marketChannel, shareMeta.requestAdditions, shareMeta.productMinPrice, shareMeta.channelId, shareMeta.channelType, shareMeta.title, shareMeta.shareTemplate, shareMeta.firstImage, shareMeta.visitorCount, shareMeta.metaParamWithoutSceneId, shareMeta.millionDiscount, shareMeta.detailUrlWithoutSceneId, shareMeta.shareButtonAnimation, shareMeta.ngroupBuyToken, shareMeta.displayShareTouchPoint, shareMeta.sharePanelSchema, strRelease, "product_detail", shareMeta.ecomSceneId);
        if (shareMetaCopy == null) {
            return;
        }
        new ShareComponent(this.LIZ, view, shareMetaCopy, "gallery", (IDisposableScope) null, (InterfaceC327460Clp) (0 == true ? 1 : 0), 64).LIZ();
    }

    public BaseGalleryCallback(AnchorV4VM anchorV4VM, GalleryFromType fromType) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        this.LIZ = anchorV4VM;
        this.LIZIZ = fromType;
    }

    @Override // X.InterfaceC332230CtW
    public final boolean LJFF(Boolean bool, boolean z) {
        C330320CqR c330320CqRXx;
        InterfaceC330420Cqb interfaceC330420CqbMl1 = this.LIZ.ml1();
        if (interfaceC330420CqbMl1 != null && (c330320CqRXx = interfaceC330420CqbMl1.xx()) != null && c330320CqRXx.LJ(bool, z)) {
            return true;
        }
        return false;
    }
}
