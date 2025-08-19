package com.bytedance.ug.sdk.luckydog.tokenunion.model;

import com.bytedance.ug.sdk.luckydog.tokenunion.api.ITagHeaderDepend;
import com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenUnionDepend;

/* loaded from: classes3.dex */
public class TokenUnionConfig {
    public ITokenUnionDepend LIZ;
    public ITagHeaderDepend LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public ACT_COMMON_PARSE_TYPE LJFF = ACT_COMMON_PARSE_TYPE.DEFAULT;

    public enum ACT_COMMON_PARSE_TYPE {
        DEFAULT("default"),
        GSON("gson"),
        GET_JSON_FROM_STR("get_json_from_str"),
        UNKNOWN("unknown");

        public String typeStr;

        public String getTypeStr() {
            return this.typeStr;
        }

        ACT_COMMON_PARSE_TYPE(String str) {
            this.typeStr = str;
        }
    }

    public static class Builder {
        public final TokenUnionConfig LIZ = new TokenUnionConfig();

        public TokenUnionConfig build() {
            return this.LIZ;
        }

        public Builder setBoe(boolean z) {
            this.LIZ.LIZLLL = z;
            return this;
        }

        public Builder setDebug(boolean z) {
            this.LIZ.LIZJ = z;
            return this;
        }

        public Builder setTagHeaderDepend(ITagHeaderDepend iTagHeaderDepend) {
            this.LIZ.LIZIZ = iTagHeaderDepend;
            return this;
        }

        public Builder setTokenDepend(ITokenUnionDepend iTokenUnionDepend) {
            this.LIZ.LIZ = iTokenUnionDepend;
            return this;
        }
    }
}
