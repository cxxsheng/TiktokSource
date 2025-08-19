package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0A3M;
import X.C0A3N;
import X.C0A3O;
import X.C0A3P;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.CurrentUserInfo;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.AuctionInfo")
/* loaded from: classes51.dex */
public final class ECV2AuctionInfo implements InterfaceC2508409lX {
    public static final C0A3P Companion = new Object() { // from class: X.0A3P
    };
    public static final InterfaceC21248117ym<ECV2AuctionInfo> META;
    public static final InterfaceC21252217zR meta_biz_id;
    public static final InterfaceC21252217zR meta_button_label;
    public static final InterfaceC21252217zR meta_current_user_info;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_incr_price_lists;
    public static final InterfaceC21252217zR meta_jump_url;
    public static final InterfaceC21252217zR meta_price;
    public static final InterfaceC21252217zR meta_price_label;
    public static final InterfaceC21252217zR meta_product_id;
    public static final InterfaceC21252217zR meta_status;

    @SerializedName("biz_id")
    public int bizId;

    @SerializedName("button_label")
    public String buttonLabel;

    @SerializedName("current_user_info")
    public ECV2AuctionUserInfo currentUserInfo;
    public transient FlexDataNode dataNode;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("incr_price_lists")
    public List<ECV2AuctionIncrPrice> incrPriceList;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("price")
    public long price;

    @SerializedName("price_label")
    public String priceLabel;

    @SerializedName("product_id")
    public long productId;

    @SerializedName("status")
    public int status;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECV2AuctionInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.incrPriceList == null) {
            this.incrPriceList = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    @ProtoMessage("live.Img")
    public static final class ECV2AuctionImg implements InterfaceC2508409lX {
        public static final C0A3M Companion = new Object() { // from class: X.0A3M
        };
        public static final InterfaceC21248117ym<ECV2AuctionImg> META;
        public static final InterfaceC21252217zR meta_height;
        public static final InterfaceC21252217zR meta_url_list;
        public static final InterfaceC21252217zR meta_width;
        public transient FlexDataNode dataNode;

        @SerializedName("height")
        public int height;

        @SerializedName("url_list")
        public List<String> urlList;

        @SerializedName("width")
        public int width;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ECV2AuctionImg(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
            if (this.urlList == null) {
                this.urlList = new ArrayList();
            }
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ECV2AuctionImg() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3M] */
        static {
            C21247917yk c21247917yk = new C21247917yk("url_list", 1, new C1607280rop(C260390A2g.LIZJ), null);
            meta_url_list = c21247917yk;
            C260330A2a c260330A2a = C260330A2a.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("height", 2, c260330A2a, null);
            meta_height = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("width", 3, c260330A2a, null);
            meta_width = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2AuctionImg.class));
            C21247617yh c21247617yh = new C21247617yh("live.Img");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247717yi(ECV2AuctionImg.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.IncrPriceList")
    public static final class ECV2AuctionIncrPrice implements InterfaceC2508409lX {
        public static final C0A3N Companion = new Object() { // from class: X.0A3N
        };
        public static final InterfaceC21248117ym<ECV2AuctionIncrPrice> META;
        public static final InterfaceC21252217zR meta_price;
        public static final InterfaceC21252217zR meta_range;
        public transient FlexDataNode dataNode;

        @SerializedName("price")
        public long price;

        @SerializedName("range")
        public long range;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ECV2AuctionIncrPrice(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ECV2AuctionIncrPrice() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3N] */
        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("price", 1, c0a2z, null);
            meta_price = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("range", 2, c0a2z, null);
            meta_range = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2AuctionIncrPrice.class));
            C21247617yh c21247617yh = new C21247617yh("live.IncrPriceList");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247717yi(ECV2AuctionIncrPrice.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    @ProtoMessage("live.CurrentUserInfo")
    public static final class ECV2AuctionUserInfo implements InterfaceC2508409lX {
        public static final C0A3O Companion = new Object() { // from class: X.0A3O
        };
        public static final InterfaceC21248117ym<ECV2AuctionUserInfo> META;
        public static final InterfaceC21252217zR meta_user_id;
        public static final InterfaceC21252217zR meta_user_name;
        public static final InterfaceC21252217zR meta_user_pic;
        public transient FlexDataNode dataNode;

        @SerializedName("user_id")
        public long userId;

        @SerializedName("user_name")
        public String userName;

        @SerializedName("user_pic")
        public ECV2AuctionImg userPic;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ECV2AuctionUserInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public ECV2AuctionUserInfo() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        public final CurrentUserInfo toCurrentUser() {
            CurrentUserInfo currentUserInfo = new CurrentUserInfo();
            currentUserInfo.setUserName(this.userName);
            ECV2AuctionImg eCV2AuctionImg = this.userPic;
            if (eCV2AuctionImg != null) {
                ECUrlModel eCUrlModel = new ECUrlModel();
                eCUrlModel.setWidth(eCV2AuctionImg.width);
                eCUrlModel.setHeight(eCV2AuctionImg.height);
                eCUrlModel.setUrlList(eCV2AuctionImg.urlList);
                currentUserInfo.setUserPic(eCUrlModel);
            }
            currentUserInfo.setUserId(this.userId);
            return currentUserInfo;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3O] */
        static {
            C21247917yk c21247917yk = new C21247917yk("user_pic", 1, new C21247617yh("live.Img"), AFLambdaS301S0000000_5.get$arr$(1178));
            meta_user_pic = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("user_name", 2, C260390A2g.LIZJ, null);
            meta_user_name = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("user_id", 3, C0A2Z.LIZJ, null);
            meta_user_id = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2AuctionUserInfo.class));
            C21247617yh c21247617yh = new C21247617yh("live.CurrentUserInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            META = new C21247717yi(ECV2AuctionUserInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public ECV2AuctionInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final ECPromotionAuctionInfo toECPromotionAuctionInfo() {
        CurrentUserInfo currentUser;
        ECPromotionAuctionInfo eCPromotionAuctionInfo = new ECPromotionAuctionInfo();
        eCPromotionAuctionInfo.setPrice(Long.valueOf(this.price));
        eCPromotionAuctionInfo.setPriceLabel(this.priceLabel);
        eCPromotionAuctionInfo.setStatus(Integer.valueOf(this.status));
        eCPromotionAuctionInfo.setJumpUrl(this.jumpUrl);
        ECV2AuctionUserInfo eCV2AuctionUserInfo = this.currentUserInfo;
        if (eCV2AuctionUserInfo != null) {
            currentUser = eCV2AuctionUserInfo.toCurrentUser();
        } else {
            currentUser = null;
        }
        eCPromotionAuctionInfo.setCurrentUserInfo(currentUser);
        eCPromotionAuctionInfo.setButtonLabel(this.buttonLabel);
        eCPromotionAuctionInfo.setProductId(String.valueOf(this.productId));
        eCPromotionAuctionInfo.setBizId(this.bizId);
        eCPromotionAuctionInfo.setEndTime(this.endTime);
        return eCPromotionAuctionInfo;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A3P] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("price", 1, c0a2z, null);
        meta_price = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("price_label", 2, c260390A2g, null);
        meta_price_label = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("status", 3, c260330A2a, null);
        meta_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("jump_url", 4, c260390A2g, null);
        meta_jump_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("current_user_info", 5, new C21247617yh("live.CurrentUserInfo"), AFLambdaS301S0000000_5.get$arr$(1176));
        meta_current_user_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("incr_price_lists", 6, new C1607280rop(new C21247617yh("live.IncrPriceList")), AFLambdaS301S0000000_5.get$arr$(1177));
        meta_incr_price_lists = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("button_label", 7, c260390A2g, null);
        meta_button_label = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("product_id", 8, c0a2z, null);
        meta_product_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("biz_id", 10, c260330A2a, null);
        meta_biz_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("end_time", 9, c0a2z, null);
        meta_end_time = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk6, c21247917yk8, c21247917yk5, c21247917yk10, c21247917yk7, c21247917yk9, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ECV2AuctionInfo.class));
        C21247617yh c21247617yh = new C21247617yh("live.AuctionInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(ECV2AuctionInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
