package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.util.List;

/* loaded from: classes2.dex */
public final class ProtobufDescendantStructV2Adapter extends ProtoAdapter<DescendantsModel> {

    public static final class ProtoBuilder {
        public String notify_msg;
        public List<String> platforms = Internal.newMutableList();
    }

    public ProtobufDescendantStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, DescendantsModel.class);
    }

    public String notify_msg(DescendantsModel descendantsModel) {
        return descendantsModel.notifyMsg;
    }

    public List<String> platforms(DescendantsModel descendantsModel) {
        return descendantsModel.platforms;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(DescendantsModel descendantsModel) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.asRepeated().encodedSizeWithTag(1, platforms(descendantsModel)) + protoAdapter.encodedSizeWithTag(2, notify_msg(descendantsModel));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public DescendantsModel decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    protoReader.skip();
                } else {
                    protoBuilder.notify_msg = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.platforms.add(ProtoAdapter.STRING.decode(protoReader));
            }
        }
        protoReader.endMessage(jBeginMessage);
        DescendantsModel descendantsModel = new DescendantsModel();
        List<String> list = protoBuilder.platforms;
        if (list != null) {
            descendantsModel.platforms = list;
        }
        String str = protoBuilder.notify_msg;
        if (str != null) {
            descendantsModel.notifyMsg = str;
        }
        return descendantsModel;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, DescendantsModel descendantsModel) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, platforms(descendantsModel));
        protoAdapter.encodeWithTag(protoWriter, 2, notify_msg(descendantsModel));
    }
}
