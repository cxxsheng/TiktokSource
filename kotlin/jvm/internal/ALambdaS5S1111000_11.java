package kotlin.jvm.internal;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.AbsShareRequest;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.UploadImageForShareModel;
import com.minigame.merge.miniapp.manager.netapi.impl.ShareRequester;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.livecast.LiveCastUtil;
import com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public class ALambdaS5S1111000_11 extends Lambda implements Function2 {
    public final int $t;
    public int i3;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S1111000_11 aLambdaS5S1111000_11, Object obj, Object obj2) {
        Flow join = (Flow) obj;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        LiveCastController liveCastController = LiveCastController.INSTANCE;
        MiniAppLiveCastWrapper miniAppLiveCastWrapperCreateLiveCaster = liveCastController.createLiveCaster((BdpAppContext) aLambdaS5S1111000_11.l1, aLambdaS5S1111000_11.i3);
        if (miniAppLiveCastWrapperCreateLiveCaster != null) {
            ConcurrentHashMap<String, MiniAppLiveCastWrapper> mLiveCasterMap = liveCastController.getMLiveCasterMap();
            String str = aLambdaS5S1111000_11.s0;
            Intrinsics.checkNotNull(str);
            mLiveCasterMap.put(str, miniAppLiveCastWrapperCreateLiveCaster);
            return LiveCastUtil.getLiveCastRect((BdpAppContext) aLambdaS5S1111000_11.l1, aLambdaS5S1111000_11.z2).join(new ALambdaS587S0200000_11(miniAppLiveCastWrapperCreateLiveCaster, (BdpAppContext) aLambdaS5S1111000_11.l1, 243));
        }
        throw new IllegalStateException("create liveCaster fail");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S1111000_11 aLambdaS5S1111000_11, Object obj, Object obj2) {
        File[] fileArrListFiles;
        Flow join = (Flow) obj;
        NetResult param = (NetResult) obj2;
        Intrinsics.checkNotNullParameter(join, "$this$join");
        Intrinsics.checkNotNullParameter(param, "param");
        if (aLambdaS5S1111000_11.z2) {
            ShareRequester shareRequester = (ShareRequester) aLambdaS5S1111000_11.l1;
            BdpAppContext bdpAppContext = ((AbsShareRequest) shareRequester).appContext;
            shareRequester.getClass();
            File ctxCacheDir = MglStorageUtils.getCtxCacheDir(bdpAppContext.getApplicationContext(), "mgl-share");
            if (ctxCacheDir.exists() && ctxCacheDir.isDirectory() && (fileArrListFiles = ctxCacheDir.listFiles()) != null) {
                for (File file : fileArrListFiles) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        }
        UploadImageForShareModel uploadImageForShareModel = (UploadImageForShareModel) param.data;
        if (uploadImageForShareModel != null) {
            return Chain.Companion.simple(new NetResult(uploadImageForShareModel.data.uri, param.headers, param.errInfo));
        }
        int i = aLambdaS5S1111000_11.i3;
        if (i > 0 && param.errInfo.errCode == DefLocalErrorCode.netError.code) {
            return ((ShareRequester) aLambdaS5S1111000_11.l1).LJIIL(i - 1, aLambdaS5S1111000_11.s0, aLambdaS5S1111000_11.z2);
        }
        return Chain.Companion.simple(new NetResult(null, param.headers, param.errInfo));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1111000_11(BdpAppContext bdpAppContext, int i, String str, boolean z, int i2) {
        super(2);
        this.$t = i2;
        this.l1 = bdpAppContext;
        this.i3 = i;
        this.s0 = str;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS5S1111000_11(boolean z, ShareRequester shareRequester, int i, String str, int i2) {
        super(2);
        this.$t = i2;
        this.z2 = z;
        this.l1 = shareRequester;
        this.i3 = i;
        this.s0 = str;
    }
}
