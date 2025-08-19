package com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability;

import X.C326080Cjb;
import X.C330320CqR;
import X.C330410Cqa;
import X.C330460Cqf;
import X.C330570Cqq;
import X.C330960CrT;
import X.C331010CrY;
import X.C331230Cru;
import X.C332600Cu7;
import X.C336620D1l;
import X.C337620D5h;
import X.InterfaceC328350CnG;
import X.InterfaceC330310CqQ;
import X.InterfaceC330420Cqb;
import X.InterfaceC330860CrJ;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPreviewMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class HeadAbilityManager implements InterfaceC330420Cqb {
    public float A;
    public boolean B;
    public GalleryFragment C;
    public final Context a;
    public final View b;
    public AnchorV4VM c;
    public int d;
    public int e;
    public Integer f;
    public AnchorV4HeadV2VO g;
    public final C330460Cqf h;
    public final C330320CqR i;
    public final C326080Cjb j;
    public final C331230Cru k;
    public InterfaceC330310CqQ l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7067m;
    public View n;
    public RecyclerView o;
    public Integer p;
    public boolean q;
    public final Map<Integer, Boolean> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f7068t;
    public boolean u;
    public Boolean v;
    public final Lazy w;
    public final C330570Cqq x;
    public boolean y;
    public boolean z;

    @Override // X.InterfaceC330420Cqb
    public final void cV() {
        this.u = true;
    }

    @Override // X.InterfaceC330420Cqb
    public final void oe() {
        this.s = true;
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean FS() {
        return this.B;
    }

    @Override // X.InterfaceC330420Cqb
    public final C326080Cjb G5() {
        return this.j;
    }

    @Override // X.InterfaceC330420Cqb
    public final Map<Integer, Boolean> J9() {
        return this.r;
    }

    @Override // X.InterfaceC328280Cn9
    public final boolean LIZJ() {
        return this.f7067m;
    }

    @Override // X.InterfaceC328280Cn9
    public final View LJ() {
        return this.n;
    }

    @Override // X.InterfaceC328280Cn9
    public final View LJI() {
        return this.b;
    }

    @Override // X.InterfaceC330420Cqb
    public final InterfaceC330310CqQ LLLFZ() {
        return this.l;
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean LR() {
        return this.u;
    }

    @Override // X.InterfaceC330420Cqb
    public final Boolean Mv() {
        return this.v;
    }

    @Override // X.InterfaceC330420Cqb
    public final C330570Cqq ZB() {
        return this.x;
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean dB() {
        return this.s;
    }

    @Override // X.InterfaceC330420Cqb
    public final Context getContext() {
        return this.a;
    }

    @Override // X.InterfaceC330420Cqb
    public final View getItemView() {
        return this.b;
    }

    @Override // X.InterfaceC330420Cqb
    public final int getLastPosition() {
        return this.e;
    }

    @Override // X.InterfaceC330420Cqb
    public final C331230Cru getLogAbility() {
        return this.k;
    }

    @Override // X.InterfaceC330420Cqb
    public final RecyclerView getRecyclerView() {
        return this.o;
    }

    @Override // X.InterfaceC330420Cqb
    public final float getTransitFraction() {
        return this.A;
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean isVideoPlaying() {
        return this.q;
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean lK() {
        return this.z;
    }

    @Override // X.InterfaceC330420Cqb
    public final C330460Cqf r7() {
        return this.h;
    }

    @Override // X.InterfaceC330420Cqb
    public final AnchorV4HeadV2VO rS() {
        return this.g;
    }

    @Override // X.InterfaceC330420Cqb
    public final C330320CqR xx() {
        return this.i;
    }

    @Override // X.InterfaceC330420Cqb
    public final Integer zf() {
        return this.f7068t;
    }

    @Override // X.InterfaceC328280Cn9
    public final void LIZIZ() {
        this.h.onPause();
    }

    @Override // X.InterfaceC328280Cn9
    public final void onResume() {
        this.h.onResume();
    }

    @Override // X.InterfaceC330420Cqb
    public final C336620D1l HL() {
        return (C336620D1l) this.w.getValue();
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean It() {
        return getAnchorV4VM().pl1().LJIILL;
    }

    @Override // X.InterfaceC328280Cn9
    public final boolean LJFF() {
        if (me() > 0 && !LQ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean LQ() {
        return getAnchorV4VM().sl1().LIZ;
    }

    @Override // X.InterfaceC330420Cqb
    public final int RP() {
        Integer num = this.f7068t;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC330420Cqb
    public final AnchorV4VM getAnchorV4VM() {
        AnchorV4VM anchorV4VM = this.c;
        if (anchorV4VM != null) {
            return anchorV4VM;
        }
        Intrinsics.throwUninitializedPropertyAccessException("anchorV4VM");
        return null;
    }

    @Override // X.InterfaceC330420Cqb
    public final int getCurrentPosition() {
        Integer num = this.p;
        if (num != null) {
            return num.intValue();
        }
        return this.d;
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean isExpanded() {
        return getAnchorV4VM().pl1().LJFF;
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean ob() {
        Boolean bool = this.v;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC330420Cqb
    public final AnchorV4HeadV2VO FU() {
        return (AnchorV4HeadV2VO) getAnchorV4VM().xl1(AFLambdaS359S0000000_7.get$arr$(131));
    }

    @Override // X.InterfaceC328280Cn9
    public final boolean LJII() {
        AnchorV4HeadV2VO anchorV4HeadV2VO = this.g;
        if (anchorV4HeadV2VO != null && anchorV4HeadV2VO.getSizeType() == 1 && getAnchorV4VM().sl1().LIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC328280Cn9
    public final boolean LJIIIZ() {
        Boolean boolValueOf;
        CommonMeta commonMetaBl1;
        AnchorV4VM anchorV4VM = getAnchorV4VM();
        if (anchorV4VM != null && (commonMetaBl1 = anchorV4VM.bl1()) != null) {
            boolValueOf = Boolean.valueOf(commonMetaBl1.getEnablePDPOptimize());
        } else {
            boolValueOf = null;
        }
        return C337620D5h.LJIIIIZZ(boolValueOf);
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean iR() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        getAnchorV4VM().yl1(new ALambdaS891S0100000_7(booleanRef, 242));
        return booleanRef.element;
    }

    @Override // X.InterfaceC330420Cqb
    public final int me() {
        Integer num = (Integer) getAnchorV4VM().xl1(AFLambdaS359S0000000_7.get$arr$(130));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC330420Cqb
    public final int tH() {
        float f;
        if (LQ()) {
            f = 1.0f;
        } else {
            f = this.A;
        }
        if (f > 0.5f) {
            return (int) (((f - 0.5f) / (1 - 0.5f)) * C332600Cu7.LIZ());
        }
        return 0;
    }

    @Override // X.InterfaceC328280Cn9
    public final String LIZLLL() {
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        HeaderMediaModel media;
        ImageModel image;
        ECUrlModel remote;
        AnchorV4HeadV2VO anchorV4HeadV2VO = this.g;
        if (anchorV4HeadV2VO != null && (cells = anchorV4HeadV2VO.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, getCurrentPosition())) != null && (media = headerContentModel.getMedia()) != null && (image = media.getImage()) != null && (remote = image.getRemote()) != null) {
            return remote.getUri();
        }
        return null;
    }

    @Override // X.InterfaceC328280Cn9
    public final List<ECUrlModel> LJIIJJI() {
        List<HeaderContentModel> cells;
        ECUrlModel imageUrl;
        ArrayList arrayList = new ArrayList();
        AnchorV4HeadV2VO anchorV4HeadV2VO = this.g;
        if (anchorV4HeadV2VO != null && (cells = anchorV4HeadV2VO.getCells()) != null) {
            Iterator<T> it = cells.iterator();
            while (it.hasNext()) {
                HeaderMediaModel media = ((HeaderContentModel) it.next()).getMedia();
                if (media != null && media.getSupportNavBlur() && (imageUrl = media.getImageUrl()) != null) {
                    arrayList.add(imageUrl);
                } else {
                    arrayList.add(null);
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean Ru() {
        FragmentManager supportFragmentManager;
        boolean zLJIIL;
        List<Fragment> fragments;
        Object next;
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        if (!getAnchorV4VM().pl1().LJJI) {
            return false;
        }
        Context context = this.a;
        FragmentManager childFragmentManager = null;
        if (context instanceof InterfaceC330860CrJ) {
            if ((context instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) context) != null) {
                childFragmentManager = fragmentActivity2.getSupportFragmentManager();
            }
            zLJIIL = LJIIL(childFragmentManager);
        } else {
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            } else {
                supportFragmentManager = null;
            }
            if (LJIIL(supportFragmentManager)) {
                return false;
            }
            if (supportFragmentManager != null && (fragments = supportFragmentManager.getFragments()) != null) {
                Iterator<T> it = fragments.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC330860CrJ) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Fragment fragment = (Fragment) next;
                if (fragment != null) {
                    childFragmentManager = fragment.getChildFragmentManager();
                }
            }
            zLJIIL = LJIIL(childFragmentManager);
        }
        return !zLJIIL;
    }

    @Override // X.InterfaceC330420Cqb
    public final int bG() {
        String covImageUri;
        HeaderPreviewMeta previewMeta;
        Integer defaultPosition;
        String productId;
        List<HeaderContentModel> cells;
        String uri;
        ImageModel image;
        ECUrlModel remote;
        V4NativeParams nativeParams;
        Integer num = this.f;
        if (num != null) {
            return num.intValue();
        }
        AnchorV4Param anchorV4Param = getAnchorV4VM().e;
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
            covImageUri = nativeParams.getCovImageUri();
        } else {
            covImageUri = null;
        }
        int i = 0;
        if (C337620D5h.LIZJ(covImageUri)) {
            AnchorV4HeadV2VO anchorV4HeadV2VO = this.g;
            if (anchorV4HeadV2VO != null && (cells = anchorV4HeadV2VO.getCells()) != null) {
                Iterator<HeaderContentModel> it = cells.iterator();
                while (true) {
                    if (it.hasNext()) {
                        HeaderMediaModel media = it.next().getMedia();
                        if (media != null && (image = media.getImage()) != null && (remote = image.getRemote()) != null) {
                            uri = remote.getUri();
                        } else {
                            uri = null;
                        }
                        if (Intrinsics.areEqual(uri, covImageUri)) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                this.f = Integer.valueOf(i);
                return i;
            }
            C331230Cru c331230Cru = this.k;
            Pair[] pairArr = new Pair[1];
            CommonMeta commonMetaBl1 = c331230Cru.LIZ.getAnchorV4VM().bl1();
            if (commonMetaBl1 != null) {
                productId = commonMetaBl1.getProductId();
            } else {
                productId = null;
            }
            pairArr[0] = TuplesKt.to("product_id", productId);
            c331230Cru.LIZ("product_preview_dismatch", MapsKt__MapsKt.hashMapOf(pairArr), false, true, "", null, null, null);
        }
        AnchorV4HeadV2VO anchorV4HeadV2VO2 = this.g;
        if (anchorV4HeadV2VO2 != null && (previewMeta = anchorV4HeadV2VO2.getPreviewMeta()) != null && (defaultPosition = previewMeta.getDefaultPosition()) != null && defaultPosition.intValue() > 0) {
            return defaultPosition.intValue();
        }
        this.f = Integer.valueOf(this.d);
        return this.d;
    }

    @Override // X.InterfaceC328280Cn9
    public final List<ECUrlModel> LJIIIIZZ() {
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        List<HeaderContentModel> cells2;
        C330960CrT c330960CrT;
        ECUrlModel imageUrl;
        ECUrlModel imageUrl2;
        List<HeaderContentModel> cells3;
        HeaderContentModel headerContentModel2;
        HeaderMediaModel media;
        ECUrlModel imageUrl3;
        ECUrlModel imageUrl4;
        Float fLIZ;
        Object objFirstOrNull;
        ECUrlModel imageUrl5;
        List<String> urlList;
        AnchorV4HeadV2VO anchorV4HeadV2VO = this.g;
        if (anchorV4HeadV2VO == null || (cells = anchorV4HeadV2VO.getCells()) == null || (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.firstOrNull((List) cells)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        AnchorV4HeadV2VO anchorV4HeadV2VO2 = this.g;
        if (anchorV4HeadV2VO2 != null && (cells2 = anchorV4HeadV2VO2.getCells()) != null) {
            for (HeaderContentModel headerContentModel3 : cells2) {
                if (headerContentModel3.getMultiPreview() != null) {
                    List<C330960CrT> listLIZ = headerContentModel3.getMultiPreview().LIZ();
                    if (listLIZ != null && (c330960CrT = (C330960CrT) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null) {
                        if (c330960CrT.LIZ() != null) {
                            HeaderMediaModel media2 = c330960CrT.LIZ().getMedia();
                            if (media2 != null) {
                                imageUrl = media2.getImageUrl();
                            } else {
                                imageUrl = null;
                            }
                            arrayList.add(imageUrl);
                        } else if (c330960CrT.LIZJ() != null) {
                            AnchorV4HeadV2VO anchorV4HeadV2VO3 = this.g;
                            if (anchorV4HeadV2VO3 != null && (cells3 = anchorV4HeadV2VO3.getCells()) != null && (headerContentModel2 = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells3, c330960CrT.LIZJ().intValue())) != null && (media = headerContentModel2.getMedia()) != null) {
                                imageUrl2 = media.getImageUrl();
                            } else {
                                imageUrl2 = null;
                            }
                            arrayList.add(imageUrl2);
                        }
                    }
                } else if (RP() == 1 && !ob()) {
                    C331010CrY style = headerContentModel3.getStyle();
                    if (style != null && (fLIZ = style.LIZ()) != null && fLIZ.floatValue() < 1.0f) {
                        ECUrlModel eCUrlModel = new ECUrlModel();
                        HeaderMediaModel media3 = headerContentModel.getMedia();
                        if (media3 == null || (imageUrl5 = media3.getImageUrl()) == null || (urlList = imageUrl5.getUrlList()) == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) == null) {
                            objFirstOrNull = "";
                        }
                        eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(objFirstOrNull));
                        eCUrlModel.setUri("empty_place_holder");
                        arrayList.add(eCUrlModel);
                    } else {
                        HeaderMediaModel media4 = headerContentModel3.getMedia();
                        if (media4 != null && media4.getSupportNavBlur() && (imageUrl4 = media4.getImageUrl()) != null) {
                            arrayList.add(imageUrl4);
                        }
                    }
                } else {
                    HeaderMediaModel media5 = headerContentModel3.getMedia();
                    if (media5 != null && media5.getSupportNavBlur() && (imageUrl3 = media5.getImageUrl()) != null) {
                        arrayList.add(imageUrl3);
                    } else {
                        arrayList.add(null);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC330420Cqb
    public final void FA(Integer num) {
        this.f7068t = num;
    }

    @Override // X.InterfaceC328280Cn9
    public final void LJIIJ(View view) {
        this.n = view;
    }

    @Override // X.InterfaceC330420Cqb
    public final void SD(C330410Cqa c330410Cqa) {
        this.l = c330410Cqa;
    }

    @Override // X.InterfaceC330420Cqb
    public final void ig(Boolean bool) {
        this.v = bool;
    }

    @Override // X.InterfaceC330420Cqb
    public final void lL(Integer num) {
        this.p = num;
    }

    @Override // X.InterfaceC330420Cqb
    public final void setRecyclerView(RecyclerView recyclerView) {
        this.o = recyclerView;
    }

    @Override // X.InterfaceC328280Cn9
    public final void LIZ(boolean z) {
        this.B = z;
        if (z) {
            this.h.LJJ();
        } else {
            this.h.LJIJ();
        }
    }

    @Override // X.InterfaceC324650ChI
    public final void notifyGallerySkuPreviewChange(String specId) {
        Intrinsics.checkNotNullParameter(specId, "specId");
        GalleryFragment galleryFragment = this.C;
        if (galleryFragment != null) {
            galleryFragment.notifyGallerySkuPreviewChange(specId);
        }
    }

    @Override // X.InterfaceC324650ChI
    public final void rebindGallerySlice(String sliceId) {
        Intrinsics.checkNotNullParameter(sliceId, "sliceId");
        GalleryFragment galleryFragment = this.C;
        if (galleryFragment != null) {
            galleryFragment.rebindGallerySlice(sliceId);
        }
    }

    @Override // X.InterfaceC324650ChI
    public final void refreshGallery(GalleryVO galleryVO) {
        Intrinsics.checkNotNullParameter(galleryVO, "galleryVO");
        GalleryFragment galleryFragment = this.C;
        if (galleryFragment != null) {
            galleryFragment.refreshGallery(galleryVO);
        }
    }

    @Override // X.InterfaceC324650ChI
    public final void refreshGalleryFindSameSchema(Map<Integer, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        GalleryFragment galleryFragment = this.C;
        if (galleryFragment != null) {
            galleryFragment.refreshGalleryFindSameSchema(map);
        }
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean CM(int i) {
        AnchorV4HeadV2VO anchorV4HeadV2VO;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        if (this.u || (anchorV4HeadV2VO = this.g) == null || (cells = anchorV4HeadV2VO.getCells()) == null || (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, i)) == null || !headerContentModel.getDefaultHide()) {
            return false;
        }
        return true;
    }

    public final void LJIILIIL(int i) {
        String skuSpecId;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        C330460Cqf c330460Cqf = this.h;
        AnchorV4HeadV2VO anchorV4HeadV2VO = this.g;
        if (anchorV4HeadV2VO != null && (cells = anchorV4HeadV2VO.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, i)) != null) {
            skuSpecId = headerContentModel.getSkuSpecId();
        } else {
            skuSpecId = null;
        }
        c330460Cqf.LJIJJ(skuSpecId);
    }

    public static boolean LJIIL(FragmentManager fragmentManager) {
        if (fragmentManager != null) {
            for (Fragment fragment : fragmentManager.getFragments()) {
                if ((fragment instanceof DialogFragment) && !(fragment instanceof InterfaceC330860CrJ) && fragment.isVisible()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC324650ChI
    public final void trySelectGalleryItem(int i, String str) {
        GalleryFragment galleryFragment = this.C;
        if (galleryFragment != null) {
            galleryFragment.trySelectGalleryItem(i, str);
        }
    }

    @Override // X.InterfaceC330420Cqb
    public final void E4(int i, Bitmap bitmap) {
        Iterator it = ((ArrayList) getAnchorV4VM().H1).iterator();
        while (it.hasNext()) {
            ((InterfaceC328350CnG) it.next()).j3(i, bitmap);
        }
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean L9(Boolean bool, Integer num) {
        boolean zOb;
        float fFloatValue;
        C331010CrY cellStyle;
        Float fLIZ;
        if (RP() == 1) {
            if (bool != null) {
                zOb = bool.booleanValue();
            } else {
                zOb = ob();
            }
            if (num == null) {
                return !zOb;
            }
            AnchorV4HeadV2VO anchorV4HeadV2VO = this.g;
            if (anchorV4HeadV2VO != null && (cellStyle = anchorV4HeadV2VO.getCellStyle(num.intValue())) != null && (fLIZ = cellStyle.LIZ()) != null) {
                fFloatValue = fLIZ.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            if (!zOb && fFloatValue < 1.0f) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC330420Cqb
    public final void h3(int i, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Iterator it = ((ArrayList) getAnchorV4VM().H1).iterator();
        while (it.hasNext()) {
            ((InterfaceC328350CnG) it.next()).h3(i, bitmap);
        }
    }

    @Override // X.InterfaceC330420Cqb
    public final boolean Cm(Boolean bool, Integer num) {
        boolean zOb;
        AnchorV4HeadV2VO anchorV4HeadV2VO;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        Integer num2;
        if (bool != null) {
            zOb = bool.booleanValue();
        } else {
            zOb = ob();
        }
        if (num == null) {
            if (!zOb) {
                Integer num3 = this.f7068t;
                if ((num3 != null && num3.intValue() == 2) || ((num2 = this.f7068t) != null && num2.intValue() == 3)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (!zOb && (anchorV4HeadV2VO = this.g) != null && (cells = anchorV4HeadV2VO.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, num.intValue())) != null && headerContentModel.getMultiPreview() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC330420Cqb
    public final void tg(int i, boolean z) {
        HeaderContentModel multiPreviewCell;
        IAction clickAction;
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        IAction clickAction2;
        AnchorV4HeadV2VO anchorV4HeadV2VO = this.g;
        if (anchorV4HeadV2VO != null && (cells = anchorV4HeadV2VO.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, i)) != null && (clickAction2 = headerContentModel.getClickAction()) != null) {
            this.j.LIZLLL(clickAction2, this.b, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("disable_gallery_anim", Boolean.valueOf(z))));
            return;
        }
        AnchorV4HeadV2VO anchorV4HeadV2VO2 = this.g;
        if (anchorV4HeadV2VO2 == null || (multiPreviewCell = anchorV4HeadV2VO2.getMultiPreviewCell(i, 0)) == null || (clickAction = multiPreviewCell.getClickAction()) == null) {
            return;
        }
        this.j.LIZLLL(clickAction, this.b, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("disable_gallery_anim", Boolean.valueOf(z))));
    }

    public HeadAbilityManager(EventDispatcher dispatcher, Context context, View itemView) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = context;
        this.b = itemView;
        this.e = -1;
        this.h = new C330460Cqf(this, dispatcher);
        this.i = new C330320CqR(this);
        this.j = new C326080Cjb(this);
        this.k = new C331230Cru(this);
        this.r = new LinkedHashMap();
        this.f7068t = 0;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 459));
        this.x = new C330570Cqq(this);
        this.B = true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x04ad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0112  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v71, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4, types: [com.bytedance.android.ec.model.ECUrlModel] */
    /* JADX WARN: Type inference failed for: r20v6 */
    @Override // X.InterfaceC330420Cqb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ny(android.view.View r31, java.lang.String r32, java.util.Map<java.lang.String, ? extends java.lang.Object> r33, java.util.Map<java.lang.String, ? extends java.lang.Object> r34) {
        /*
            Method dump skipped, instructions count: 1362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability.HeadAbilityManager.ny(android.view.View, java.lang.String, java.util.Map, java.util.Map):void");
    }
}
