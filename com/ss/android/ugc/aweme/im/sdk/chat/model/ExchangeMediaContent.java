package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1728280uxz;
import X.C1740710vI2;
import X.C20456814uR;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ExchangeMediaContent extends BaseContent implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();

    @SerializedName("create_type")
    public int createType;

    @SerializedName("follow_batch")
    public Long followBatch;

    @SerializedName("is_change_view")
    public boolean isChangeView;

    @SerializedName("quote_message_id")
    public long quoteMessageID;

    @JvmStatic
    public static final String pfpMsgHint(Message message, ExchangeMediaContent exchangeMediaContent, boolean z, String str) {
        return CREATOR.pfpMsgHint(message, exchangeMediaContent, z, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ExchangeMediaContent() {
    }

    public final int getCreateType() {
        return this.createType;
    }

    public final Long getFollowBatch() {
        return this.followBatch;
    }

    public final long getQuoteMessageID() {
        return this.quoteMessageID;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (((byte) ContentParseSetting.LIZJ().LJFF()) + ContentParseSetting.LIZ());
    }

    public final boolean hasChangeableMedia() {
        if (this.quoteMessageID > 0) {
            return true;
        }
        return false;
    }

    public final void reset() {
        this.followBatch = null;
        this.isChangeView = true;
        this.quoteMessageID = 0L;
    }

    public static final class CREATOR implements Parcelable.Creator<ExchangeMediaContent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ExchangeMediaContent[] newArray(int i) {
            return new ExchangeMediaContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ExchangeMediaContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExchangeMediaContent(parcel);
        }

        private final String generateGroupPFPMsgHint(Message message, ExchangeMediaContent exchangeMediaContent, boolean z, String str) {
            GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
            boolean zLJIIIZ = GroupPFPHelper.LJIIIZ(exchangeMediaContent);
            if ((exchangeMediaContent instanceof ExchangePictureContent) && exchangeMediaContent.type == 11105) {
                return generateGroupPFPLocationHint(z, zLJIIIZ, message.isSelf(), str);
            }
            int i = exchangeMediaContent.type;
            if (i != 11104 && i != 11602) {
                return C1728280uxz.LIZLLL(null);
            }
            return generateGroupPFPPictureHint(z, zLJIIIZ, message.isSelf(), str);
        }

        @JvmStatic
        public final String pfpMsgHint(Message message, ExchangeMediaContent content, boolean z, String str) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(content, "content");
            if (C20456814uR.LIZIZ(message) && ExchangeMediaContentKt.isGroupPFPType(content)) {
                return generateGroupPFPMsgHint(message, content, z, str);
            }
            String strWrapMsgHint = content.wrapMsgHint(message.isSelf(), z, str, message.getConversationType(), message);
            Intrinsics.checkNotNull(strWrapMsgHint);
            return strWrapMsgHint;
        }

        private final String generateGroupPFPLocationHint(boolean z, boolean z2, boolean z3, String str) {
            if (!z && z3) {
                if (z2) {
                    return CommonExtKt.LJIIJJI(R.string.__res_0x7f114630);
                }
                return CommonExtKt.LJIIJJI(R.string.__res_0x7f11462d);
            }
            if (z2) {
                if (IMExtensionsKt.isNonNullOrEmpty(str)) {
                    return CommonExtKt.LJIIL(R.string.__res_0x7f114631, str);
                }
                return CommonExtKt.LJIIJJI(R.string.__res_0x7f114630);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(str)) {
                return CommonExtKt.LJIIL(R.string.__res_0x7f11462f, str);
            }
            return CommonExtKt.LJIIJJI(R.string.__res_0x7f11462d);
        }

        private final String generateGroupPFPPictureHint(boolean z, boolean z2, boolean z3, String str) {
            if (!z && z3) {
                if (z2) {
                    return CommonExtKt.LJIIJJI(R.string.__res_0x7f114636);
                }
                return CommonExtKt.LJIIJJI(R.string.__res_0x7f114634);
            }
            if (z2) {
                if (IMExtensionsKt.isNonNullOrEmpty(str)) {
                    return CommonExtKt.LJIIL(R.string.__res_0x7f11463a, str);
                }
                return CommonExtKt.LJIIJJI(R.string.__res_0x7f114636);
            }
            if (IMExtensionsKt.isNonNullOrEmpty(str)) {
                return CommonExtKt.LJIIL(R.string.__res_0x7f11462b, str);
            }
            return CommonExtKt.LJIIJJI(R.string.__res_0x7f114634);
        }
    }

    public final void setCreateType(int i) {
        this.createType = i;
    }

    public final void setFollowBatch(Long l) {
        this.followBatch = l;
    }

    public final boolean isSameQuote(Long l) {
        if (l == null) {
            return false;
        }
        l.longValue();
        if (this.quoteMessageID != l.longValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExchangeMediaContent(Parcel parcel) {
        boolean z;
        Long lValueOf;
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (parcel.readInt() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isChangeView = z;
        this.quoteMessageID = parcel.readLong();
        this.createType = parcel.readInt();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.followBatch = lValueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String generateLocationChangeMsgHint(boolean r3) {
        /*
            r2 = this;
            boolean r0 = r2.hasChangeableMedia()
            if (r0 == 0) goto L19
            if (r3 == 0) goto L1f
            r1 = 2131835964(0x7f113c3c, float:1.9305081E38)
        Lb:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L19:
            if (r3 == 0) goto L1f
            r1 = 2131835961(0x7f113c39, float:1.9305075E38)
            goto Lb
        L1f:
            r1 = 2131835963(0x7f113c3b, float:1.930508E38)
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent.generateLocationChangeMsgHint(boolean):java.lang.String");
    }

    public final void tryInjectChangeableParam(ChangeMediaParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.isChangeView = true;
        this.createType = param.getCreateType();
        if (Intrinsics.areEqual(param.isFromGroup(), Boolean.TRUE)) {
            this.type = param.getGroupPFPMsgType();
            return;
        }
        if (param.getChangePictureMsgId() > 0) {
            if (param.getChangePictureMsgAwemeType() > -1) {
                this.type = param.getChangePictureMsgAwemeType();
            } else {
                this.type = param.getResponseMsgType();
            }
            this.quoteMessageID = param.getChangePictureMsgId();
            return;
        }
        this.type = param.getRequestMsgType();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        writeBaseToParcel(parcel, i);
        parcel.writeInt(this.isChangeView ? 1 : 0);
        parcel.writeLong(this.quoteMessageID);
        parcel.writeInt(this.createType);
        Long l = this.followBatch;
        if (l == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(l.longValue());
        }
    }

    public final String generateChangeableMsgHint(boolean z, boolean z2, boolean z3, boolean z4) {
        if (ABIMExchangeLocationSetting.LIZ() && z3) {
            return generateLocationChangeMsgHint(z);
        }
        if (hasChangeableMedia()) {
            if (z2) {
                String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c58);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c4f);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (z) {
            if (z2) {
                String string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c57);
                Intrinsics.checkNotNull(string3);
                return string3;
            }
            String string4 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f113c4e);
            Intrinsics.checkNotNull(string4);
            return string4;
        }
        return CommonExtKt.LJIIJJI(R.string.__res_0x7f113c42);
    }

    public static /* synthetic */ String generateChangeableMsgHint$default(ExchangeMediaContent exchangeMediaContent, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z2 = false;
            }
            if ((i & 4) != 0) {
                z3 = false;
            }
            if ((i & 8) != 0) {
                z4 = false;
            }
            return exchangeMediaContent.generateChangeableMsgHint(z, z2, z3, z4);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: generateChangeableMsgHint");
    }
}
