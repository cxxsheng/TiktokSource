package com.ss.android.ugc.aweme.feed.model.live.tc;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import com.ss.android.ugc.aweme.utils.GsonProvider;

/* loaded from: classes33.dex */
public final class ProtobufBonusAuthorV2Adapter extends ProtoAdapter<BonusAuthor> {

    public static final class ProtoBuilder {
        public UrlModel avatar_larger;
        public UrlModel avatar_medium;
        public UrlModel avatar_thumb;
        public Long id;
        public String name;
    }

    public ProtobufBonusAuthorV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, BonusAuthor.class);
    }

    public String name(BonusAuthor bonusAuthor) {
        return bonusAuthor.name;
    }

    public Long id(BonusAuthor bonusAuthor) {
        return Long.valueOf(bonusAuthor.id);
    }

    public UrlModel avatar_larger(BonusAuthor bonusAuthor) {
        return (UrlModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), bonusAuthor.avatarLarge), UrlModel.class);
    }

    public UrlModel avatar_medium(BonusAuthor bonusAuthor) {
        return (UrlModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), bonusAuthor.avatarMedium), UrlModel.class);
    }

    public UrlModel avatar_thumb(BonusAuthor bonusAuthor) {
        return (UrlModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), bonusAuthor.avatarThumb), UrlModel.class);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(BonusAuthor bonusAuthor) {
        int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, id(bonusAuthor)) + ProtoAdapter.STRING.encodedSizeWithTag(2, name(bonusAuthor));
        ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, avatar_larger(bonusAuthor)) + protoAdapter.encodedSizeWithTag(4, avatar_thumb(bonusAuthor)) + protoAdapter.encodedSizeWithTag(5, avatar_medium(bonusAuthor));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public BonusAuthor decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    if (iNextTag != 3) {
                        if (iNextTag != 4) {
                            if (iNextTag != 5) {
                                protoReader.skip();
                            } else {
                                protoBuilder.avatar_medium = UrlModel.ADAPTER.decode(protoReader);
                            }
                        } else {
                            protoBuilder.avatar_thumb = UrlModel.ADAPTER.decode(protoReader);
                        }
                    } else {
                        protoBuilder.avatar_larger = UrlModel.ADAPTER.decode(protoReader);
                    }
                } else {
                    protoBuilder.name = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.id = ProtoAdapter.INT64.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        BonusAuthor bonusAuthor = new BonusAuthor();
        Long l = protoBuilder.id;
        if (l != null) {
            bonusAuthor.id = l.longValue();
        }
        String str = protoBuilder.name;
        if (str != null) {
            bonusAuthor.name = str;
        }
        if (protoBuilder.avatar_larger != null) {
            bonusAuthor.avatarLarge = (LiveImageModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), protoBuilder.avatar_larger), LiveImageModel.class);
        }
        if (protoBuilder.avatar_thumb != null) {
            bonusAuthor.avatarThumb = (LiveImageModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), protoBuilder.avatar_thumb), LiveImageModel.class);
        }
        if (protoBuilder.avatar_medium != null) {
            bonusAuthor.avatarMedium = (LiveImageModel) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), protoBuilder.avatar_medium), LiveImageModel.class);
        }
        return bonusAuthor;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, BonusAuthor bonusAuthor) {
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, id(bonusAuthor));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, name(bonusAuthor));
        ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
        protoAdapter.encodeWithTag(protoWriter, 3, avatar_larger(bonusAuthor));
        protoAdapter.encodeWithTag(protoWriter, 4, avatar_thumb(bonusAuthor));
        protoAdapter.encodeWithTag(protoWriter, 5, avatar_medium(bonusAuthor));
    }
}
