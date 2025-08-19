package com.ss.android.ugc.aweme.discover.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import java.util.List;

/* loaded from: classes22.dex */
public final class ProtobufHotSearchDataFeedCellStructV2Adapter extends ProtoAdapter<HotSearchEntity> {

    public static final class ProtoBuilder {
        public String active_time;
        public ShareInfo share_info;
        public List<HotSearchItem> word_list = Internal.newMutableList();
    }

    public ProtobufHotSearchDataFeedCellStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, HotSearchEntity.class);
    }

    public String active_time(HotSearchEntity hotSearchEntity) {
        return hotSearchEntity.lastUpdateTime;
    }

    public ShareInfo share_info(HotSearchEntity hotSearchEntity) {
        return hotSearchEntity.shareInfo;
    }

    public List<HotSearchItem> word_list(HotSearchEntity hotSearchEntity) {
        return hotSearchEntity.list;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(HotSearchEntity hotSearchEntity) {
        return HotSearchItem.ADAPTER.asRepeated().encodedSizeWithTag(1, word_list(hotSearchEntity)) + ShareInfo.ADAPTER.encodedSizeWithTag(2, share_info(hotSearchEntity)) + ProtoAdapter.STRING.encodedSizeWithTag(3, active_time(hotSearchEntity));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public HotSearchEntity decode(ProtoReader protoReader) {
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
                        protoReader.skip();
                    } else {
                        protoBuilder.active_time = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    protoBuilder.share_info = ShareInfo.ADAPTER.decode(protoReader);
                }
            } else {
                protoBuilder.word_list.add(HotSearchItem.ADAPTER.decode(protoReader));
            }
        }
        protoReader.endMessage(jBeginMessage);
        HotSearchEntity hotSearchEntity = new HotSearchEntity();
        List<HotSearchItem> list = protoBuilder.word_list;
        if (list != null) {
            hotSearchEntity.list = list;
        }
        ShareInfo shareInfo = protoBuilder.share_info;
        if (shareInfo != null) {
            hotSearchEntity.shareInfo = shareInfo;
        }
        String str = protoBuilder.active_time;
        if (str != null) {
            hotSearchEntity.lastUpdateTime = str;
        }
        return hotSearchEntity;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, HotSearchEntity hotSearchEntity) {
        HotSearchItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, word_list(hotSearchEntity));
        ShareInfo.ADAPTER.encodeWithTag(protoWriter, 2, share_info(hotSearchEntity));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, active_time(hotSearchEntity));
    }
}
