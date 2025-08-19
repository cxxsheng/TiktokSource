package com.ss.ugc.aweme;

import X.C1DA5;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes44.dex */
public final class ProtobufAdmireAuthV2Adapter extends ProtoAdapter<AdmireAuth> {
    public ProtobufAdmireAuthV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AdmireAuth.class);
    }

    public Integer admire_button(AdmireAuth admireAuth) {
        return Integer.valueOf(admireAuth.admireButton);
    }

    public Integer is_admire(AdmireAuth admireAuth) {
        return Integer.valueOf(admireAuth.isAdmire);
    }

    public Integer is_click_admire_icon_recently(AdmireAuth admireAuth) {
        return Integer.valueOf(admireAuth.isClickAdmireIconRecently);
    }

    public Integer is_fifty_admire_author_stable_fans(AdmireAuth admireAuth) {
        return Integer.valueOf(admireAuth.isFiftyAdmireAuthorStableFans);
    }

    public Integer is_show_admire_button(AdmireAuth admireAuth) {
        return Integer.valueOf(admireAuth.isShowAdmireButton);
    }

    public Integer is_show_admire_tab(AdmireAuth admireAuth) {
        return Integer.valueOf(admireAuth.isShowAdmireTab);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AdmireAuth admireAuth) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return protoAdapter.encodedSizeWithTag(1, is_show_admire_tab(admireAuth)) + protoAdapter.encodedSizeWithTag(2, is_show_admire_button(admireAuth)) + protoAdapter.encodedSizeWithTag(3, admire_button(admireAuth)) + protoAdapter.encodedSizeWithTag(4, is_admire(admireAuth)) + protoAdapter.encodedSizeWithTag(5, is_click_admire_icon_recently(admireAuth)) + protoAdapter.encodedSizeWithTag(6, is_fifty_admire_author_stable_fans(admireAuth));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AdmireAuth decode(ProtoReader protoReader) {
        C1DA5 c1da5 = new C1DA5();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c1da5.LIZ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        c1da5.LIZIZ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        c1da5.LIZJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 4:
                        c1da5.LIZLLL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        c1da5.LJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 6:
                        c1da5.LJFF = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                AdmireAuth admireAuth = new AdmireAuth();
                Integer num = c1da5.LIZ;
                if (num != null) {
                    admireAuth.isShowAdmireTab = num.intValue();
                }
                Integer num2 = c1da5.LIZIZ;
                if (num2 != null) {
                    admireAuth.isShowAdmireButton = num2.intValue();
                }
                Integer num3 = c1da5.LIZJ;
                if (num3 != null) {
                    admireAuth.admireButton = num3.intValue();
                }
                Integer num4 = c1da5.LIZLLL;
                if (num4 != null) {
                    admireAuth.isAdmire = num4.intValue();
                }
                Integer num5 = c1da5.LJ;
                if (num5 != null) {
                    admireAuth.isClickAdmireIconRecently = num5.intValue();
                }
                Integer num6 = c1da5.LJFF;
                if (num6 != null) {
                    admireAuth.isFiftyAdmireAuthorStableFans = num6.intValue();
                }
                return admireAuth;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AdmireAuth admireAuth) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, is_show_admire_tab(admireAuth));
        protoAdapter.encodeWithTag(protoWriter, 2, is_show_admire_button(admireAuth));
        protoAdapter.encodeWithTag(protoWriter, 3, admire_button(admireAuth));
        protoAdapter.encodeWithTag(protoWriter, 4, is_admire(admireAuth));
        protoAdapter.encodeWithTag(protoWriter, 5, is_click_admire_icon_recently(admireAuth));
        protoAdapter.encodeWithTag(protoWriter, 6, is_fifty_admire_author_stable_fans(admireAuth));
    }
}
