package com.ss.android.ugc.aweme.commercialize.model;

import X.C199X;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes40.dex */
public final class ProtobufEasterV2EggStructAdapter extends ProtoAdapter<EasterEggInfo> {
    public ProtobufEasterV2EggStructAdapter() {
        super(FieldEncoding.LENGTH_DELIMITED, EasterEggInfo.class);
    }

    public String easter_egg_name(EasterEggInfo easterEggInfo) {
        return easterEggInfo.name;
    }

    public String open_url(EasterEggInfo easterEggInfo) {
        return easterEggInfo.openUrl;
    }

    public String source_type(EasterEggInfo easterEggInfo) {
        return easterEggInfo.sourceType;
    }

    public UrlModel source_url(EasterEggInfo easterEggInfo) {
        return easterEggInfo.sourceUrl;
    }

    public String web_title(EasterEggInfo easterEggInfo) {
        return easterEggInfo.webTitle;
    }

    public String web_url(EasterEggInfo easterEggInfo) {
        return easterEggInfo.webUrl;
    }

    public Boolean is_h5(EasterEggInfo easterEggInfo) {
        return Boolean.valueOf(easterEggInfo.isH5);
    }

    public Long easter_egg_id(EasterEggInfo easterEggInfo) {
        try {
            return Long.valueOf(Long.parseLong(easterEggInfo.id));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.mo.pro157", "easegid", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(EasterEggInfo easterEggInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, source_type(easterEggInfo)) + UrlModel.ADAPTER.encodedSizeWithTag(2, source_url(easterEggInfo)) + protoAdapter.encodedSizeWithTag(3, open_url(easterEggInfo)) + protoAdapter.encodedSizeWithTag(4, web_url(easterEggInfo)) + protoAdapter.encodedSizeWithTag(5, web_title(easterEggInfo)) + ProtoAdapter.INT64.encodedSizeWithTag(6, easter_egg_id(easterEggInfo)) + protoAdapter.encodedSizeWithTag(7, easter_egg_name(easterEggInfo)) + ProtoAdapter.BOOL.encodedSizeWithTag(8, is_h5(easterEggInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public EasterEggInfo decode(ProtoReader protoReader) {
        C199X c199x = new C199X();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c199x.LIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        c199x.LIZIZ = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        c199x.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        c199x.LIZLLL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        c199x.LJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        c199x.LJFF = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 7:
                        c199x.LJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        c199x.LJII = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                EasterEggInfo easterEggInfo = new EasterEggInfo();
                String str = c199x.LIZ;
                if (str != null) {
                    easterEggInfo.sourceType = str;
                }
                UrlModel urlModel = c199x.LIZIZ;
                if (urlModel != null) {
                    easterEggInfo.sourceUrl = urlModel;
                }
                String str2 = c199x.LIZJ;
                if (str2 != null) {
                    easterEggInfo.openUrl = str2;
                }
                String str3 = c199x.LIZLLL;
                if (str3 != null) {
                    easterEggInfo.webUrl = str3;
                }
                String str4 = c199x.LJ;
                if (str4 != null) {
                    easterEggInfo.webTitle = str4;
                }
                Long l = c199x.LJFF;
                if (l != null) {
                    easterEggInfo.id = l.toString();
                }
                String str5 = c199x.LJI;
                if (str5 != null) {
                    easterEggInfo.name = str5;
                }
                Boolean bool = c199x.LJII;
                if (bool != null) {
                    easterEggInfo.isH5 = bool.booleanValue();
                }
                return easterEggInfo;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, EasterEggInfo easterEggInfo) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, source_type(easterEggInfo));
        UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, source_url(easterEggInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, open_url(easterEggInfo));
        protoAdapter.encodeWithTag(protoWriter, 4, web_url(easterEggInfo));
        protoAdapter.encodeWithTag(protoWriter, 5, web_title(easterEggInfo));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, easter_egg_id(easterEggInfo));
        protoAdapter.encodeWithTag(protoWriter, 7, easter_egg_name(easterEggInfo));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, is_h5(easterEggInfo));
    }
}
