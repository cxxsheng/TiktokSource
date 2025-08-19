package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.abtest.EmojiConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TickleConfig;
import com.ss.android.ugc.aweme.im.sdk.model.AutoEmojiIntervene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import java.util.List;

/* loaded from: classes29.dex */
public final class ResourceConfig extends BaseResponse {
    public static final Parcelable.Creator<ResourceConfig> CREATOR = new C445510HSg(ResourceConfig.class);

    @SerializedName("easy_emoji")
    public List<EmojiConfig> a;

    @SerializedName("keyword_animate")
    public List<KeywordAnimate> b;

    @SerializedName("tickle_conf")
    public List<TickleConfig> c;

    @SerializedName("easy_emoji_conf")
    public HitInfo d;

    @SerializedName("redpacket_conf")
    public HitInfo e;

    @SerializedName("keyword_conf")
    public List<KeywordConf> f;

    @SerializedName("xmoji_uploaded")
    public final boolean g;

    @SerializedName("animate_resource")
    public List<DEmojiConfig> h;

    @SerializedName("special_keyword_conf")
    public List<SpecialKeywordConf> i;

    @SerializedName("actionbar_conf")
    public List<ActionbarConf> j;

    @SerializedName("light_interaction_conf")
    public List<EntryLightInteractionConf> k;

    @SerializedName("light_interaction_conf_v2")
    public List<BaseInteractionMessageConf> l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("falling_animate")
    public List<FallingAnimate> f10848m;

    @SerializedName("backup_chat_theme")
    public ChatThemeBackUp n;

    @SerializedName("intervene")
    public AutoEmojiIntervene o;

    public ResourceConfig(Parcel parcel) {
        super(parcel);
        this.a = parcel.createTypedArrayList(EmojiConfig.CREATOR);
        this.b = parcel.createTypedArrayList(KeywordAnimate.CREATOR);
        this.c = parcel.createTypedArrayList(TickleConfig.CREATOR);
        this.d = (HitInfo) parcel.readParcelable(HitInfo.class.getClassLoader());
        this.e = (HitInfo) parcel.readParcelable(HitInfo.class.getClassLoader());
        this.f = parcel.createTypedArrayList(KeywordConf.CREATOR);
        this.g = parcel.readByte() != 0;
        this.h = parcel.createTypedArrayList(DEmojiConfig.CREATOR);
        this.i = parcel.createTypedArrayList(SpecialKeywordConf.CREATOR);
        this.j = parcel.createTypedArrayList(ActionbarConf.CREATOR);
        this.k = parcel.createTypedArrayList(EntryLightInteractionConf.CREATOR);
        this.l = parcel.createTypedArrayList(BaseInteractionMessageConf.CREATOR);
        this.f10848m = parcel.createTypedArrayList(FallingAnimate.CREATOR);
        this.n = (ChatThemeBackUp) parcel.readParcelable(ChatThemeBackUp.class.getClassLoader());
        this.o = (AutoEmojiIntervene) parcel.readParcelable(AutoEmojiIntervene.class.getClassLoader());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.a);
        parcel.writeTypedList(this.b);
        parcel.writeTypedList(this.c);
        parcel.writeParcelable(this.d, i);
        parcel.writeParcelable(this.e, i);
        parcel.writeTypedList(this.f);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.h);
        parcel.writeTypedList(this.i);
        parcel.writeTypedList(this.j);
        parcel.writeTypedList(this.k);
        parcel.writeTypedList(this.l);
        parcel.writeTypedList(this.f10848m);
        parcel.writeParcelable(this.n, i);
        parcel.writeParcelable(this.o, i);
    }

    public ResourceConfig() {
    }

    public final AutoEmojiIntervene LJJLIIIJLJLI() {
        return this.o;
    }

    public final ChatThemeBackUp LJJLIIIJLLLLLLLZ() {
        return this.n;
    }

    public final List<FallingAnimate> LJJLIIJ() {
        return this.f10848m;
    }

    public final List<KeywordAnimate> LJJLJ() {
        return this.b;
    }

    public final List<KeywordConf> LJJLJLI() {
        return this.f;
    }

    public final HitInfo LJJLL() {
        return this.d;
    }

    public final List<EmojiConfig> LJJZ() {
        return this.a;
    }

    public final List<BaseInteractionMessageConf> LJJZZI() {
        return this.l;
    }

    public final List<DEmojiConfig> LJJZZIII() {
        return this.h;
    }

    public final List<SpecialKeywordConf> LJLI() {
        return this.i;
    }

    public final List<TickleConfig> LJLIIL() {
        return this.c;
    }

    public final boolean LJLIL() {
        return this.g;
    }
}
