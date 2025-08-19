package com.ss.android.ugc.aweme.poi.model;

import X.C16YU;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes38.dex */
public final class ProtobufAddressStructV2Adapter extends ProtoAdapter<Address> {
    public ProtobufAddressStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, Address.class);
    }

    public String ad_code_v2(Address address) {
        return address.adCodeV2;
    }

    public String address(Address address) {
        return address.address;
    }

    public String city(Address address) {
        return address.city;
    }

    public String city_code(Address address) {
        return address.cityCode;
    }

    public String city_code_v2(Address address) {
        return address.cityCodeV2;
    }

    public String country(Address address) {
        return address.country;
    }

    public String country_code(Address address) {
        return address.countryCode;
    }

    public String district(Address address) {
        return address.district;
    }

    public String province(Address address) {
        return address.province;
    }

    public String simple_addr(Address address) {
        return address.simpleAddr;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(Address address) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, province(address)) + protoAdapter.encodedSizeWithTag(2, city(address)) + protoAdapter.encodedSizeWithTag(3, district(address)) + protoAdapter.encodedSizeWithTag(4, address(address)) + protoAdapter.encodedSizeWithTag(5, simple_addr(address)) + protoAdapter.encodedSizeWithTag(6, city_code(address)) + protoAdapter.encodedSizeWithTag(7, country(address)) + protoAdapter.encodedSizeWithTag(8, country_code(address)) + protoAdapter.encodedSizeWithTag(9, ad_code_v2(address)) + protoAdapter.encodedSizeWithTag(10, city_code_v2(address));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public Address decode(ProtoReader protoReader) {
        C16YU c16yu = new C16YU();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c16yu.LIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        c16yu.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        c16yu.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        c16yu.LIZLLL = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        c16yu.LJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        c16yu.LJFF = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        c16yu.LJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        c16yu.LJII = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 9:
                        c16yu.LJIIIIZZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        c16yu.LJIIIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                Address address = new Address();
                String str = c16yu.LIZ;
                if (str != null) {
                    address.province = str;
                }
                String str2 = c16yu.LIZIZ;
                if (str2 != null) {
                    address.city = str2;
                }
                String str3 = c16yu.LIZJ;
                if (str3 != null) {
                    address.district = str3;
                }
                String str4 = c16yu.LIZLLL;
                if (str4 != null) {
                    address.address = str4;
                }
                String str5 = c16yu.LJ;
                if (str5 != null) {
                    address.simpleAddr = str5;
                }
                String str6 = c16yu.LJFF;
                if (str6 != null) {
                    address.cityCode = str6;
                }
                String str7 = c16yu.LJI;
                if (str7 != null) {
                    address.country = str7;
                }
                String str8 = c16yu.LJII;
                if (str8 != null) {
                    address.countryCode = str8;
                }
                String str9 = c16yu.LJIIIIZZ;
                if (str9 != null) {
                    address.adCodeV2 = str9;
                }
                String str10 = c16yu.LJIIIZ;
                if (str10 != null) {
                    address.cityCodeV2 = str10;
                }
                return address;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, Address address) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, province(address));
        protoAdapter.encodeWithTag(protoWriter, 2, city(address));
        protoAdapter.encodeWithTag(protoWriter, 3, district(address));
        protoAdapter.encodeWithTag(protoWriter, 4, address(address));
        protoAdapter.encodeWithTag(protoWriter, 5, simple_addr(address));
        protoAdapter.encodeWithTag(protoWriter, 6, city_code(address));
        protoAdapter.encodeWithTag(protoWriter, 7, country(address));
        protoAdapter.encodeWithTag(protoWriter, 8, country_code(address));
        protoAdapter.encodeWithTag(protoWriter, 9, ad_code_v2(address));
        protoAdapter.encodeWithTag(protoWriter, 10, city_code_v2(address));
    }
}
