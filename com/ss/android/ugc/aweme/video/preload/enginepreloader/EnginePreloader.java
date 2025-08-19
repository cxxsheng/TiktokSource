package com.ss.android.ugc.aweme.video.preload.enginepreloader;

import O.O;
import X.C0IOI;
import X.C0IOR;
import X.C0IOV;
import X.C0IOZ;
import X.C0IQ1;
import X.C1232350i46;
import X.C1241740iJF;
import X.C1326720kWJ;
import X.C13NO;
import X.C13OA;
import X.C13OG;
import X.C13QJ;
import X.C13QW;
import X.C13R4;
import X.C13RX;
import X.C13RY;
import X.C13S1;
import X.C13S5;
import X.C13S6;
import X.C13SJ;
import X.C13T6;
import X.C13T7;
import X.C13UU;
import X.C14LH;
import X.C1757460vj3;
import X.C1785190wRm;
import X.C1970407gx;
import X.C20017413Dt;
import X.C20042513Nk;
import X.C20044713Og;
import X.C20048813Pv;
import X.C20052413Rf;
import X.C20052813Rj;
import X.C20053013Rl;
import X.C20053513Rq;
import X.C20059013Tt;
import X.C20059413Tx;
import X.C20117813gr;
import X.C469890IOa;
import X.C469900IOb;
import X.InterfaceC1326710kWI;
import X.InterfaceC20045313Om;
import X.InterfaceC20047513Pi;
import X.InterfaceC20053613Rr;
import X.InterfaceC20054213Rx;
import X.InterfaceC791210Uu4;
import Y.ARunnableS163S0000000_40;
import android.app.Application;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.strategy.StrategyCenter;
import com.ss.android.ugc.aweme.video.preload.IPreloader;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTaskInfo;
import com.ss.android.ugc.playerkit.PlayerKitUtils;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.ExtCacheRootPathConfigExp;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.utils.ScreenUtils;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.LoaderEventInfo;
import com.ss.mediakit.net.AVMDLDNSParser;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class EnginePreloader implements IPreloader {
    public static int LJJIIJZLJL = -1;
    public static final String LJJIIZ = IVideoPreloadManager.Type.MediaLoader.getCacheDirName();
    public static volatile String LJJIIZI;
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public boolean LIZLLL;
    public WeakReference<InterfaceC1326710kWI> LJII;
    public C20052413Rf LJIIIIZZ;
    public File LJIIIZ;
    public volatile boolean LJIIJJI;
    public Map<String, String> LJIILL;
    public volatile String LJIJ;
    public final IVideoPreloadConfig LJIJJ;
    public final int LIZJ = PlayerSettingCenter.INSTANCE.getVideoPreloadSize();
    public final List<WeakReference<InterfaceC20053613Rr>> LJ = new CopyOnWriteArrayList();
    public final List<WeakReference<InterfaceC20054213Rx>> LJFF = new CopyOnWriteArrayList();
    public final ConcurrentHashMap<String, C13S1> LJI = new ConcurrentHashMap<>();
    public final Stack<String> LJIIJ = new Stack<>();
    public final Map<String, List<C20117813gr>> LJIIL = Collections.synchronizedMap(new LinkedHashMap<String, List<C20117813gr>>() { // from class: com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, List<C20117813gr>> entry) {
            if (size() > 15) {
                return true;
            }
            return false;
        }
    });
    public final ConcurrentHashMap<String, String> LJIILIIL = new ConcurrentHashMap<>();
    public final ConcurrentLinkedQueue<String> LJIILJJIL = new ConcurrentLinkedQueue<>();
    public double LJIILLIIL = -1.0d;
    public long LJIIZILJ = 0;
    public Map<String, Long> LJIJI = new HashMap();
    public String LJIJJLI = null;
    public String LJIL = null;
    public final C13S5 LJJ = new C13S5(this);
    public final CountDownLatch LJJI = new CountDownLatch(1);
    public final ConcurrentHashMap<String, C20042513Nk> LJJIFFI = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C13OG> LJJII = new ConcurrentHashMap<>();
    public boolean LJJIII = false;
    public Runnable LJJIIJ = new ARunnableS163S0000000_40(6);

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final List<C13UU> LJJJI(SimVideoUrlModel simVideoUrlModel) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final String LJJJJZ() {
        return "engine";
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final C20059013Tt LJJL(SimVideoUrlModel simVideoUrlModel) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final long LJJLIIIJ() {
        return this.LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final File LJJLIIIJJI() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final double LJJLIIIJLLLLLLLZ() {
        return this.LJIILLIIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03e5 A[Catch: all -> 0x0716, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x043f A[Catch: all -> 0x0716, TRY_ENTER, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x055e A[Catch: all -> 0x0716, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x068e A[Catch: all -> 0x0bf9, TRY_ENTER, TryCatch #12 {all -> 0x0bf9, blocks: (B:57:0x014b, B:60:0x0305, B:64:0x0311, B:67:0x0329, B:70:0x0338, B:74:0x0347, B:78:0x0356, B:81:0x0369, B:84:0x037c, B:87:0x038f, B:90:0x03a2, B:93:0x03b5, B:96:0x03c8, B:99:0x03db, B:102:0x03ee, B:106:0x0412, B:113:0x044e, B:116:0x0567, B:120:0x0656, B:125:0x06a1, B:142:0x0719, B:124:0x068e, B:112:0x044b), top: B:356:0x014b }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x06c0 A[Catch: all -> 0x0716, TRY_ENTER, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x078a A[Catch: all -> 0x09bb, TRY_LEAVE, TryCatch #13 {all -> 0x09bb, blocks: (B:149:0x077f, B:151:0x078a, B:162:0x081a, B:165:0x0850, B:168:0x086e, B:171:0x088e, B:174:0x08bc, B:177:0x08cd, B:185:0x08e4, B:189:0x08f8, B:193:0x090d, B:197:0x0920, B:199:0x0933, B:200:0x093b, B:202:0x0945, B:203:0x094d, B:205:0x0957, B:207:0x0962, B:208:0x0965, B:210:0x0970, B:212:0x0983, B:213:0x098b, B:215:0x0999, B:216:0x09a1, B:218:0x09a7, B:220:0x09ad, B:221:0x09b0), top: B:358:0x077f }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x081a A[Catch: all -> 0x09bb, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x09bb, blocks: (B:149:0x077f, B:151:0x078a, B:162:0x081a, B:165:0x0850, B:168:0x086e, B:171:0x088e, B:174:0x08bc, B:177:0x08cd, B:185:0x08e4, B:189:0x08f8, B:193:0x090d, B:197:0x0920, B:199:0x0933, B:200:0x093b, B:202:0x0945, B:203:0x094d, B:205:0x0957, B:207:0x0962, B:208:0x0965, B:210:0x0970, B:212:0x0983, B:213:0x098b, B:215:0x0999, B:216:0x09a1, B:218:0x09a7, B:220:0x09ad, B:221:0x09b0), top: B:358:0x077f }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0850 A[Catch: all -> 0x09bb, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x09bb, blocks: (B:149:0x077f, B:151:0x078a, B:162:0x081a, B:165:0x0850, B:168:0x086e, B:171:0x088e, B:174:0x08bc, B:177:0x08cd, B:185:0x08e4, B:189:0x08f8, B:193:0x090d, B:197:0x0920, B:199:0x0933, B:200:0x093b, B:202:0x0945, B:203:0x094d, B:205:0x0957, B:207:0x0962, B:208:0x0965, B:210:0x0970, B:212:0x0983, B:213:0x098b, B:215:0x0999, B:216:0x09a1, B:218:0x09a7, B:220:0x09ad, B:221:0x09b0), top: B:358:0x077f }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x086e A[Catch: all -> 0x09bb, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x09bb, blocks: (B:149:0x077f, B:151:0x078a, B:162:0x081a, B:165:0x0850, B:168:0x086e, B:171:0x088e, B:174:0x08bc, B:177:0x08cd, B:185:0x08e4, B:189:0x08f8, B:193:0x090d, B:197:0x0920, B:199:0x0933, B:200:0x093b, B:202:0x0945, B:203:0x094d, B:205:0x0957, B:207:0x0962, B:208:0x0965, B:210:0x0970, B:212:0x0983, B:213:0x098b, B:215:0x0999, B:216:0x09a1, B:218:0x09a7, B:220:0x09ad, B:221:0x09b0), top: B:358:0x077f }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x088e A[Catch: all -> 0x09bb, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x09bb, blocks: (B:149:0x077f, B:151:0x078a, B:162:0x081a, B:165:0x0850, B:168:0x086e, B:171:0x088e, B:174:0x08bc, B:177:0x08cd, B:185:0x08e4, B:189:0x08f8, B:193:0x090d, B:197:0x0920, B:199:0x0933, B:200:0x093b, B:202:0x0945, B:203:0x094d, B:205:0x0957, B:207:0x0962, B:208:0x0965, B:210:0x0970, B:212:0x0983, B:213:0x098b, B:215:0x0999, B:216:0x09a1, B:218:0x09a7, B:220:0x09ad, B:221:0x09b0), top: B:358:0x077f }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x08bc A[Catch: all -> 0x09bb, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x09bb, blocks: (B:149:0x077f, B:151:0x078a, B:162:0x081a, B:165:0x0850, B:168:0x086e, B:171:0x088e, B:174:0x08bc, B:177:0x08cd, B:185:0x08e4, B:189:0x08f8, B:193:0x090d, B:197:0x0920, B:199:0x0933, B:200:0x093b, B:202:0x0945, B:203:0x094d, B:205:0x0957, B:207:0x0962, B:208:0x0965, B:210:0x0970, B:212:0x0983, B:213:0x098b, B:215:0x0999, B:216:0x09a1, B:218:0x09a7, B:220:0x09ad, B:221:0x09b0), top: B:358:0x077f }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x090b  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0920 A[Catch: all -> 0x09bb, TRY_ENTER, TryCatch #13 {all -> 0x09bb, blocks: (B:149:0x077f, B:151:0x078a, B:162:0x081a, B:165:0x0850, B:168:0x086e, B:171:0x088e, B:174:0x08bc, B:177:0x08cd, B:185:0x08e4, B:189:0x08f8, B:193:0x090d, B:197:0x0920, B:199:0x0933, B:200:0x093b, B:202:0x0945, B:203:0x094d, B:205:0x0957, B:207:0x0962, B:208:0x0965, B:210:0x0970, B:212:0x0983, B:213:0x098b, B:215:0x0999, B:216:0x09a1, B:218:0x09a7, B:220:0x09ad, B:221:0x09b0), top: B:358:0x077f }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x09be A[Catch: all -> 0x0bf7, TRY_ENTER, TryCatch #11 {all -> 0x0bf7, blocks: (B:146:0x076f, B:152:0x078f, B:156:0x07b9, B:160:0x07cd, B:163:0x0824, B:166:0x085d, B:169:0x087a, B:172:0x08a2, B:175:0x08c5, B:186:0x08e6, B:190:0x08fb, B:194:0x0910, B:224:0x09be, B:145:0x0767, B:143:0x075b), top: B:343:0x075b, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0a10 A[Catch: all -> 0x0a16, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x0a16, blocks: (B:233:0x09ef, B:235:0x09f5, B:240:0x0a10), top: B:351:0x09ef }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0a19 A[Catch: all -> 0x0b61, TRY_ENTER, TryCatch #0 {all -> 0x0b61, blocks: (B:238:0x0a06, B:244:0x0a1e, B:243:0x0a19), top: B:333:0x0a06 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0a50 A[Catch: all -> 0x0ba5, TryCatch #4 {all -> 0x0ba5, blocks: (B:296:0x0b77, B:299:0x0b86, B:300:0x0b8b, B:303:0x0b9c, B:245:0x0a3a, B:247:0x0a50, B:249:0x0a5b, B:251:0x0a61, B:252:0x0a65, B:254:0x0a71, B:258:0x0a7a, B:259:0x0a9d, B:261:0x0aac, B:264:0x0ab8, B:265:0x0ac1, B:267:0x0acf, B:268:0x0ad7, B:270:0x0add, B:272:0x0aeb, B:273:0x0af5, B:275:0x0afb, B:277:0x0b0e, B:278:0x0b16, B:280:0x0b24, B:281:0x0b2c, B:283:0x0b32, B:285:0x0b38, B:286:0x0b3b, B:288:0x0b45, B:289:0x0b4d), top: B:341:0x0a3a }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0aac A[Catch: all -> 0x0ba5, TRY_LEAVE, TryCatch #4 {all -> 0x0ba5, blocks: (B:296:0x0b77, B:299:0x0b86, B:300:0x0b8b, B:303:0x0b9c, B:245:0x0a3a, B:247:0x0a50, B:249:0x0a5b, B:251:0x0a61, B:252:0x0a65, B:254:0x0a71, B:258:0x0a7a, B:259:0x0a9d, B:261:0x0aac, B:264:0x0ab8, B:265:0x0ac1, B:267:0x0acf, B:268:0x0ad7, B:270:0x0add, B:272:0x0aeb, B:273:0x0af5, B:275:0x0afb, B:277:0x0b0e, B:278:0x0b16, B:280:0x0b24, B:281:0x0b2c, B:283:0x0b32, B:285:0x0b38, B:286:0x0b3b, B:288:0x0b45, B:289:0x0b4d), top: B:341:0x0a3a }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0add A[Catch: all -> 0x0ba5, TryCatch #4 {all -> 0x0ba5, blocks: (B:296:0x0b77, B:299:0x0b86, B:300:0x0b8b, B:303:0x0b9c, B:245:0x0a3a, B:247:0x0a50, B:249:0x0a5b, B:251:0x0a61, B:252:0x0a65, B:254:0x0a71, B:258:0x0a7a, B:259:0x0a9d, B:261:0x0aac, B:264:0x0ab8, B:265:0x0ac1, B:267:0x0acf, B:268:0x0ad7, B:270:0x0add, B:272:0x0aeb, B:273:0x0af5, B:275:0x0afb, B:277:0x0b0e, B:278:0x0b16, B:280:0x0b24, B:281:0x0b2c, B:283:0x0b32, B:285:0x0b38, B:286:0x0b3b, B:288:0x0b45, B:289:0x0b4d), top: B:341:0x0a3a }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0afb A[Catch: all -> 0x0ba5, TryCatch #4 {all -> 0x0ba5, blocks: (B:296:0x0b77, B:299:0x0b86, B:300:0x0b8b, B:303:0x0b9c, B:245:0x0a3a, B:247:0x0a50, B:249:0x0a5b, B:251:0x0a61, B:252:0x0a65, B:254:0x0a71, B:258:0x0a7a, B:259:0x0a9d, B:261:0x0aac, B:264:0x0ab8, B:265:0x0ac1, B:267:0x0acf, B:268:0x0ad7, B:270:0x0add, B:272:0x0aeb, B:273:0x0af5, B:275:0x0afb, B:277:0x0b0e, B:278:0x0b16, B:280:0x0b24, B:281:0x0b2c, B:283:0x0b32, B:285:0x0b38, B:286:0x0b3b, B:288:0x0b45, B:289:0x0b4d), top: B:341:0x0a3a }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0b45 A[Catch: all -> 0x0ba5, TryCatch #4 {all -> 0x0ba5, blocks: (B:296:0x0b77, B:299:0x0b86, B:300:0x0b8b, B:303:0x0b9c, B:245:0x0a3a, B:247:0x0a50, B:249:0x0a5b, B:251:0x0a61, B:252:0x0a65, B:254:0x0a71, B:258:0x0a7a, B:259:0x0a9d, B:261:0x0aac, B:264:0x0ab8, B:265:0x0ac1, B:267:0x0acf, B:268:0x0ad7, B:270:0x0add, B:272:0x0aeb, B:273:0x0af5, B:275:0x0afb, B:277:0x0b0e, B:278:0x0b16, B:280:0x0b24, B:281:0x0b2c, B:283:0x0b32, B:285:0x0b38, B:286:0x0b3b, B:288:0x0b45, B:289:0x0b4d), top: B:341:0x0a3a }] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0b77 A[Catch: all -> 0x0ba5, TRY_ENTER, TryCatch #4 {all -> 0x0ba5, blocks: (B:296:0x0b77, B:299:0x0b86, B:300:0x0b8b, B:303:0x0b9c, B:245:0x0a3a, B:247:0x0a50, B:249:0x0a5b, B:251:0x0a61, B:252:0x0a65, B:254:0x0a71, B:258:0x0a7a, B:259:0x0a9d, B:261:0x0aac, B:264:0x0ab8, B:265:0x0ac1, B:267:0x0acf, B:268:0x0ad7, B:270:0x0add, B:272:0x0aeb, B:273:0x0af5, B:275:0x0afb, B:277:0x0b0e, B:278:0x0b16, B:280:0x0b24, B:281:0x0b2c, B:283:0x0b32, B:285:0x0b38, B:286:0x0b3b, B:288:0x0b45, B:289:0x0b4d), top: B:341:0x0a3a }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0b9c A[Catch: all -> 0x0ba5, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0ba5, blocks: (B:296:0x0b77, B:299:0x0b86, B:300:0x0b8b, B:303:0x0b9c, B:245:0x0a3a, B:247:0x0a50, B:249:0x0a5b, B:251:0x0a61, B:252:0x0a65, B:254:0x0a71, B:258:0x0a7a, B:259:0x0a9d, B:261:0x0aac, B:264:0x0ab8, B:265:0x0ac1, B:267:0x0acf, B:268:0x0ad7, B:270:0x0add, B:272:0x0aeb, B:273:0x0af5, B:275:0x0afb, B:277:0x0b0e, B:278:0x0b16, B:280:0x0b24, B:281:0x0b2c, B:283:0x0b32, B:285:0x0b38, B:286:0x0b3b, B:288:0x0b45, B:289:0x0b4d), top: B:341:0x0a3a }] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0be4 A[Catch: all -> 0x0bf3, TryCatch #7 {all -> 0x0bf3, blocks: (B:307:0x0bdf, B:309:0x0be4, B:310:0x0be9), top: B:347:0x0bdf }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0c35  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02f6 A[Catch: all -> 0x0716, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0320 A[Catch: all -> 0x0716, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x032f A[Catch: all -> 0x0716, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0360 A[Catch: all -> 0x0716, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0373 A[Catch: all -> 0x0716, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0386 A[Catch: all -> 0x0716, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0399 A[Catch: all -> 0x0716, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03ac A[Catch: all -> 0x0716, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03bf A[Catch: all -> 0x0716, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03d2 A[Catch: all -> 0x0716, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x0716, blocks: (B:53:0x013d, B:59:0x02f6, B:63:0x030e, B:66:0x0320, B:69:0x032f, B:73:0x0344, B:77:0x0353, B:80:0x0360, B:83:0x0373, B:86:0x0386, B:89:0x0399, B:92:0x03ac, B:95:0x03bf, B:98:0x03d2, B:101:0x03e5, B:105:0x040f, B:108:0x043f, B:110:0x0446, B:115:0x055e, B:122:0x0688, B:127:0x06c0, B:129:0x06c8, B:131:0x06d4, B:132:0x06df, B:134:0x06e7, B:136:0x06f3, B:137:0x06fe, B:139:0x0706), top: B:353:0x013d }] */
    /* JADX WARN: Type inference failed for: r0v540 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII() {
        /*
            Method dump skipped, instructions count: 3147
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader.LJII():boolean");
    }

    public static void LJLJL() {
        C20059413Tx.LIZIZ().isDebug();
    }

    public static void LJLJLJ() {
        C20059413Tx.LIZIZ().isDebug();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final int LJJIII() {
        return TTVideoEngine.getPreloadRunningTask();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJIL() {
        this.LJJI.countDown();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJJJ() {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIJL();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJJI() {
        LJJIJIIJIL(this.LJIJJ.getExperiment().EnginePreloaderConcurrentNumExperiment());
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void cancelAll() {
        LJLJL();
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void clearCache() {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIJIL(false);
    }

    public final String LJJZZIII() {
        String strLJL = LJL();
        if (strLJL == null) {
            return null;
        }
        File file = new File(strLJL, LJJIIZ);
        if (!file.exists()) {
            file.mkdirs();
        }
        this.LJIIIZ = file;
        return file.getAbsolutePath();
    }

    public final int LJLI() {
        int i;
        int averageSpeedInKBps = this.LJIJJ.getSpeedManager().getAverageSpeedInKBps();
        if (averageSpeedInKBps <= 0.0d && (i = LJJIIJZLJL) > 0) {
            averageSpeedInKBps = i;
        }
        LJJIIJZLJL = averageSpeedInKBps;
        return averageSpeedInKBps;
    }

    public static void LJLJJLL() {
        if (PlayerSettingCenter.INSTANCE.isUseQuickQueryCache()) {
            C20044713Og.LIZ().LJ(new InterfaceC20045313Om() { // from class: X.13RU
                @Override // X.InterfaceC20045313Om
                public final Object apply(Object obj) {
                    String str = (String) obj;
                    int i = EnginePreloader.LJJIIJZLJL;
                    return new C13QM(str, 0L, TTVideoEngine.tryQuickQueryCacheFileSize(str));
                }
            });
        } else {
            C20044713Og.LIZ().LJ(new InterfaceC20045313Om() { // from class: X.13RV
                @Override // X.InterfaceC20045313Om
                public final Object apply(Object obj) {
                    String str = (String) obj;
                    int i = EnginePreloader.LJJIIJZLJL;
                    int i2 = DataLoaderHelper.LJJLIL;
                    DataLoaderHelper.DataLoaderCacheInfo dataLoaderCacheInfoLJJJ = C0IQ1.LIZ.LJJJ(str);
                    if (dataLoaderCacheInfoLJJJ == null) {
                        return new C13QM(str, 0L, 0L);
                    }
                    return new C13QM(str, dataLoaderCacheInfoLJJJ.mMediaSize, dataLoaderCacheInfoLJJJ.mCacheSizeFromZero);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJLIIIIJ() {
        if (this.LJJIII) {
            return;
        }
        HashMap map = new HashMap();
        C1241740iJF.LIZ.getClass();
        map.put("deviceid", C20048813Pv.LIZ().getAppLog().getServerDeviceId());
        map.put("appname", C20059413Tx.LIZIZ().getAppName());
        map.put("appid", Integer.valueOf(C20059413Tx.LIZIZ().getAppID()));
        map.put("appversion", C20059413Tx.LIZIZ().getAppVersion());
        map.put("screen_width", Integer.valueOf(ScreenUtils.LIZ(C20059413Tx.LIZ)));
        map.put("screen_height", Integer.valueOf(ScreenUtils.getScreenHeight(C20059413Tx.LIZ)));
        TTVideoEngine.setAppInfo(C20059413Tx.LIZ, map);
        this.LJJIII = true;
    }

    public final String LJL() {
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            return this.LJIJJLI;
        }
        Application application = C20059413Tx.LIZ;
        if (application == null) {
            return null;
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(application);
        if (PlayerSettingCenter.INSTANCE.getMdlCachePathUseSdcard()) {
            if (C20059413Tx.LIZIZ().isDebug()) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = C1785190wRm.LIZIZ(application);
            }
            if (TextUtils.equals("playback_simulator_test", C20059413Tx.LIZIZ().getChannel())) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = C1785190wRm.LIZIZ(application);
            }
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir == null) {
            return null;
        }
        String absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getAbsolutePath();
        this.LJIJJLI = absolutePath;
        return absolutePath;
    }

    public final String LJLILLLLZI() {
        if (!TextUtils.isEmpty(this.LJIL)) {
            return this.LJIL;
        }
        Application application = C20059413Tx.LIZ;
        if (application == null) {
            return null;
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application);
        if (PlayerSettingCenter.INSTANCE.getMdlCachePathUseSdcard()) {
            if (C20059413Tx.LIZIZ().isDebug()) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(application, null);
            }
            if (TextUtils.equals("playback_simulator_test", C20059413Tx.LIZIZ().getChannel())) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(application, null);
            }
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application)) == null) {
            return null;
        }
        String absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
        this.LJIL = absolutePath;
        return absolutePath;
    }

    public final void LJLLILLLL() {
        List<C1757460vj3> listEngineStaticOptionList = this.LJIJJ.getExperiment().engineStaticOptionList();
        if (listEngineStaticOptionList != null && listEngineStaticOptionList.size() > 0) {
            for (C1757460vj3 c1757460vj3 : listEngineStaticOptionList) {
                Object obj = c1757460vj3.LIZIZ;
                if (obj != null) {
                    try {
                        int i = c1757460vj3.LIZJ;
                        if (i == 1) {
                            TTVideoEngine.setIntValue(c1757460vj3.LIZ, ((Integer) obj).intValue());
                        } else if (i == 2) {
                            TTVideoEngine.setLongValue(c1757460vj3.LIZ, ((Long) obj).longValue());
                        } else if (i == 4) {
                            TTVideoEngine.setStringValue(c1757460vj3.LIZ, (String) obj);
                        } else if (i == 5) {
                            TTVideoEngine.setStringValue(c1757460vj3.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) obj));
                        } else if (i == 6) {
                            TTVideoEngine.setStringValue(c1757460vj3.LIZ, ((JSONArray) obj).toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.eng2.eng4", "sesta3opt5", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    public final void LJLLJ() {
        this.LJIJJ.getSpeedManager().LIZIZ();
        if (this.LJIJJ.isDashABREnabled()) {
            TTVideoEngine.setDefaultABRAlgorithm(this.LJIJJ.getExperiment().PlayerAbABRAlgoExp());
            TTVideoEngine.startSpeedPredictor(this.LJIJJ.getExperiment().PlayerAbABRSpeedPredictAlgoExp(), this.LJIJJ.getExperiment().PlayerAbABRSpeedPredictTimeIntervalExp(), this.LJIJJ.getExperiment().getPreloaderExpModel().LJIIZILJ, this.LJIJJ.getExperiment().getPreloaderExpModel().LJIJ);
        }
    }

    public EnginePreloader() {
        C1241740iJF.LIZ.getClass();
        this.LJIJJ = C20048813Pv.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<String[], long[]> LJJZ() {
        long sizeMB;
        boolean z;
        ExtCacheRootPathConfigExp extCacheRootPathConfigExp;
        Map<String, Boolean> removeOldRootPath;
        File[] fileArrListFiles;
        String strLJLILLLLZI;
        HashMap map = new HashMap();
        ExCacheDir[] exCacheDirArrValues = ExCacheDir.values();
        int length = exCacheDirArrValues.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            String absolutePath = null;
            if (i2 >= length) {
                break;
            }
            ExCacheDir exCacheDir = exCacheDirArrValues[i2];
            if (exCacheDir != null && !TextUtils.isEmpty(exCacheDir.getCacheDir())) {
                Long l = this.LJIJJ.getExperiment().getExCacheDirSizeConfig().get(exCacheDir.getCacheDir());
                if (l != null && l.longValue() > 0) {
                    sizeMB = l.longValue();
                } else {
                    sizeMB = exCacheDir.getSizeMB();
                }
            } else {
                sizeMB = -1;
            }
            boolean z2 = !TextUtils.isEmpty(exCacheDir.getCacheDir());
            if (sizeMB > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z2 && z) {
                String strLJJZZI = LJJZZI(exCacheDir);
                map.put(strLJJZZI, Long.valueOf(sizeMB));
                if (!TextUtils.isEmpty(exCacheDir.getCacheDir())) {
                    if (C20017413Dt.LIZIZ(exCacheDir) == 1) {
                        strLJLILLLLZI = LJL();
                    } else {
                        strLJLILLLLZI = LJLILLLLZI();
                    }
                    File file = new File(strLJLILLLLZI, exCacheDir.getCacheDir());
                    if (PlayerSettingCenter.isEnableEnginePreloaderOpt().booleanValue()) {
                        if (file.exists() && file.isDirectory()) {
                            absolutePath = file.getAbsolutePath();
                        }
                    } else {
                        if (!file.isDirectory()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                        if (file.exists()) {
                            absolutePath = file.getAbsolutePath();
                        }
                    }
                }
                if (!TextUtils.isEmpty(absolutePath) && !absolutePath.equals(strLJJZZI)) {
                    if (!TextUtils.isEmpty(exCacheDir.getCacheDir()) && (extCacheRootPathConfigExp = PlayerSettingCenter.INSTANCE.getExtCacheRootPathConfigExp()) != null && (removeOldRootPath = extCacheRootPathConfigExp.getRemoveOldRootPath()) != null && removeOldRootPath.containsKey(exCacheDir.getCacheDir()) && removeOldRootPath.get(exCacheDir.getCacheDir()).booleanValue()) {
                        if (!TextUtils.isEmpty(absolutePath)) {
                            File file2 = new File(absolutePath);
                            if (file2.exists() && file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null) {
                                for (File file3 : fileArrListFiles) {
                                    if (file3.isDirectory()) {
                                        C1785190wRm.LIZLLL(file3);
                                    } else {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                                    }
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            }
                        }
                    } else {
                        map.put(absolutePath, Long.valueOf(sizeMB));
                    }
                }
            }
            i2++;
        }
        if (map.size() <= 0) {
            return null;
        }
        this.LJIJI = map;
        String[] strArr = new String[map.size()];
        long[] jArr = new long[map.size()];
        for (Map.Entry entry : map.entrySet()) {
            strArr[i] = entry.getKey();
            jArr[i] = ((Long) entry.getValue()).longValue() * Config.DEFAULT_MAX_FILE_LENGTH;
            i++;
        }
        return new Pair<>(strArr, jArr);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJLZIJ(C13S6 c13s6) {
        this.LJJIIJ = c13s6;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIIIIZZ(String str) {
        TTVideoEngine.setAlgorithmJson(31013, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIILJJIL(String str) {
        TTVideoEngine.setAlgorithmJson(31002, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIILL(InterfaceC1326710kWI interfaceC1326710kWI) {
        this.LJII = new WeakReference<>(interfaceC1326710kWI);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJ(String str) {
        TTVideoEngine.setAlgorithmJson(StrategyCenter.ALGO_CONFIG_STRING_SMART_RANGE_REQUEST, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJI(String str) {
        this.LJI.remove(str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJIIJZLJL(String str) {
        TTVideoEngine.businessEvent(31202, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJIIZ(String str) {
        TTVideoEngine.businessEvent(31201, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJIJIIJIL(int i) {
        TTVideoEngine.setIntValue(11, i);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJIL(String str) {
        TTVideoEngine.businessEvent(StrategyCenter.SMART_RANGE_REQUEST_LABEL, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJLI(String str) {
        TTVideoEngine.setAlgorithmJson(31003, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final int LJJLJ(int i) {
        return TTVideoEngine.getIODemandLevel(i);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIILLIIL(Map<String, String> map) {
        if (this.LIZ) {
            LJLLI(map);
        } else {
            this.LJIILL = map;
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final long LJJIJIIJI(String str) {
        int i = DataLoaderHelper.LJJLIL;
        if (C0IQ1.LIZ != null) {
            return LJLJI(str);
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final long LJJIZ(String str) {
        int i = DataLoaderHelper.LJJLIL;
        C13RY c13ryLJJII = C0IQ1.LIZ.LJJII(str);
        if (c13ryLJJII != null) {
            return c13ryLJJII.LIZIZ;
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJJ(C1326720kWJ c1326720kWJ) {
        WeakReference<InterfaceC1326710kWI> weakReference = this.LJII;
        if (weakReference != null && weakReference.get() == c1326720kWJ) {
            this.LJII = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJLIIJ(int i) {
        int i2 = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIJIIJIL(this.LJIIIZ.getAbsolutePath(), i);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void updateAppState(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        TTVideoEngine.businessEvent(1001, i);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIIIZ(String str) {
        TTVideoEngine.businessEvent(StrategyCenter.APP_DASP_FEATURE, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DASP-SL] [businessEvent] sample signal notify :");
        sb.append(str);
        SimRadar.keyScan("DASP", StringBuilderCache.release(sb), new Object[0]);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIILIIL(String str) {
        TTVideoEngine.businessEvent(31226, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DASP-SL] [businessEvent] realtime signal notify :");
        sb.append(str);
        SimRadar.keyScan("DASP", StringBuilderCache.release(sb), new Object[0]);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJIIJ(String str) {
        TTVideoEngine.businessEvent(31224, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DASP-SL] [businessEvent] play signal notify :");
        sb.append(str);
        SimRadar.keyScan("DASP", StringBuilderCache.release(sb), new Object[0]);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final int LJJJJZI(SimVideoUrlModel simVideoUrlModel) {
        long jLJLJI;
        if (simVideoUrlModel == null) {
            return 0;
        }
        String bitRatedRatioUri = simVideoUrlModel.getBitRatedRatioUri();
        if (!TextUtils.isEmpty(simVideoUrlModel.getDashVideoId())) {
            jLJLJI = LJLJJI(simVideoUrlModel);
        } else {
            jLJLJI = LJLJI(bitRatedRatioUri);
        }
        return (int) jLJLJI;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJLIIIJILLIZJL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelAll with flag:");
        sb.append(i);
        StringBuilderCache.release(sb);
        LJLJL();
        if ((i & 1) != 0) {
            int i2 = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJLIIIJLJLI(String str) {
        if (!TextUtils.isEmpty(str) && this.LJIIJJI) {
            int i = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJLIIIJ(str);
        }
    }

    public static void LJIIZILJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (PlayerSettingCenter.getForceCleanCanche()) {
                TTVideoEngine.forceRemoveCacheFile(str);
            } else {
                TTVideoEngine.removeCacheFile(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.eng2.eng4", "cle1cafi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LIZLLL(InterfaceC20054213Rx interfaceC20054213Rx) {
        Iterator it = ((CopyOnWriteArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference.get() == interfaceC20054213Rx) {
                ((CopyOnWriteArrayList) this.LJFF).remove(reference);
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJFF(InterfaceC20053613Rr interfaceC20053613Rr) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference.get() == interfaceC20053613Rr) {
                arrayList.add(reference);
            }
        }
        ((CopyOnWriteArrayList) this.LJ).removeAll(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJIFFI(SimVideoUrlModel simVideoUrlModel) {
        String dashVideoId;
        if (simVideoUrlModel != null) {
            if (TextUtils.isEmpty(simVideoUrlModel.getDashVideoId())) {
                dashVideoId = simVideoUrlModel.getBitRatedRatioUri();
            } else {
                dashVideoId = simVideoUrlModel.getDashVideoId();
            }
            if (simVideoUrlModel.hasValidDash() && PlayerSettingCenter.getEnableFixDashPreloadCancelEntrance()) {
                int i = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJIJ(dashVideoId);
            } else {
                int i2 = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJIIZI(dashVideoId);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final C20117813gr LJJII(SimVideoUrlModel simVideoUrlModel) {
        String dashVideoId;
        List<C20117813gr> list;
        if (TextUtils.isEmpty(simVideoUrlModel.getDashVideoId())) {
            dashVideoId = simVideoUrlModel.getBitRatedRatioUri();
        } else {
            dashVideoId = simVideoUrlModel.getDashVideoId();
        }
        if (!TextUtils.isEmpty(dashVideoId) && this.LJIIL.containsKey(dashVideoId) && (list = this.LJIIL.get(dashVideoId)) != null && list.size() > 0) {
            return list.get(list.size() - 1);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJIJLIJ(InterfaceC20053613Rr interfaceC20053613Rr) {
        Iterator it = ((CopyOnWriteArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            if (((Reference) it.next()).get() == interfaceC20053613Rr) {
                return;
            }
        }
        ((CopyOnWriteArrayList) this.LJ).add(new WeakReference(interfaceC20053613Rr));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJJIZL(InterfaceC20054213Rx interfaceC20054213Rx) {
        Iterator it = ((CopyOnWriteArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            if (((Reference) it.next()).get() == interfaceC20054213Rx) {
                return;
            }
        }
        ((CopyOnWriteArrayList) this.LJFF).add(new WeakReference(interfaceC20054213Rx));
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJJLI(String str) {
        if (PlayerSettingCenter.INSTANCE.getMoveSceneOpt() && !TextUtils.isEmpty(str) && (this.LJIIJ.isEmpty() || !str.equals(this.LJIIJ.peek()))) {
            this.LJIIJ.remove(str);
            this.LJIIJ.push(str);
        }
        C469890IOa.LIZ.LIZIZ(str);
    }

    public final String LJJZZI(ExCacheDir exCacheDir) {
        String strLJL;
        if (exCacheDir != null && !TextUtils.isEmpty(exCacheDir.getCacheDir())) {
            if (C20017413Dt.LIZIZ(exCacheDir) == 1) {
                strLJL = LJLILLLLZI();
            } else {
                strLJL = LJL();
            }
            File file = new File(strLJL, exCacheDir.getCacheDir());
            if (!file.isDirectory()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final String LJIJJLI(SimVideoUrlModel simVideoUrlModel) {
        String bitRatedRatioUri;
        C13QJ c13qjLIZLLL;
        String str = "";
        if (simVideoUrlModel == null) {
            return "";
        }
        if (simVideoUrlModel.getHitBitrate() != null || (c13qjLIZLLL = C20044713Og.LIZ().LIZLLL(simVideoUrlModel, ICacheManager.CacheMode.FromDisk)) == null) {
            bitRatedRatioUri = "";
        } else {
            bitRatedRatioUri = c13qjLIZLLL.key();
        }
        if (TextUtils.isEmpty(bitRatedRatioUri)) {
            bitRatedRatioUri = simVideoUrlModel.getBitRatedRatioUri();
        }
        int i = DataLoaderHelper.LJJLIL;
        C13RY c13ryLJJII = C0IQ1.LIZ.LJJII(bitRatedRatioUri);
        if (c13ryLJJII != null) {
            str = c13ryLJJII.LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cache key = ");
        sb.append(bitRatedRatioUri);
        sb.append(",cache path = ");
        sb.append(str);
        StringBuilderCache.release(sb);
        LJLJLJ();
        return str;
    }

    public final boolean LJJIJ(String str) {
        boolean z;
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter.getOpenSrForAllScene()) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (playerSettingCenter.getFixFeedPreloadSrConfig() && (str.contains("feed") || str.contains("scene_home_page"))) {
            z = true;
        } else {
            z = false;
        }
        if (str.contains("feed") || z) {
            if (PlayerSettingCenter.getPreloadSRIgnoreConsider() || this.LJIJJ.getExperiment().enableSuperResolution()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJJJL(String str) {
        C0IOZ c0ioz = C469890IOa.LIZ;
        if (!TextUtils.isEmpty(str)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("destroy scene ");
                sb.append(str);
                TTVideoEngineLog.i("PreloadConfig", StringBuilderCache.release(sb));
            }
            int i = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.getClass();
            C0IOV.LIZ.LJIIIZ().destroyScene(str);
            String str2 = c0ioz.LIZ;
            if (str2 != null && str2.equals(str)) {
                c0ioz.LIZ = null;
            }
        }
        if (PlayerSettingCenter.INSTANCE.getMoveSceneOpt() && !TextUtils.isEmpty(str)) {
            this.LJIIJ.remove(str);
            if (this.LJIIJ.isEmpty()) {
                return;
            }
            String strPeek = this.LJIIJ.peek();
            if (!TextUtils.isEmpty(strPeek)) {
                C1232350i46.LIZ.LJI(strPeek);
                c0ioz.LIZIZ(strPeek);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final long LJJLIIIJJIZ(String str) {
        long downloadCount = -1;
        if (!TextUtils.isEmpty(str)) {
            int i = DataLoaderHelper.LJJLIL;
            DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
            if (dataLoaderHelper.LIZJ == 0 && !TextUtils.isEmpty(str)) {
                dataLoaderHelper.LJJIFFI.LIZJ(1);
                try {
                    try {
                        AVMDLDataLoader aVMDLDataLoader = dataLoaderHelper.LJIIIZ;
                        if (aVMDLDataLoader != null) {
                            downloadCount = aVMDLDataLoader.getDownloadCount(str);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "gdowcoubvid2", "java/lang/Exception", ProfileManager.VERSION);
                        TTVideoEngineLog.d("DataLoaderHelper", O.C("get download count failed:", e.toString()));
                    }
                    return downloadCount;
                } finally {
                    dataLoaderHelper.LJJIFFI.LJFF(1);
                }
            }
        }
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final long LJJLIIIJL(SimVideoUrlModel simVideoUrlModel) {
        String fileHash;
        if (simVideoUrlModel.hasDashBitrateAndSelectAsMp4()) {
            SimBitRate hitDashVideoBitrate = simVideoUrlModel.getHitDashVideoBitrate();
            SimAudioBitrate hitDashAudioBitrate = simVideoUrlModel.getHitDashAudioBitrate();
            String str = "";
            if (hitDashVideoBitrate == null || hitDashVideoBitrate.getPlayAddr() == null) {
                fileHash = "";
            } else {
                fileHash = hitDashVideoBitrate.getPlayAddr().getFileHash();
            }
            if (hitDashAudioBitrate != null && hitDashAudioBitrate.getAudioMeta() != null) {
                str = hitDashAudioBitrate.getAudioMeta().LJIILL;
            }
            if (!TextUtils.isEmpty(fileHash) || !TextUtils.isEmpty(str)) {
                int i = DataLoaderHelper.LJJLIL;
                DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
                C13RY c13ryLJJII = dataLoaderHelper.LJJII(fileHash);
                C13RY c13ryLJJII2 = dataLoaderHelper.LJJII(str);
                if (c13ryLJJII != null && c13ryLJJII2 != null) {
                    return c13ryLJJII.LIZIZ + c13ryLJJII2.LIZIZ;
                }
                return -1L;
            }
            return -1L;
        }
        return -1L;
    }

    public final C13OG LJLIIIL(SimVideoUrlModel simVideoUrlModel) {
        C13OG c13og;
        if (this.LJIJJ == null || simVideoUrlModel == null) {
            return null;
        }
        if (!TextUtils.isEmpty(simVideoUrlModel.getSourceId()) && (c13og = this.LJJII.get(simVideoUrlModel.getSourceId())) != null) {
            return c13og;
        }
        InterfaceC20047513Pi interfaceC20047513PiCreateVideoUrlProcessor = this.LJIJJ.createVideoUrlProcessor();
        if (interfaceC20047513PiCreateVideoUrlProcessor == null || !simVideoUrlModel.hasValidDash()) {
            return null;
        }
        C13OA c13oa = new C13OA();
        c13oa.LIZ = simVideoUrlModel;
        c13oa.LIZLLL = new C13R4(DashPlayHelper.LIZIZ(simVideoUrlModel.getDashVideoInfo()));
        c13oa.LIZIZ = false;
        c13oa.LIZJ = PlayerSettingCenter.INSTANCE.getOpenSrForAllScene();
        c13oa.LJI = SessionManager.LJJIIZ.LJJIIJZLJL;
        c13oa.LJII = 2;
        C13OG c13ogLIZJ = interfaceC20047513PiCreateVideoUrlProcessor.LIZJ(c13oa);
        if (c13ogLIZJ == null) {
            return null;
        }
        if (!TextUtils.isEmpty(simVideoUrlModel.getSourceId())) {
            this.LJJII.put(simVideoUrlModel.getSourceId(), c13ogLIZJ);
        }
        return c13ogLIZJ;
    }

    public final long LJLJI(String str) {
        C13RY c13ryLJJII;
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (!playerSettingCenter.getEnableUseNewGetCacheMethod() && !this.LJIJJ.getExperiment().enableUseNewGetCacheMethod()) {
            if (playerSettingCenter.isUseTryLockForCacheInfo() && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                int i = DataLoaderHelper.LJJLIL;
                c13ryLJJII = C0IQ1.LIZ.LJJIII(str, playerSettingCenter.getTryLockTimeoutForCacheInfo(), TimeUnit.MILLISECONDS);
            } else {
                int i2 = DataLoaderHelper.LJJLIL;
                c13ryLJJII = C0IQ1.LIZ.LJJII(str);
            }
            if (c13ryLJJII != null) {
                j = c13ryLJJII.LIZJ;
            }
            return (int) j;
        }
        int i3 = DataLoaderHelper.LJJLIL;
        return C0IQ1.LIZ.LJJZ(str);
    }

    public final C20042513Nk LJLJJL(SimVideoUrlModel simVideoUrlModel) {
        C20042513Nk c20042513NkLIZLLL;
        C20042513Nk c20042513Nk;
        if (this.LJIJJ != null && simVideoUrlModel != null) {
            if (!TextUtils.isEmpty(simVideoUrlModel.getSourceId()) && (c20042513Nk = this.LJJIFFI.get(simVideoUrlModel.getSourceId())) != null) {
                return c20042513Nk;
            }
            InterfaceC20047513Pi interfaceC20047513PiCreateVideoUrlProcessor = this.LJIJJ.createVideoUrlProcessor();
            if (interfaceC20047513PiCreateVideoUrlProcessor == null) {
                return null;
            }
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter.getMDL_CACHE_CHECK_OPT()) {
                com.ss.android.ugc.playerkit.model.Config.getInstance().getPlayerType();
                c20042513NkLIZLLL = interfaceC20047513PiCreateVideoUrlProcessor.LIZ(2, simVideoUrlModel, false, playerSettingCenter.getOpenSrForAllScene(), true);
            } else {
                c20042513NkLIZLLL = interfaceC20047513PiCreateVideoUrlProcessor.LIZLLL(simVideoUrlModel, com.ss.android.ugc.playerkit.model.Config.getInstance().getPlayerType());
            }
            if (c20042513NkLIZLLL != null && !TextUtils.isEmpty(simVideoUrlModel.getSourceId())) {
                this.LJJIFFI.put(simVideoUrlModel.getSourceId(), c20042513NkLIZLLL);
                return c20042513NkLIZLLL;
            }
        }
        return null;
    }

    public final void LJLLI(Map<String, String> map) {
        if (this.LJIJJ.getExperiment().PlayerAbMedialoaderEnableBackupDnsIPExp() == 1 && map != null) {
            try {
                if (map.size() > 0) {
                    for (String str : map.keySet()) {
                        String str2 = map.get(str);
                        int i = DataLoaderHelper.LJJLIL;
                        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
                        dataLoaderHelper.getClass();
                        AVMDLDNSParser.getInstance().setBackUpIP(str, str2);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                            dataLoaderHelper.LJJIJIIJI = 1;
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pre1.eng2.eng4", "sednbac1ipma", "java/lang/Throwable", ProfileManager.VERSION);
                C20059413Tx.LJII().ensureNotReachHere(th, "setDnsBackupIpMap fail.");
            }
        }
    }

    public static long LJLJJI(SimVideoUrlModel simVideoUrlModel) {
        String fileHash;
        long jLJJJI;
        long cacheFileSize = 0;
        if (simVideoUrlModel.hasDashBitrateAndSelectAsMp4()) {
            SimBitRate hitDashVideoBitrate = simVideoUrlModel.getHitDashVideoBitrate();
            SimAudioBitrate hitDashAudioBitrate = simVideoUrlModel.getHitDashAudioBitrate();
            String str = "";
            if (hitDashVideoBitrate == null) {
                fileHash = "";
            } else {
                fileHash = hitDashVideoBitrate.getPlayAddr().getFileHash();
            }
            if (hitDashAudioBitrate != null && hitDashAudioBitrate.getAudioMeta() != null) {
                str = hitDashAudioBitrate.getAudioMeta().LJIILL;
            }
            if (!TextUtils.isEmpty(fileHash) || !TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(fileHash)) {
                    int i = DataLoaderHelper.LJJLIL;
                    jLJJJI = C0IQ1.LIZ.LJJJI(fileHash);
                } else {
                    jLJJJI = 0;
                }
                if (!TextUtils.isEmpty(str)) {
                    int i2 = DataLoaderHelper.LJJLIL;
                    cacheFileSize = C0IQ1.LIZ.LJJJI(str);
                }
                return (int) (jLJJJI + cacheFileSize);
            }
        }
        String videoId = simVideoUrlModel.getDashVideoId();
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        VideoModel videoModelLIZIZ = (VideoModel) DashPlayHelper.LIZIZ.get((Object) videoId);
        if (videoModelLIZIZ == null && simVideoUrlModel.getDashVideoInfo() != null) {
            videoModelLIZIZ = DashPlayHelper.LIZIZ(simVideoUrlModel.getDashVideoInfo());
        }
        if (PlayerSettingCenter.getFixDashMultiQuality()) {
            if (videoModelLIZIZ == null) {
                return 0L;
            }
            if (videoModelLIZIZ.getVideoRef() != null) {
                VideoInfo videoInfoFindMaxCacheInfo = TTVideoEngine.findMaxCacheInfo(videoModelLIZIZ, VideoRef.TYPE_VIDEO);
                if (videoInfoFindMaxCacheInfo != null) {
                    cacheFileSize = 0 + TTVideoEngine.getCacheFileSize(videoInfoFindMaxCacheInfo.getValueStr(15));
                }
                VideoInfo videoInfoFindMaxCacheInfo2 = TTVideoEngine.findMaxCacheInfo(videoModelLIZIZ, VideoRef.TYPE_AUDIO);
                if (videoInfoFindMaxCacheInfo2 != null) {
                    cacheFileSize += TTVideoEngine.getCacheFileSize(videoInfoFindMaxCacheInfo2.getValueStr(15));
                }
            }
            return (int) cacheFileSize;
        }
        if (videoModelLIZIZ == null) {
            return 0L;
        }
        if (videoModelLIZIZ.getVideoRef() != null) {
            cacheFileSize = TTVideoEngine.getCacheFileSize(videoModelLIZIZ, TTVideoEngine.findBestResolution(videoModelLIZIZ, DashPlayHelper.LIZ, 1));
        }
        return (int) cacheFileSize;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f7 A[EDGE_INSN: B:46:0x00f7->B:43:0x00f7 BREAK  A[LOOP:0: B:12:0x0030->B:49:0x0030], SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C20117813gr> LIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r13) {
        /*
            r12 = this;
            java.lang.String r0 = r13.getDashVideoId()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lea
            java.lang.String r7 = r13.getBitRatedRatioUri()
        Le:
            java.util.Map<java.lang.String, java.util.List<X.13gr>> r0 = r12.LJIIL
            java.lang.Object r0 = r0.get(r7)
            java.util.Collection r0 = (java.util.Collection) r0
            r11 = 0
            if (r0 != 0) goto Le3
            r6 = r11
        L1a:
            com.ss.android.ugc.playerkit.simapicommon.IAppConfig r0 = X.C20059413Tx.LIZIZ()
            boolean r0 = r0.isDebug()
            if (r0 != 0) goto L30
            com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig r0 = r12.LJIJJ
            com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment r0 = r0.getExperiment()
            boolean r0 = r0.EnableGetCDNLogExperiment()
            if (r0 == 0) goto Lf7
        L30:
            int r0 = com.ss.ttvideoengine.DataLoaderHelper.LJJLIL
            com.ss.ttvideoengine.DataLoaderHelper r8 = X.C0IQ1.LIZ
            java.lang.String r9 = "DataLoaderHelper"
            java.lang.String r3 = "get cdn log suc"
            java.lang.String r10 = "get log exception"
            int r0 = r8.LIZJ
            r5 = 1
            if (r0 != 0) goto L97
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L97
            X.13Mp r0 = r8.LJJIFFI
            r0.LIZJ(r5)
            com.ss.mediakit.medialoader.AVMDLDataLoader r0 = r8.LJIIIZ     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Lf0
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.getCDNLog(r7)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Lf0
            if (r0 == 0) goto L92
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Lf0
            r2.<init>(r0)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Lf0
            boolean r0 = com.ss.ttvideoengine.utils.TTVideoEngineLog.disableStringBuilderOptimize()     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Lf0
            if (r0 == 0) goto L99
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Lf0
            r1.<init>(r3)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Lf0
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Lf0
            r1.append(r0)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Lf0
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Lf0
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r9, r0)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> Lf0
            goto L99
        L73:
            r4 = move-exception
            java.lang.String r3 = "c.s.tt.dat2"
            java.lang.String r2 = "gcdnl"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lf0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf0
            r1.<init>(r10)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> Lf0
            r1.append(r0)     // Catch: java.lang.Throwable -> Lf0
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Lf0
            com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r9, r0)     // Catch: java.lang.Throwable -> Lf0
        L92:
            X.13Mp r0 = r8.LJJIFFI
            r0.LJFF(r5)
        L97:
            r2 = r11
            goto L9e
        L99:
            X.13Mp r0 = r8.LJJIFFI
            r0.LJFF(r5)
        L9e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getRequestInfoList getCDNLog loop :"
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            LJLJL()
            if (r2 == 0) goto Lf7
            java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
            java.lang.Class<X.13gs> r1 = X.C20117913gs.class
            com.google.gson.Gson r0 = X.C20014113Cm.LIZ
            if (r0 != 0) goto Lc3
            com.google.gson.Gson r0 = new com.google.gson.Gson
            r0.<init>()
            X.C20014113Cm.LIZ = r0
        Lc3:
            com.google.gson.Gson r0 = X.C20014113Cm.LIZ
            java.lang.Object r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r0, r2, r1)
            X.13gs r1 = (X.C20117913gs) r1
            r1.LIZ = r5
            X.13gr r0 = new X.13gr
            r0.<init>(r1)
            if (r6 == 0) goto Ld9
            r6.add(r0)
            goto L30
        Ld9:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r6.add(r0)
            goto L30
        Le3:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r0)
            goto L1a
        Lea:
            java.lang.String r7 = r13.getDashVideoId()
            goto Le
        Lf0:
            r1 = move-exception
            X.13Mp r0 = r8.LJJIFFI
            r0.LJFF(r5)
            throw r1
        Lf7:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader.LIZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel):java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final boolean isCache(SimVideoUrlModel simVideoUrlModel) {
        C13OG c13ogLJLIIIL;
        C13RY c13ryLJJII;
        C13NO c13no;
        if (simVideoUrlModel == null) {
            return false;
        }
        if (simVideoUrlModel.getHitBitrate() == null) {
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter.getEnableFixHitBitrate() && (!simVideoUrlModel.hasValidDash() || !playerSettingCenter.getEnableFixDashHitBitrate())) {
                C20042513Nk c20042513NkLJLJJL = LJLJJL(simVideoUrlModel);
                if (simVideoUrlModel.getHitBitrate() == null && c20042513NkLJLJJL != null && (c13no = c20042513NkLJLJJL.LIZLLL) != null) {
                    simVideoUrlModel.setHitBitrate(c13no);
                }
            }
        }
        if ((simVideoUrlModel.getHitDashVideoBitrate() == null || simVideoUrlModel.getHitDashAudioBitrate() == null) && simVideoUrlModel.hasDashBitrateAndSelectAsMp4() && PlayerSettingCenter.INSTANCE.getEnableFixHitBitrate() && (c13ogLJLIIIL = LJLIIIL(simVideoUrlModel)) != null) {
            if (simVideoUrlModel.getHitDashVideoBitrate() == null) {
                simVideoUrlModel.setHitDashVideoBitrate(c13ogLJLIIIL.LIZ);
            }
            if (simVideoUrlModel.getHitDashAudioBitrate() == null) {
                simVideoUrlModel.setHitDashAudioBitrate(c13ogLJLIIIL.LIZIZ);
            }
        }
        String bitRatedRatioUri = simVideoUrlModel.getBitRatedRatioUri();
        if (!TextUtils.isEmpty(simVideoUrlModel.getDashVideoId())) {
            if (LJLJJI(simVideoUrlModel) <= 0) {
                return false;
            }
            return true;
        }
        if (TextUtils.isEmpty(bitRatedRatioUri)) {
            return false;
        }
        PlayerSettingCenter playerSettingCenter2 = PlayerSettingCenter.INSTANCE;
        if (playerSettingCenter2.getEnableUseNewGetCacheMethod()) {
            if (LJLJI(bitRatedRatioUri) <= 0) {
                return false;
            }
            return true;
        }
        if (playerSettingCenter2.isUseTryLockForCacheInfo() && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            int i = DataLoaderHelper.LJJLIL;
            c13ryLJJII = C0IQ1.LIZ.LJJIII(bitRatedRatioUri, playerSettingCenter2.getTryLockTimeoutForCacheInfo(), TimeUnit.MILLISECONDS);
        } else {
            int i2 = DataLoaderHelper.LJJLIL;
            c13ryLJJII = C0IQ1.LIZ.LJJII(bitRatedRatioUri);
        }
        if (c13ryLJJII == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIJJ(SimVideoUrlModel simVideoUrlModel) {
        List<VideoInfo> videoInfoList;
        if (simVideoUrlModel == null) {
            return;
        }
        if (PlayerSettingCenter.getClearCacheOptV2()) {
            if (simVideoUrlModel.hasValidDash()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cleanCacheV2 clear dash cache,video id  = ");
                sb.append(simVideoUrlModel.getDashVideoId());
                sb.append("source id = ");
                sb.append(simVideoUrlModel.getSourceId());
                StringBuilderCache.release(sb);
                LJLJL();
                String videoId = simVideoUrlModel.getDashVideoId();
                Intrinsics.checkNotNullParameter(videoId, "videoId");
                VideoModel videoModelLIZIZ = (VideoModel) DashPlayHelper.LIZIZ.get((Object) videoId);
                if ((videoModelLIZIZ != null || (simVideoUrlModel.getDashVideoInfo() != null && (videoModelLIZIZ = DashPlayHelper.LIZIZ(simVideoUrlModel.getDashVideoInfo())) != null)) && videoModelLIZIZ.hasData() && (videoInfoList = videoModelLIZIZ.getVideoInfoList()) != null && videoInfoList.size() > 0) {
                    Iterator<VideoInfo> it = videoInfoList.iterator();
                    while (it.hasNext()) {
                        String valueStr = it.next().getValueStr(15);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("cleanCacheV2 clear dash cache,video id  = ");
                        sb2.append(simVideoUrlModel.getSourceId());
                        sb2.append(", fileHash = ");
                        sb2.append(valueStr);
                        StringBuilderCache.release(sb2);
                        LJLJL();
                        if (!TextUtils.isEmpty(valueStr)) {
                            LJIIZILJ(valueStr);
                        }
                    }
                }
            } else {
                for (SimBitRate simBitRate : simVideoUrlModel.getBitRate()) {
                    if (simBitRate != null) {
                        String urlKey = simBitRate.getUrlKey();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("cleanCacheV2 clear mp4 cache,video id  = ");
                        sb3.append(simVideoUrlModel.getSourceId());
                        sb3.append(", urlKey = ");
                        sb3.append(urlKey);
                        StringBuilderCache.release(sb3);
                        LJLJL();
                        if (!TextUtils.isEmpty(urlKey)) {
                            LJIIZILJ(urlKey);
                        }
                    }
                }
            }
        } else if (simVideoUrlModel.hasValidDash() && PlayerSettingCenter.getClearCacheOpt()) {
            C13QJ c13qjLIZLLL = C20044713Og.LIZ().LIZLLL(simVideoUrlModel, ICacheManager.CacheMode.FirstMemoryThenDisk);
            if (c13qjLIZLLL != null) {
                List<C13QJ> listChildren = c13qjLIZLLL.children();
                if (C13QW.LIZ(listChildren)) {
                    LJIIZILJ(c13qjLIZLLL.key());
                } else {
                    for (C13QJ c13qj : listChildren) {
                        if (c13qj != null) {
                            LJIIZILJ(c13qj.key());
                        }
                    }
                }
            }
        } else {
            C20042513Nk c20042513NkLJLJJL = LJLJJL(simVideoUrlModel);
            if (!TextUtils.isEmpty(c20042513NkLJLJJL.LIZJ)) {
                try {
                    TTVideoEngine.removeCacheFile(c20042513NkLJLJJL.LIZJ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.eng2.eng4", "cleca", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        C20044713Og.LIZ().LIZJ(simVideoUrlModel);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final boolean LJJIIZI(SimVideoUrlModel simVideoUrlModel) {
        C13OG c13ogLJLIIIL;
        long j;
        C13NO c13no;
        if (simVideoUrlModel == null) {
            return false;
        }
        if (simVideoUrlModel.getHitBitrate() == null) {
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter.getEnableFixHitBitrate() && (!simVideoUrlModel.hasValidDash() || !playerSettingCenter.getEnableFixDashHitBitrate())) {
                C20042513Nk c20042513NkLJLJJL = LJLJJL(simVideoUrlModel);
                if (simVideoUrlModel.getHitBitrate() == null && c20042513NkLJLJJL != null && (c13no = c20042513NkLJLJJL.LIZLLL) != null) {
                    simVideoUrlModel.setHitBitrate(c13no);
                }
            }
        }
        if ((simVideoUrlModel.getHitDashVideoBitrate() == null || simVideoUrlModel.getHitDashAudioBitrate() == null) && simVideoUrlModel.hasDashBitrateAndSelectAsMp4() && PlayerSettingCenter.INSTANCE.getEnableFixHitBitrate() && (c13ogLJLIIIL = LJLIIIL(simVideoUrlModel)) != null) {
            if (simVideoUrlModel.getHitDashVideoBitrate() == null) {
                simVideoUrlModel.setHitDashVideoBitrate(c13ogLJLIIIL.LIZ);
            }
            if (simVideoUrlModel.getHitDashAudioBitrate() == null) {
                simVideoUrlModel.setHitDashAudioBitrate(c13ogLJLIIIL.LIZIZ);
            }
        }
        long j2 = 0;
        if (simVideoUrlModel.hasDashBitrateAndSelectAsMp4()) {
            if (simVideoUrlModel.getHitDashVideoBitrate() == null || simVideoUrlModel.getHitDashVideoBitrate().getPlayAddr() == null || simVideoUrlModel.getHitDashAudioBitrate() == null || simVideoUrlModel.getHitDashAudioBitrate().getAudioMeta() == null) {
                return false;
            }
            String fileHash = simVideoUrlModel.getHitDashVideoBitrate().getPlayAddr().getFileHash();
            String str = simVideoUrlModel.getHitDashAudioBitrate().getAudioMeta().LJIILL;
            if (TextUtils.isEmpty(fileHash) || TextUtils.isEmpty(str)) {
                return false;
            }
            int i = DataLoaderHelper.LJJLIL;
            DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
            C13RY c13ryLJJII = dataLoaderHelper.LJJII(fileHash);
            C13RY c13ryLJJII2 = dataLoaderHelper.LJJII(str);
            if (c13ryLJJII != null) {
                j = c13ryLJJII.LIZJ;
            } else {
                j = 0;
            }
            int i2 = (int) j;
            if (c13ryLJJII2 != null) {
                j2 = c13ryLJJII2.LIZJ;
            }
            int i3 = (int) j2;
            if (i2 <= 0 || i2 != c13ryLJJII.LIZIZ || i3 <= 0 || i3 != c13ryLJJII2.LIZIZ) {
                return false;
            }
            return true;
        }
        String bitRatedRatioUri = simVideoUrlModel.getBitRatedRatioUri();
        if (TextUtils.isEmpty(bitRatedRatioUri)) {
            return false;
        }
        int i4 = DataLoaderHelper.LJJLIL;
        C13RY c13ryLJJII3 = C0IQ1.LIZ.LJJII(bitRatedRatioUri);
        if (c13ryLJJII3 != null) {
            j2 = c13ryLJJII3.LIZJ;
        }
        int i5 = (int) j2;
        if (i5 <= 0 || i5 != c13ryLJJII3.LIZIZ) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LIZJ(int i, int i2) {
        TTVideoEngine.businessEvent(i, i2);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJLIL(int i, String str) {
        TTVideoEngine.businessEvent(i, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJLJLI(int i, String str) {
        TTVideoEngine.asyncBusinessEvent(i, str);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIJ(String str, String str2) {
        C469900IOb c469900IOb = new C469900IOb(str);
        c469900IOb.LIZ(str2);
        C0IOZ.LIZ(c469900IOb);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJLL(String str, boolean z) {
        if (!TextUtils.isEmpty(str) && this.LJIIJJI) {
            TTVideoEngine.removeAllPreloadMedia(str, z ? 1 : 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJIJIL(String str, final InterfaceC791210Uu4<String> interfaceC791210Uu4) {
        if (this.LJIIJJI && !TextUtils.isEmpty(str)) {
            TTVideoEngine.getStringValueWithCallback(31302, str, new C0IOR<String>() { // from class: X.13RW
                @Override // X.C0IOR
                public final void callback(String str2) {
                    InterfaceC791210Uu4 interfaceC791210Uu42 = interfaceC791210Uu4;
                    if (interfaceC791210Uu42 != null) {
                        interfaceC791210Uu42.accept(str2);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJJLL(String str, C13SJ c13sj) {
        C13S1 c13s1 = this.LJI.get(str);
        if (c13s1 != null && c13s1 == c13sj) {
            return;
        }
        this.LJI.put(str, c13sj);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final boolean isCacheAboveOrComplete(SimVideoUrlModel simVideoUrlModel, int i) {
        if (simVideoUrlModel == null) {
            return false;
        }
        if (LJJJJZI(simVideoUrlModel) < i && !LJJIIZI(simVideoUrlModel)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final long LJIJI(SimBitRate simBitRate, boolean z) {
        if (z) {
            if (simBitRate.getPlayAddr() != null && !TextUtils.isEmpty(simBitRate.getPlayAddr().getFileHash())) {
                int i = DataLoaderHelper.LJJLIL;
                C13RY c13ryLJJII = C0IQ1.LIZ.LJJII(simBitRate.getPlayAddr().getFileHash());
                if (c13ryLJJII != null) {
                    return c13ryLJJII.LIZIZ;
                }
                return 0L;
            }
            return 0L;
        }
        return LJJIZ(simBitRate.getUrlKey());
    }

    public static long LJLIL(double d, long j) {
        long j2 = (long) (d / 1000.0d);
        long mp4HeaderEstParam = 0;
        if (j2 > 0) {
            if (j <= 0) {
                j = 30;
            }
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            mp4HeaderEstParam = j2 * j * playerSettingCenter.getMp4HeaderEstParam();
            if (mp4HeaderEstParam > playerSettingCenter.getMaxMp4HeaderSize()) {
                mp4HeaderEstParam = playerSettingCenter.getMaxMp4HeaderSize();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("est mp4 header size = ");
        sb.append(mp4HeaderEstParam);
        sb.append(" duration = ");
        sb.append(d);
        sb.append(" durationInS = ");
        sb.append(j2);
        sb.append(" fps = ");
        sb.append(j);
        StringBuilderCache.release(sb);
        LJLJLJ();
        return mp4HeaderEstParam;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LIZIZ(SimVideoUrlModel simVideoUrlModel, final PreloadTaskInfo preloadTaskInfo) {
        C20052813Rj c20052813RjLJJLL;
        int i;
        if (simVideoUrlModel != null && this.LJIIJJI) {
            InterfaceC20047513Pi interfaceC20047513PiCreateVideoUrlProcessor = this.LJIJJ.createVideoUrlProcessor();
            if (interfaceC20047513PiCreateVideoUrlProcessor == null) {
                c20052813RjLJJLL = null;
            } else {
                c20052813RjLJJLL = LJJLL(simVideoUrlModel, interfaceC20047513PiCreateVideoUrlProcessor, "");
                if (preloadTaskInfo != null && c20052813RjLJJLL != null) {
                    long j = preloadTaskInfo.LIZ;
                    if (j > 0) {
                        c20052813RjLJJLL.LIZJ = j;
                    }
                    int i2 = C20053013Rl.LIZ[preloadTaskInfo.LIZIZ.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            i = 0;
                        } else {
                            i = 10;
                        }
                    } else {
                        i = 100;
                    }
                    c20052813RjLJJLL.LJIIIZ = i;
                    C13RX c13rx = preloadTaskInfo.LIZJ;
                    if (c13rx != null) {
                        String strLJJZZI = LJJZZI(c13rx.LIZ);
                        if (!TextUtils.isEmpty(strLJJZZI)) {
                            c20052813RjLJJLL.LJIIJ = strLJJZZI;
                        }
                        c20052813RjLJJLL.LJIIJJI = c13rx.LIZIZ;
                    }
                    c20052813RjLJJLL.LJ = new IPreLoaderItemCallBackListener() { // from class: X.13Xp
                        @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                        public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                            PreloadTaskInfo preloadTaskInfo2;
                            InterfaceC20069313Xs interfaceC20069313Xs;
                            int i3;
                            int i4;
                            if (preLoaderItemCallBackInfo != null && (preloadTaskInfo2 = preloadTaskInfo) != null && (interfaceC20069313Xs = preloadTaskInfo2.LIZLLL) != null) {
                                DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = preLoaderItemCallBackInfo.preloadDataInfo;
                                Error error = preLoaderItemCallBackInfo.preloadError;
                                if (error != null) {
                                    i3 = error.code;
                                    i4 = error.internalCode;
                                } else {
                                    i3 = 0;
                                    i4 = 0;
                                }
                                if (dataLoaderTaskProgressInfo == null) {
                                    interfaceC20069313Xs.LIZ(preLoaderItemCallBackInfo.getKey(), 0L, 0L, preLoaderItemCallBackInfo.businessContext);
                                    preloadTaskInfo.LIZLLL.LIZIZ(preLoaderItemCallBackInfo.getKey(), preLoaderItemCallBackInfo.businessContext, "", 0L, 0L, i3, i4);
                                    return;
                                }
                                interfaceC20069313Xs.LIZ(preLoaderItemCallBackInfo.getKey(), dataLoaderTaskProgressInfo.mMediaSize, dataLoaderTaskProgressInfo.mCacheSizeFromZero, preLoaderItemCallBackInfo.businessContext);
                                if (preLoaderItemCallBackInfo.preloadError != null) {
                                    preloadTaskInfo.LIZLLL.LIZIZ(preLoaderItemCallBackInfo.getKey(), preLoaderItemCallBackInfo.businessContext, dataLoaderTaskProgressInfo.mLocalFilePath, dataLoaderTaskProgressInfo.mMediaSize, dataLoaderTaskProgressInfo.mCacheSizeFromZero, i3, i4);
                                } else {
                                    preloadTaskInfo.LIZLLL.LIZIZ(preLoaderItemCallBackInfo.getKey(), preLoaderItemCallBackInfo.businessContext, dataLoaderTaskProgressInfo.mLocalFilePath, dataLoaderTaskProgressInfo.mMediaSize, dataLoaderTaskProgressInfo.mCacheSizeFromZero, i3, i4);
                                }
                            }
                        }
                    };
                }
            }
            TTVideoEngine.addPriorityPreloadTask(c20052813RjLJJLL);
        }
    }

    public final void LJLL(String str, String str2) {
        if (this.LJIILJJIL.size() > 50) {
            this.LJIILIIL.remove(this.LJIILJJIL.poll());
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.LJIILJJIL.add(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("put key:");
            sb.append(str);
            sb.append(", sourceId:");
            sb.append(str2);
            StringBuilderCache.release(sb);
            LJLJL();
            this.LJIILIIL.put(str, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIIJJI(ExCacheDir exCacheDir, int i) {
        String str;
        if (exCacheDir == null) {
            return;
        }
        if (((HashMap) this.LJIJI).isEmpty()) {
            String strLJJZZI = LJJZZI(exCacheDir);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cleanSpecifiedCacheDir dirpath = ");
            if (TextUtils.isEmpty(strLJJZZI)) {
                str = "";
            } else {
                str = strLJJZZI;
            }
            sb.append(str);
            sb.append(", force = ");
            sb.append(i);
            StringBuilderCache.release(sb);
            LJLJL();
            if (TextUtils.isEmpty(strLJJZZI)) {
                return;
            }
            int i2 = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJIJIIJIL(strLJJZZI, i);
            return;
        }
        for (String str2 : ((HashMap) this.LJIJI).keySet()) {
            if (!TextUtils.isEmpty(str2) && str2.endsWith(exCacheDir.getCacheDir())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cleanSpecifiedCacheDir dirpath = ");
                sb2.append(str2);
                sb2.append(", force = ");
                sb2.append(i);
                StringBuilderCache.release(sb2);
                LJLJL();
                int i3 = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJIJIIJIL(str2, i);
            }
        }
    }

    public final long LJLIIL(C13NO c13no, SimVideoUrlModel simVideoUrlModel) {
        long jLJIIIZ = -1;
        if (simVideoUrlModel == null || c13no == null) {
            return -1L;
        }
        List<SimBitRate> bitRate = simVideoUrlModel.getBitRate();
        if (bitRate != null && !bitRate.isEmpty()) {
            Iterator<SimBitRate> it = bitRate.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                SimBitRate next = it.next();
                if (next != null && next.getBitRate() == c13no.getBitRate()) {
                    SimVideoExtra simVideoExtra = next.getSimVideoExtra();
                    if (simVideoExtra != null && simVideoExtra.getFrameOffsets() != null) {
                        jLJIIIZ = PlayerKitUtils.LJ(simVideoExtra.getFrameOffsets(), PlayerSettingCenter.getDynamicPreloadConfig().LJII(), PlayerSettingCenter.getDynamicPreloadConfig().LJIIIIZZ());
                    }
                }
            }
        }
        if (jLJIIIZ <= 0) {
            jLJIIIZ = (PlayerSettingCenter.getDynamicPreloadConfig().LJIIIZ() * c13no.getBitRate()) + LJLIL(simVideoUrlModel.getDuration(), c13no.getFps());
        }
        if (jLJIIIZ > 0 && LJLI() > 0) {
            return Math.max(PlayerSettingCenter.getDynamicPreloadConfig().LJFF(), Math.min(Math.max(1, c13no.getBitRate() / ((LJLI() * 8) * 1000)) * jLJIIIZ, PlayerSettingCenter.getDynamicPreloadConfig().LIZLLL()));
        }
        return jLJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJLIIL(String str, String str2, String str3) {
        C469900IOb c469900IOb = new C469900IOb(str);
        c469900IOb.LIZIZ = str2;
        c469900IOb.LIZ(str3);
        C0IOZ.LIZ(c469900IOb);
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJ(String str, int i, int i2) {
        if (this.LJIIJJI && !TextUtils.isEmpty(str) && i >= 0 && i2 >= 1) {
            TTVideoEngine.removePreloadMedia(str, i, i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIL(String str, int i, int i2) {
        if (this.LJIIJJI && !TextUtils.isEmpty(str) && i >= 0 && i2 >= 0 && i2 != i) {
            TTVideoEngine.movePreloadMedia(str, i, i2);
        }
    }

    public static void LJLJLLL(InterfaceC20053613Rr interfaceC20053613Rr, int i, LoaderEventInfo loaderEventInfo) throws JSONException {
        if (interfaceC20053613Rr != null) {
            C1970407gx c1970407gx = new C1970407gx();
            c1970407gx.LIZ = i;
            c1970407gx.LIZIZ = loaderEventInfo.fileHash;
            c1970407gx.LIZJ = loaderEventInfo.taskType;
            c1970407gx.LIZLLL = loaderEventInfo.bytesLoaded;
            c1970407gx.LJFF = loaderEventInfo.off;
            c1970407gx.LJI = loaderEventInfo.endOff;
            c1970407gx.LJ = loaderEventInfo.loadDurationMs;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wrg_test_task , notifyMdlInternalEvent mdlEventInfo = ");
            sb.append(c1970407gx);
            StringBuilderCache.release(sb);
            LJLJL();
            int i2 = loaderEventInfo.what;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("key", c1970407gx.LIZIZ);
                jSONObject.put("action", c1970407gx.LIZ);
                jSONObject.put("task_type", c1970407gx.LIZJ);
                jSONObject.put("bytes_loaded", c1970407gx.LIZLLL);
                jSONObject.put("off", c1970407gx.LJFF);
                jSONObject.put("end_off", c1970407gx.LJI);
                jSONObject.put("load_cost", c1970407gx.LJ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.mo.mdl1", "tjson", "java/lang/Exception", ProfileManager.VERSION);
            }
            interfaceC20053613Rr.onMdlInternalEvent(i2, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final String LJIIJ(SimVideoUrlModel simVideoUrlModel, String str, String[] strArr) {
        ExCacheDir exCacheDirLIZJ;
        String strLJJZZI = null;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        if (PlayerSettingCenter.INSTANCE.getEnablePlayCustomCacheDir() && !TextUtils.isEmpty(simVideoUrlModel.getSubTag()) && !PlayerKitUtils.LIZLLL() && (exCacheDirLIZJ = PlayerKitUtils.LIZJ(simVideoUrlModel.getSubTag())) != null) {
            strLJJZZI = LJJZZI(exCacheDirLIZJ);
            TextUtils.isEmpty(strLJJZZI);
        }
        int i = DataLoaderHelper.LJJLIL;
        return C0IQ1.LIZ.LJJL(str, simVideoUrlModel.getSourceId(), strArr, null, null, strLJJZZI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0137 A[LOOP:2: B:51:0x0131->B:53:0x0137, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20052813Rj LJJLL(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r21, X.InterfaceC20047513Pi r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 1588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader.LJJLL(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, X.13Pi, java.lang.String):X.13Rj");
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final boolean LJI(SimVideoUrlModel simVideoUrlModel, long j, PreloadType preloadType, IPreloader.TaskConfig taskConfig) {
        return LJJJZ(simVideoUrlModel, j, preloadType, taskConfig, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004d, code lost:
    
        if (r6 == com.ss.ttvideoengine.Resolution.Undefine) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.ttvideoengine.Resolution LJJJJL(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r4, com.ss.ttvideoengine.model.VideoModel r5, com.ss.ttvideoengine.Resolution r6, java.util.Map r7) {
        /*
            r3 = 1
            if (r4 == 0) goto L19
            java.util.List r0 = r4.getDashBitRate()
            if (r0 == 0) goto L19
            java.util.List r0 = r4.getDashBitRate()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L19
            if (r6 == 0) goto L19
            com.ss.ttvideoengine.Resolution r0 = com.ss.ttvideoengine.Resolution.Undefine
            if (r6 != r0) goto L4f
        L19:
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.getFixDashMultiQuality()
            if (r0 == 0) goto L49
            if (r6 == 0) goto L25
            com.ss.ttvideoengine.Resolution r0 = com.ss.ttvideoengine.Resolution.Undefine
            if (r6 != r0) goto L4b
        L25:
            int r0 = com.ss.ttvideoengine.model.VideoRef.TYPE_VIDEO
            com.ss.ttvideoengine.model.VideoInfo r1 = com.ss.ttvideoengine.TTVideoEngine.findMaxCacheInfo(r5, r0)
            if (r1 == 0) goto L37
            com.ss.ttvideoengine.Resolution r0 = r1.getResolution()
            if (r0 == 0) goto L37
            com.ss.ttvideoengine.Resolution r6 = r1.getResolution()
        L37:
            r2 = 18
            if (r1 != 0) goto L50
            r1 = 0
        L3c:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L49
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r7.put(r0, r1)
        L49:
            if (r6 == 0) goto L55
        L4b:
            com.ss.ttvideoengine.Resolution r0 = com.ss.ttvideoengine.Resolution.Undefine
            if (r6 == r0) goto L55
        L4f:
            return r6
        L50:
            java.lang.String r1 = r1.getValueStr(r2)
            goto L3c
        L55:
            com.ss.ttvideoengine.Resolution r0 = com.ss.android.ugc.aweme.video.preload.enginepreloader.DashPlayHelper.LIZ
            com.ss.ttvideoengine.Resolution r6 = com.ss.ttvideoengine.TTVideoEngine.findBestResolution(r5, r0, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader.LJJJJL(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, com.ss.ttvideoengine.model.VideoModel, com.ss.ttvideoengine.Resolution, java.util.Map):com.ss.ttvideoengine.Resolution");
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJJJ(int i, int i2, String str, List list) {
        if (!this.LJIIJJI || TextUtils.isEmpty(str) || i < 0 || C13QW.LIZ(list) || i2 != list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (list.size() > 0) {
            InterfaceC20047513Pi interfaceC20047513PiCreateVideoUrlProcessor = this.LJIJJ.createVideoUrlProcessor();
            if (interfaceC20047513PiCreateVideoUrlProcessor == null) {
                arrayList = null;
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    SimVideoUrlModel simVideoUrlModel = (SimVideoUrlModel) it.next();
                    C20052813Rj c20052813RjLJJLL = LJJLL(simVideoUrlModel, interfaceC20047513PiCreateVideoUrlProcessor, str);
                    if (c20052813RjLJJLL == null) {
                        C0IOI c0ioi = new C0IOI();
                        c0ioi.LIZJ(simVideoUrlModel.getSourceId());
                        c0ioi.LJ = simVideoUrlModel.getDes();
                        c20052813RjLJJLL = new C20052813Rj(c0ioi.LIZIZ(), null);
                    }
                    c20052813RjLJJLL.LJIJJLI = simVideoUrlModel.getContentType();
                    c20052813RjLJJLL.LJ = new C20053513Rq(this, c20052813RjLJJLL, str);
                    arrayList.add(c20052813RjLJJLL);
                }
            }
        }
        TTVideoEngine.insertPreloadMedia(str, i, i2, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a5  */
    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJL(final java.lang.String r25, final boolean r26, boolean r27, java.util.List r28) {
        /*
            Method dump skipped, instructions count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader.LJJIJL(java.lang.String, boolean, boolean, java.util.List):void");
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.13T5] */
    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    public final void LJIIL(SimVideoUrlModel simVideoUrlModel, String str, boolean z, boolean z2, final C13T6 c13t6) {
        String str2;
        if (simVideoUrlModel == null) {
            if (c13t6 != null) {
                c13t6.LIZ(2);
            }
        } else {
            if (simVideoUrlModel.hasValidDash()) {
                if (c13t6 != null) {
                    c13t6.LIZ(3);
                    return;
                }
                return;
            }
            if (this.LJIJJ.createVideoUrlProcessor() != null) {
                str2 = this.LJIJJ.createVideoUrlProcessor().LIZLLL(simVideoUrlModel, com.ss.android.ugc.playerkit.model.Config.getInstance().getPlayerType()).LIZJ;
            } else {
                str2 = "";
            }
            if (TextUtils.isEmpty(str2)) {
                if (c13t6 != null) {
                    c13t6.LIZ(2);
                    return;
                }
                return;
            }
            TTVideoEngine.copyDataLoaderCache(new C13T7(str2, str, z, z2, new C14LH() { // from class: X.13T5
                @Override // X.C14LH
                public final void LIZ(DataLoaderHelper.DataLoaderCacheInfo dataLoaderCacheInfo) {
                    C13T6 c13t62 = c13t6;
                    if (c13t62 != null) {
                        c13t62.LIZIZ(dataLoaderCacheInfo.mMediaSize, dataLoaderCacheInfo.mCacheSizeFromZero, dataLoaderCacheInfo.mLocalFilePath);
                    }
                }

                @Override // X.C14LH
                public final void onCopyComplete(boolean z3, int i, String str3) {
                    C13T6 c13t62 = c13t6;
                    if (c13t62 != null) {
                        c13t62.onCopyComplete(z3, i, str3);
                    }
                }
            }));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:173:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0506 A[Catch: all -> 0x0527, TryCatch #0 {all -> 0x0527, blocks: (B:138:0x03e4, B:140:0x0420, B:142:0x0430, B:143:0x043b, B:145:0x0443, B:147:0x0449, B:148:0x0454, B:150:0x045c, B:152:0x0462, B:153:0x046d, B:155:0x0475, B:160:0x047e, B:163:0x0483, B:165:0x0487, B:170:0x048f, B:171:0x04bc, B:174:0x04e3, B:179:0x04f0, B:180:0x04f7, B:182:0x0506, B:183:0x050b), top: B:199:0x03e4 }] */
    @Override // com.ss.android.ugc.aweme.video.preload.IPreloader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r35, long r36, com.ss.android.ugc.aweme.video.preload.PreloadType r38, com.ss.android.ugc.aweme.video.preload.IPreloader.TaskConfig r39, final X.InterfaceC20069313Xs r40) {
        /*
            Method dump skipped, instructions count: 1377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader.LJJJZ(com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel, long, com.ss.android.ugc.aweme.video.preload.PreloadType, com.ss.android.ugc.aweme.video.preload.IPreloader$TaskConfig, X.13Xs):boolean");
    }
}
