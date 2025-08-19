package com.ss.ugc.aweme;

import X.C2254971D7s;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes44.dex */
public final class ProtobufUserVirtualCharacterStructV2Adapter extends ProtoAdapter<UserVirtualCharacterStruct> {
    public ProtobufUserVirtualCharacterStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, UserVirtualCharacterStruct.class);
    }

    public UserVirtualAnimAvatarStruct virtual_anim_avatar(UserVirtualCharacterStruct userVirtualCharacterStruct) {
        return userVirtualCharacterStruct.virtualAnimAvatar;
    }

    public UrlModel virtual_avatar(UserVirtualCharacterStruct userVirtualCharacterStruct) {
        return userVirtualCharacterStruct.virtualAvatar;
    }

    public Boolean use_virtual_avatar(UserVirtualCharacterStruct userVirtualCharacterStruct) {
        return Boolean.valueOf(userVirtualCharacterStruct.useVirtualAvatar);
    }

    public Long version(UserVirtualCharacterStruct userVirtualCharacterStruct) {
        return Long.valueOf(userVirtualCharacterStruct.version);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(UserVirtualCharacterStruct userVirtualCharacterStruct) {
        return UserVirtualAnimAvatarStruct.ADAPTER.encodedSizeWithTag(1, virtual_anim_avatar(userVirtualCharacterStruct)) + UrlModel.ADAPTER.encodedSizeWithTag(2, virtual_avatar(userVirtualCharacterStruct)) + ProtoAdapter.INT64.encodedSizeWithTag(3, version(userVirtualCharacterStruct)) + ProtoAdapter.BOOL.encodedSizeWithTag(4, use_virtual_avatar(userVirtualCharacterStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public UserVirtualCharacterStruct decode(ProtoReader protoReader) {
        C2254971D7s c2254971D7s = new C2254971D7s();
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
                            protoReader.skip();
                        } else {
                            c2254971D7s.LIZLLL = ProtoAdapter.BOOL.decode(protoReader);
                        }
                    } else {
                        c2254971D7s.LIZJ = ProtoAdapter.INT64.decode(protoReader);
                    }
                } else {
                    c2254971D7s.LIZIZ = UrlModel.ADAPTER.decode(protoReader);
                }
            } else {
                c2254971D7s.LIZ = UserVirtualAnimAvatarStruct.ADAPTER.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        UserVirtualCharacterStruct userVirtualCharacterStruct = new UserVirtualCharacterStruct();
        UserVirtualAnimAvatarStruct userVirtualAnimAvatarStruct = c2254971D7s.LIZ;
        if (userVirtualAnimAvatarStruct != null) {
            userVirtualCharacterStruct.virtualAnimAvatar = userVirtualAnimAvatarStruct;
        }
        UrlModel urlModel = c2254971D7s.LIZIZ;
        if (urlModel != null) {
            userVirtualCharacterStruct.virtualAvatar = urlModel;
        }
        Long l = c2254971D7s.LIZJ;
        if (l != null) {
            userVirtualCharacterStruct.version = l.longValue();
        }
        Boolean bool = c2254971D7s.LIZLLL;
        if (bool != null) {
            userVirtualCharacterStruct.useVirtualAvatar = bool.booleanValue();
        }
        return userVirtualCharacterStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, UserVirtualCharacterStruct userVirtualCharacterStruct) {
        UserVirtualAnimAvatarStruct.ADAPTER.encodeWithTag(protoWriter, 1, virtual_anim_avatar(userVirtualCharacterStruct));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, virtual_avatar(userVirtualCharacterStruct));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, version(userVirtualCharacterStruct));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, use_virtual_avatar(userVirtualCharacterStruct));
    }
}
