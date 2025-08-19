package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.ies.xelement.video.base.DeclarativeVideoPlayBoxViewBaseImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonLoaderService;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppNewService;
import com.ss.android.ugc.aweme.miniapp_api.services.InitType;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameService;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ALambdaS243S1100000_51 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S1100000_51(String str, JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S1100000_51(KryptonLoaderService.DataResolver dataResolver, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = dataResolver;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS243S1100000_51 aLambdaS243S1100000_51, Object obj, Object obj2) {
        IMergeMiniGameService service = (IMergeMiniGameService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        service.remoteMobV3(aLambdaS243S1100000_51.s0, (JSONObject) aLambdaS243S1100000_51.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS243S1100000_51 aLambdaS243S1100000_51, Object obj, Object obj2) {
        Throwable throwable = (Throwable) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl = (DeclarativeVideoPlayBoxViewBaseImpl) aLambdaS243S1100000_51.l1;
        declarativeVideoPlayBoxViewBaseImpl.mVideoUrl = aLambdaS243S1100000_51.s0;
        declarativeVideoPlayBoxViewBaseImpl.renderOnceWithParams();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS243S1100000_51 aLambdaS243S1100000_51, Object obj, Object obj2) {
        Emoji emoji = (Emoji) obj;
        String localPath = (String) obj2;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        ((DanmuEmojiEditDialog) aLambdaS243S1100000_51.l1).sendEmoji(emoji, localPath, aLambdaS243S1100000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS243S1100000_51 aLambdaS243S1100000_51, Object obj, Object obj2) {
        IMiniAppNewService service = (IMiniAppNewService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        service.initMiniApp((InitType) aLambdaS243S1100000_51.l1, aLambdaS243S1100000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS243S1100000_51 aLambdaS243S1100000_51, Object obj, Object obj2) {
        IMiniAppNewService service = (IMiniAppNewService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        service.initMiniApp((InitType) aLambdaS243S1100000_51.l1, aLambdaS243S1100000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS243S1100000_51 aLambdaS243S1100000_51, Object obj, Object obj2) {
        IMiniAppNewService service = (IMiniAppNewService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        service.remoteMobV3(aLambdaS243S1100000_51.s0, (JSONObject) aLambdaS243S1100000_51.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS243S1100000_51(String str, String str2, Map<String, String> map) {
        super(2);
        this.$t = map;
        this.s0 = str;
        this.l1 = str2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS243S1100000_51 aLambdaS243S1100000_51, Object obj, Object obj2) {
        IMiniAppNewService service = (IMiniAppNewService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        service.preloadMiniApp(aLambdaS243S1100000_51.s0, (Map) aLambdaS243S1100000_51.l1);
        BdpLogger.i("MiniAppServiceWrapper", "Preload by async complete");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S1100000_51(DeclarativeVideoPlayBoxViewBaseImpl declarativeVideoPlayBoxViewBaseImpl, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = declarativeVideoPlayBoxViewBaseImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S1100000_51(InitType initType, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = initType;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS243S1100000_51 aLambdaS243S1100000_51, Object obj, Object obj2) {
        String string;
        Flow map = (Flow) obj;
        JsLoaderBase.AsyncLoadData asyncData = (JsLoaderBase.AsyncLoadData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(asyncData, "asyncData");
        byte[] bArr = asyncData.data;
        if (bArr != null) {
            KryptonLoaderService.DataResolver dataResolver = (KryptonLoaderService.DataResolver) aLambdaS243S1100000_51.l1;
            Intrinsics.checkNotNull(bArr);
            byte[] bArr2 = asyncData.data;
            Intrinsics.checkNotNull(bArr2);
            dataResolver.resolve(bArr, 0, bArr2.length);
        } else if (asyncData.file != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loader_loadUrlWithDataResolver asyncLoadUrl resolve file path: ");
            File file = asyncData.file;
            Intrinsics.checkNotNull(file);
            sb.append(file.getPath());
            BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
            File file2 = asyncData.file;
            Intrinsics.checkNotNull(file2);
            byte[] bytes = FilesKt__FileReadWriteKt.readBytes(file2);
            ((KryptonLoaderService.DataResolver) aLambdaS243S1100000_51.l1).resolve(bytes, 0, bytes.length);
        } else {
            IOException iOException = asyncData.err;
            if (iOException != null) {
                string = iOException.toString();
            } else {
                string = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loader_loadUrlWithDataResolver error url:");
            sb2.append(aLambdaS243S1100000_51.s0);
            BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb2), string);
            ((KryptonLoaderService.DataResolver) aLambdaS243S1100000_51.l1).reject(string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS243S1100000_51 aLambdaS243S1100000_51, Object obj, Object obj2) {
        String string;
        Flow map = (Flow) obj;
        JsLoaderBase.AsyncLoadData asyncData = (JsLoaderBase.AsyncLoadData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(asyncData, "asyncData");
        byte[] bArr = asyncData.data;
        if (bArr != null) {
            KryptonLoaderService.DataResolver dataResolver = (KryptonLoaderService.DataResolver) aLambdaS243S1100000_51.l1;
            Intrinsics.checkNotNull(bArr);
            byte[] bArr2 = asyncData.data;
            Intrinsics.checkNotNull(bArr2);
            dataResolver.resolve(bArr, 0, bArr2.length);
        } else if (asyncData.file != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loader_loadUrlWithDataResolver asyncLoadPkgFile resolve file path: ");
            File file = asyncData.file;
            Intrinsics.checkNotNull(file);
            sb.append(file.getPath());
            BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
            File file2 = asyncData.file;
            Intrinsics.checkNotNull(file2);
            byte[] bytes = FilesKt__FileReadWriteKt.readBytes(file2);
            ((KryptonLoaderService.DataResolver) aLambdaS243S1100000_51.l1).resolve(bytes, 0, bytes.length);
        } else {
            IOException iOException = asyncData.err;
            if (iOException != null) {
                string = iOException.toString();
            } else {
                string = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loader_loadUrlWithDataResolver load error path:");
            sb2.append(aLambdaS243S1100000_51.s0);
            BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb2), string);
            ((KryptonLoaderService.DataResolver) aLambdaS243S1100000_51.l1).reject(string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS243S1100000_51 aLambdaS243S1100000_51, Object obj, Object obj2) {
        String string;
        Flow map = (Flow) obj;
        JsLoaderBase.AsyncLoadData asyncData = (JsLoaderBase.AsyncLoadData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(asyncData, "asyncData");
        byte[] bArr = asyncData.data;
        if (bArr != null) {
            KryptonLoaderService.DataResolver dataResolver = (KryptonLoaderService.DataResolver) aLambdaS243S1100000_51.l1;
            Intrinsics.checkNotNull(bArr);
            byte[] bArr2 = asyncData.data;
            Intrinsics.checkNotNull(bArr2);
            dataResolver.resolve(bArr, 0, bArr2.length);
        } else if (asyncData.file != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loader_loadUrlWithDataResolver asyncLoadUrl resolve file path: ");
            File file = asyncData.file;
            Intrinsics.checkNotNull(file);
            sb.append(file.getPath());
            BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
            File file2 = asyncData.file;
            Intrinsics.checkNotNull(file2);
            byte[] bytes = FilesKt__FileReadWriteKt.readBytes(file2);
            ((KryptonLoaderService.DataResolver) aLambdaS243S1100000_51.l1).resolve(bytes, 0, bytes.length);
        } else {
            IOException iOException = asyncData.err;
            if (iOException != null) {
                string = iOException.toString();
            } else {
                string = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loader_loadUrlWithDataResolver error url:");
            sb2.append(aLambdaS243S1100000_51.s0);
            BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb2), string);
            ((KryptonLoaderService.DataResolver) aLambdaS243S1100000_51.l1).reject(string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS243S1100000_51 aLambdaS243S1100000_51, Object obj, Object obj2) {
        String string;
        Flow map = (Flow) obj;
        JsLoaderBase.AsyncLoadData asyncData = (JsLoaderBase.AsyncLoadData) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(asyncData, "asyncData");
        byte[] bArr = asyncData.data;
        if (bArr != null) {
            KryptonLoaderService.DataResolver dataResolver = (KryptonLoaderService.DataResolver) aLambdaS243S1100000_51.l1;
            Intrinsics.checkNotNull(bArr);
            byte[] bArr2 = asyncData.data;
            Intrinsics.checkNotNull(bArr2);
            dataResolver.resolve(bArr, 0, bArr2.length);
        } else if (asyncData.file != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loader_loadUrlWithDataResolver asyncLoadPkgFile resolve file path: ");
            File file = asyncData.file;
            Intrinsics.checkNotNull(file);
            sb.append(file.getPath());
            BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
            File file2 = asyncData.file;
            Intrinsics.checkNotNull(file2);
            byte[] bytes = FilesKt__FileReadWriteKt.readBytes(file2);
            ((KryptonLoaderService.DataResolver) aLambdaS243S1100000_51.l1).resolve(bytes, 0, bytes.length);
        } else {
            IOException iOException = asyncData.err;
            if (iOException != null) {
                string = iOException.toString();
            } else {
                string = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loader_loadUrlWithDataResolver load error path:");
            sb2.append(aLambdaS243S1100000_51.s0);
            BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb2), string);
            ((KryptonLoaderService.DataResolver) aLambdaS243S1100000_51.l1).reject(string);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS243S1100000_51(DanmuEmojiEditDialog danmuEmojiEditDialog, String str, int i) {
        super(2);
        this.$t = i;
        this.l1 = danmuEmojiEditDialog;
        this.s0 = str;
    }
}
