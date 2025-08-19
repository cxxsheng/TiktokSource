package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.ugc.aweme.LiveAppointmentStruct;

/* loaded from: classes40.dex */
public final class ProtobufAwemeNationalTaskStructV2Adapter extends ProtoAdapter<AwemeNationalTask> {

    public static final class ProtoBuilder {
        public NationalTaskLink link_info;
        public LiveAppointmentStruct live_appointment;
    }

    public ProtobufAwemeNationalTaskStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeNationalTask.class);
    }

    public NationalTaskLink link_info(AwemeNationalTask awemeNationalTask) {
        return awemeNationalTask.nationalTaskLink;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeNationalTask awemeNationalTask) {
        return NationalTaskLink.ADAPTER.encodedSizeWithTag(1, link_info(awemeNationalTask)) + LiveAppointmentStruct.ADAPTER.encodedSizeWithTag(2, live_appointment(awemeNationalTask));
    }

    public LiveAppointmentStruct live_appointment(AwemeNationalTask awemeNationalTask) {
        return (LiveAppointmentStruct) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), awemeNationalTask.liveAppointment), LiveAppointmentStruct.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeNationalTask decode(ProtoReader protoReader) {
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
                    protoBuilder.live_appointment = LiveAppointmentStruct.ADAPTER.decode(protoReader);
                }
            } else {
                protoBuilder.link_info = NationalTaskLink.ADAPTER.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        AwemeNationalTask awemeNationalTask = new AwemeNationalTask();
        NationalTaskLink nationalTaskLink = protoBuilder.link_info;
        if (nationalTaskLink != null) {
            awemeNationalTask.nationalTaskLink = nationalTaskLink;
        }
        if (protoBuilder.live_appointment != null) {
            awemeNationalTask.liveAppointment = (AwemeRawAd) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), protoBuilder.live_appointment), AwemeRawAd.class);
        }
        return awemeNationalTask;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeNationalTask awemeNationalTask) {
        NationalTaskLink.ADAPTER.encodeWithTag(protoWriter, 1, link_info(awemeNationalTask));
        LiveAppointmentStruct.ADAPTER.encodeWithTag(protoWriter, 2, live_appointment(awemeNationalTask));
    }
}
