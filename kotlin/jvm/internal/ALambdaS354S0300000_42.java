package kotlin.jvm.internal;

import X.C0DSK;
import X.C16P7;
import X.C16RN;
import X.C16RO;
import X.C1910320zhb;
import X.C1910330zhc;
import X.C20564615Sf;
import X.C20564915Si;
import X.C20694715ri;
import X.C20811216Pb;
import X.C3213016i;
import X.InterfaceC1094210eTI;
import X.InterfaceC1916910zsE;
import X.InterfaceC1918100zu9;
import android.content.Context;
import com.bytedance.android.ec.model.response.PromotionCommentTagsDTO;
import com.bytedance.android.shopping.anchorv3.comment.data.CommentCacheManagerOld;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.pdp.container.view.GoodsDetailBizContainerLynxView;
import com.bytedance.locallife.pdp.container.view.GoodsDetailNewLynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.hotspot.share.longimage.channel.LongImageSaveChannel;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes38.dex */
public class ALambdaS354S0300000_42 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS354S0300000_42 aLambdaS354S0300000_42, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((C20694715ri) aLambdaS354S0300000_42.l2).LIZ.onChannelClick((InterfaceC1094210eTI) aLambdaS354S0300000_42.l0, zBooleanValue, (String) obj2);
        if (zBooleanValue) {
            if (((InterfaceC1094210eTI) aLambdaS354S0300000_42.l0) instanceof LongImageSaveChannel) {
                DmtToast.makeNeutralToast((Context) aLambdaS354S0300000_42.l1, R.string.__res_0x7f113a23, 0).show();
            } else {
                DmtToast.makeNeutralToast((Context) aLambdaS354S0300000_42.l1, R.string.__res_0x7f113a22, 0).show();
                C20694715ri c20694715ri = (C20694715ri) aLambdaS354S0300000_42.l2;
                Context context = (Context) aLambdaS354S0300000_42.l1;
                String strKey = ((InterfaceC1094210eTI) aLambdaS354S0300000_42.l0).key();
                c20694715ri.getClass();
                ShareHelper.goShareChannelMainPage(ShareManager.inst().getShareItem(strKey), context);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS354S0300000_42 aLambdaS354S0300000_42, Object obj, Object obj2) {
        Function2<? super Boolean, ? super PromotionCommentTagsDTO, Unit> function2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PromotionCommentTagsDTO promotionCommentTagsDTO = (PromotionCommentTagsDTO) obj2;
        ((CommentCacheManagerOld) aLambdaS354S0300000_42.l2).LIZIZ(true, false);
        if (C0DSK.LIZIZ()) {
            CommentCacheManagerOld commentCacheManagerOld = (CommentCacheManagerOld) aLambdaS354S0300000_42.l2;
            C20564915Si c20564915Si = (C20564915Si) aLambdaS354S0300000_42.l1;
            commentCacheManagerOld.getClass();
            String strLIZ = CommentCacheManagerOld.LIZ(c20564915Si);
            if (zBooleanValue && promotionCommentTagsDTO != null) {
                C20564615Sf c20564615Sf = ((CommentCacheManagerOld) aLambdaS354S0300000_42.l2).LIZJ.get(strLIZ);
                if (c20564615Sf != null) {
                    CommentCacheManagerOld commentCacheManagerOld2 = (CommentCacheManagerOld) aLambdaS354S0300000_42.l2;
                    c20564615Sf.LIZ = 0;
                    c20564615Sf.LIZJ = promotionCommentTagsDTO;
                    commentCacheManagerOld2.LIZJ.put(strLIZ, c20564615Sf);
                }
            } else {
                C20564615Sf c20564615Sf2 = ((CommentCacheManagerOld) aLambdaS354S0300000_42.l2).LIZJ.get(strLIZ);
                if (c20564615Sf2 != null) {
                    CommentCacheManagerOld commentCacheManagerOld3 = (CommentCacheManagerOld) aLambdaS354S0300000_42.l2;
                    c20564615Sf2.LIZ = -1;
                    commentCacheManagerOld3.LIZJ.put(strLIZ, c20564615Sf2);
                }
            }
            C20564615Sf c20564615Sf3 = ((CommentCacheManagerOld) aLambdaS354S0300000_42.l2).LIZJ.get(strLIZ);
            if (c20564615Sf3 != null && (function2 = c20564615Sf3.LIZLLL) != null) {
                function2.invoke(Boolean.valueOf(zBooleanValue), promotionCommentTagsDTO);
            }
        } else {
            Function2 function22 = (Function2) aLambdaS354S0300000_42.l0;
            if (function22 != null) {
                function22.invoke(Boolean.valueOf(zBooleanValue), promotionCommentTagsDTO);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS354S0300000_42 aLambdaS354S0300000_42, Object obj, Object obj2) {
        Boolean bool;
        boolean zBooleanValue;
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        C16P7 c16p7 = (C16P7) aLambdaS354S0300000_42.l2;
        InterfaceC1916910zsE interfaceC1916910zsE = (InterfaceC1916910zsE) aLambdaS354S0300000_42.l0;
        c16p7.getClass();
        boolean zAreEqual = Intrinsics.areEqual(((LinkedHashMap) interfaceC1916910zsE.r0().z4().e).get("use_cache_dito_page"), Boolean.TRUE);
        Object obj3 = ((LinkedHashMap) interfaceC1916910zsE.r0().z4().e).get("cache_and_hook_life_cycle");
        if (obj3 instanceof Boolean) {
            bool = (Boolean) obj3;
        } else {
            bool = null;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!zAreEqual ? !(Intrinsics.areEqual(interfaceC1916910zsE.getInfo().RW(), PoiBizCode.DELIVER.bizCode) || (HostServiceUtilsKt.LJIJJ().LIZ("full_screen_body_ahead_load_lynx_count", 3) <= 0 && HostServiceUtilsKt.LJIJJ().LIZ("half_screen_body_ahead_load_lynx_count", 2) <= 0 && HostServiceUtilsKt.LJIJJ().LIZ("footer_enable_ahead_load", 1) != 1)) : (!zBooleanValue)) {
            return new GoodsDetailNewLynxView(context, (InterfaceC1916910zsE) aLambdaS354S0300000_42.l0);
        }
        return new GoodsDetailBizContainerLynxView(context, ((InterfaceC1916910zsE) aLambdaS354S0300000_42.l0).r0(), ((InterfaceC1916910zsE) aLambdaS354S0300000_42.l0).g1().E3(), ((InterfaceC1916910zsE) aLambdaS354S0300000_42.l0).g1().Y(), ((InterfaceC1916910zsE) aLambdaS354S0300000_42.l0).g1().LLLZZIL(), ((InterfaceC1916910zsE) aLambdaS354S0300000_42.l0).g1().J3(), (C16RN) aLambdaS354S0300000_42.l1, ((InterfaceC1916910zsE) aLambdaS354S0300000_42.l0).g1().U(), ((InterfaceC1916910zsE) aLambdaS354S0300000_42.l0).X3());
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS354S0300000_42 aLambdaS354S0300000_42, Object obj, Object obj2) {
        Boolean bool;
        boolean zBooleanValue;
        Context context = (Context) obj;
        C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        C20811216Pb c20811216Pb = (C20811216Pb) aLambdaS354S0300000_42.l2;
        InterfaceC1918100zu9 interfaceC1918100zu9 = (InterfaceC1918100zu9) aLambdaS354S0300000_42.l0;
        c20811216Pb.getClass();
        boolean zAreEqual = Intrinsics.areEqual(((LinkedHashMap) interfaceC1918100zu9.r0().z4().e).get("use_cache_dito_page"), Boolean.TRUE);
        Object obj3 = ((LinkedHashMap) interfaceC1918100zu9.r0().z4().e).get("cache_and_hook_life_cycle");
        if (obj3 instanceof Boolean) {
            bool = (Boolean) obj3;
        } else {
            bool = null;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!zAreEqual ? !(Intrinsics.areEqual(interfaceC1918100zu9.getInfo().OW(), PoiBizCode.DELIVER.bizCode) || !C3213016i.LIZ()) : (!zBooleanValue)) {
            return new com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailNewLynxView(context, (InterfaceC1918100zu9) aLambdaS354S0300000_42.l0);
        }
        return new com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBizContainerLynxView(context, ((InterfaceC1918100zu9) aLambdaS354S0300000_42.l0).r0(), ((InterfaceC1918100zu9) aLambdaS354S0300000_42.l0).g1().E3(), ((InterfaceC1918100zu9) aLambdaS354S0300000_42.l0).g1().Y(), ((InterfaceC1918100zu9) aLambdaS354S0300000_42.l0).g1().LLLZZIL(), ((InterfaceC1918100zu9) aLambdaS354S0300000_42.l0).g1().J3(), (C16RO) aLambdaS354S0300000_42.l1, ((InterfaceC1918100zu9) aLambdaS354S0300000_42.l0).g1().U(), ((InterfaceC1918100zu9) aLambdaS354S0300000_42.l0).X3());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS354S0300000_42(C20694715ri c20694715ri, InterfaceC1094210eTI interfaceC1094210eTI, Context context, int i) {
        super(2);
        this.$t = i;
        this.l2 = c20694715ri;
        this.l0 = interfaceC1094210eTI;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS354S0300000_42(CommentCacheManagerOld commentCacheManagerOld, CommentCacheManagerOld commentCacheManagerOld2, C20564915Si c20564915Si, Function2<? super Boolean, ? super PromotionCommentTagsDTO, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l2 = commentCacheManagerOld;
        this.l1 = commentCacheManagerOld2;
        this.l0 = c20564915Si;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS354S0300000_42(C20811216Pb c20811216Pb, InterfaceC1918100zu9 interfaceC1918100zu9, C16RO c16ro, int i) {
        super(2);
        this.$t = i;
        this.l2 = c20811216Pb;
        this.l0 = interfaceC1918100zu9;
        this.l1 = c16ro;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS354S0300000_42(C16P7 c16p7, InterfaceC1916910zsE interfaceC1916910zsE, C16RN c16rn, int i) {
        super(2);
        this.$t = i;
        this.l2 = c16p7;
        this.l0 = interfaceC1916910zsE;
        this.l1 = c16rn;
    }
}
