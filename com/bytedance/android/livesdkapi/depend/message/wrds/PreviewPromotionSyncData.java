package com.bytedance.android.livesdkapi.depend.message.wrds;

import X.AbstractC915910Zpi;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263640AEt;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PreviewPromotionSyncData")
/* loaded from: classes51.dex */
public final class PreviewPromotionSyncData implements InterfaceC2508409lX {
    public static final C263640AEt Companion = new C263640AEt();
    public static final InterfaceC21248117ym<PreviewPromotionSyncData> META;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_lucky_bag;
    public static final InterfaceC21252217zR meta_lucky_money;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_tickle_user;
    public static final InterfaceC21252217zR meta_type;

    @SerializedName("icon")
    public ImageModel _icon;

    @SerializedName("lucky_bag")
    public LuckyBag _luckyBag;

    @SerializedName("lucky_money")
    public RedPacket _redPacket;

    @SerializedName("text")
    public String _text;

    @SerializedName("tickle_user")
    public TickleUser _tickleUser;

    @SerializedName("type")
    public Integer _type;
    public transient FlexDataNode dataNode;
    public FansRedPacket fansRedPacket;
    public LinkedList<AbstractC915910Zpi> hotCommentList;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final ImageModel getIcon() {
        return this._icon;
    }

    public final LuckyBag getLuckyBag() {
        return this._luckyBag;
    }

    public final RedPacket getRedPacket() {
        return this._redPacket;
    }

    public final String getText() {
        return this._text;
    }

    public final TickleUser getTickleUser() {
        return this._tickleUser;
    }

    public final Integer getType() {
        return this._type;
    }

    public final ImageModel get_icon() {
        return this._icon;
    }

    public final LuckyBag get_luckyBag() {
        return this._luckyBag;
    }

    public final RedPacket get_redPacket() {
        return this._redPacket;
    }

    public final String get_text() {
        return this._text;
    }

    public final TickleUser get_tickleUser() {
        return this._tickleUser;
    }

    public final Integer get_type() {
        return this._type;
    }

    public final void setIcon(ImageModel imageModel) {
        this._icon = imageModel;
    }

    public final void setLuckyBag(LuckyBag luckyBag) {
        this._luckyBag = luckyBag;
    }

    public final void setRedPacket(RedPacket redPacket) {
        this._redPacket = redPacket;
    }

    public final void setText(String str) {
        this._text = str;
    }

    public final void setTickleUser(TickleUser tickleUser) {
        this._tickleUser = tickleUser;
    }

    public final void setType(Integer num) {
        this._type = num;
    }

    public final void set_icon(ImageModel imageModel) {
        this._icon = imageModel;
    }

    public final void set_luckyBag(LuckyBag luckyBag) {
        this._luckyBag = luckyBag;
    }

    public final void set_redPacket(RedPacket redPacket) {
        this._redPacket = redPacket;
    }

    public final void set_text(String str) {
        this._text = str;
    }

    public final void set_tickleUser(TickleUser tickleUser) {
        this._tickleUser = tickleUser;
    }

    public final void set_type(Integer num) {
        this._type = num;
    }

    public final FansRedPacket getFansRedPacket() {
        return this.fansRedPacket;
    }

    public final LinkedList<AbstractC915910Zpi> getHotCommentList() {
        return this.hotCommentList;
    }

    public PreviewPromotionSyncData() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._type = 0;
    }

    public String toString() {
        Integer type = getType();
        if (type != null) {
            if (type.intValue() == 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("红包：");
                sb.append(getRedPacket());
                return StringBuilderCache.release(sb);
            }
            if (type.intValue() == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("福袋：");
                sb2.append(getLuckyBag());
                return StringBuilderCache.release(sb2);
            }
            return "";
        }
        return "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("icon", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2481));
        meta_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("text", 2, C260390A2g.LIZJ, null);
        meta_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("lucky_bag", 3, new C21247617yh("webcast.im.PreviewPromotionSyncData.LuckyBag"), AFLambdaS301S0000000_5.get$arr$(2482));
        meta_lucky_bag = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("lucky_money", 6, new C21247617yh("webcast.im.PreviewPromotionSyncData.LuckyMoney"), AFLambdaS301S0000000_5.get$arr$(2483));
        meta_lucky_money = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("tickle_user", 9, new C21247617yh("webcast.im.PreviewPromotionSyncData.TickleUser"), AFLambdaS301S0000000_5.get$arr$(2484));
        meta_tickle_user = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("type", 4, C0A2Z.LIZJ, null);
        meta_type = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewPromotionSyncData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PreviewPromotionSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(PreviewPromotionSyncData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setFansRedPacket(FansRedPacket fansRedPacket) {
        this.fansRedPacket = fansRedPacket;
    }

    public final void setHotCommentList(LinkedList<AbstractC915910Zpi> linkedList) {
        this.hotCommentList = linkedList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewPromotionSyncData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._type = 0;
        getDataNode().initWith(reader, META);
    }
}
