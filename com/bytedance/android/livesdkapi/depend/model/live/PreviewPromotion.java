package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0AFC;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PreviewExposeData.PreviewPromotion")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PreviewPromotion extends FlexModelBase<IPreviewPromotion> implements IPreviewPromotion, InterfaceC2508409lX, C07WH {
    public static final C0AFC Companion = new C0AFC();
    public static final InterfaceC21248117ym<PreviewPromotion> META;
    public static final InterfaceC21252217zR meta_avatar_icons;
    public static final InterfaceC21252217zR meta_fast_comments;
    public static final InterfaceC21252217zR meta_fast_comments_emoji;
    public static final InterfaceC21252217zR meta_text;

    @SerializedName("avatar_icons")
    public List<? extends ImageModel> avatarIcons;

    @SerializedName("fast_comments")
    public List<String> comments;

    @SerializedName("fast_comments_emoji")
    public List<EmojiDetail> fastCommentEmoji;
    public boolean isShow;

    @SerializedName("text")
    public String text;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewPromotion(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewPromotion
    public List<ImageModel> getAvatarIcons() {
        return (List) getDataNode().get(meta_avatar_icons, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewPromotion
    public List<String> getComments() {
        return (List) getDataNode().get(meta_fast_comments, new ArrayList());
    }

    public final List<EmojiDetail> getFastCommentEmoji() {
        return (List) getDataNode().get(meta_fast_comments_emoji, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewPromotion
    public String getText() {
        return (String) getDataNode().get(meta_text, null);
    }

    public void setAvatarIcons(List<? extends ImageModel> list) {
        getDataNode().set(meta_avatar_icons, list);
    }

    public void setComments(List<String> list) {
        getDataNode().set(meta_fast_comments, list);
    }

    public final void setFastCommentEmoji(List<EmojiDetail> list) {
        getDataNode().set(meta_fast_comments_emoji, list);
    }

    public void setText(String str) {
        getDataNode().set(meta_text, str);
    }

    public final boolean isShow() {
        return this.isShow;
    }

    public PreviewPromotion() {
        super(IPreviewPromotion.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("avatar_icons", 1, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(2643));
        meta_avatar_icons = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("text", 2, c260390A2g, null);
        meta_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("fast_comments", 3, new C1607280rop(c260390A2g), null);
        meta_fast_comments = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("fast_comments_emoji", 4, new C1607280rop(new C21247617yh("webcast.data.EmojiDetail")), AFLambdaS301S0000000_5.get$arr$(2644));
        meta_fast_comments_emoji = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewPromotion.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.PreviewPromotion");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(PreviewPromotion.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public final void setShow(boolean z) {
        this.isShow = z;
    }
}
