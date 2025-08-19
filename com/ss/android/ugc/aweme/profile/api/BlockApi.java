package com.ss.android.ugc.aweme.profile.api;

import X.C1008460cEz;
import X.C19339210eZ;
import X.C556160Lkp;
import Y.ACallableS425S0100000_38;
import android.os.Handler;
import com.ss.android.ugc.aweme.profile.api.BlockApi;
import com.ss.android.ugc.aweme.profile.model.BlockStruct;
import com.ss.android.ugc.aweme.userservice.api.BlockUserResponse;
import java.util.concurrent.Callable;

/* loaded from: classes33.dex */
public final class BlockApi {
    public static void LIZIZ(Handler handler, BlockRequestBean blockRequestBean) {
        if (blockRequestBean.LJ == -1) {
            return;
        }
        C1008460cEz.LIZIZ().LIZ(handler, new ACallableS425S0100000_38(blockRequestBean, 2), blockRequestBean.LJ);
    }

    public static class BlockRequestBean {
        public final String LIZ;
        public final String LIZIZ;
        public final int LIZJ;
        public final int LIZLLL;
        public final int LJ;
        public String LJFF;

        public BlockRequestBean(String str, String str2, int i, int i2, int i3) {
            this.LJ = -1;
            this.LIZ = str;
            this.LIZIZ = str2;
            this.LIZLLL = i;
            this.LIZJ = i2;
            this.LJ = i3;
        }
    }

    public static void LIZJ(Handler handler, final String str, final String str2, final int i, final int i2) {
        int i3;
        C1008460cEz c1008460cEzLIZIZ = C1008460cEz.LIZIZ();
        Callable<?> callable = new Callable() { // from class: X.10X7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return BlockApi.LIZ(i, i2, str, str2, null);
            }
        };
        if (i2 == 1) {
            i3 = 32;
        } else {
            i3 = 31;
        }
        c1008460cEzLIZIZ.LIZ(handler, callable, i3);
    }

    public static BlockStruct LIZ(int i, int i2, String str, String str2, String str3) throws Exception {
        if (str != null && str2 != null) {
            BlockUserResponse blockUserResponseLJIILIIL = C556160Lkp.LIZ.LJIILIIL(new C19339210eZ(str, str2, i, i2, "", str3));
            BlockStruct blockStruct = new BlockStruct();
            blockStruct.status_code = blockUserResponseLJIILIIL.status_code;
            blockStruct.status_msg = blockUserResponseLJIILIIL.status_msg;
            blockStruct.extra = blockUserResponseLJIILIIL.extra;
            blockStruct.prompts = blockUserResponseLJIILIIL.prompts;
            blockStruct.message = blockUserResponseLJIILIIL.message;
            blockStruct.error_code = blockUserResponseLJIILIIL.error_code;
            blockStruct.setBlockStatus(blockUserResponseLJIILIIL.getBlockStatus());
            return blockStruct;
        }
        throw new Exception("参数错误");
    }
}
