package com.ss.ttvideoengine;

import O.O;
import X.AbstractC468780IJt;
import X.AnonymousClass0274;
import X.C0H45;
import X.C0H4D;
import X.C0HKR;
import X.C0HKT;
import X.C0I2A;
import X.C0IK0;
import X.C0IK4;
import X.C0IK5;
import X.C0IK8;
import X.C0IKE;
import X.C0IKN;
import X.C0IKP;
import X.C0IKQ;
import X.C0IKX;
import X.C0IKZ;
import X.C0IL1;
import X.C0ILA;
import X.C0ILC;
import X.C0ILG;
import X.C0ILN;
import X.C0ILQ;
import X.C0ILR;
import X.C0ILW;
import X.C0ILX;
import X.C0IM4;
import X.C0IM6;
import X.C0IM8;
import X.C0IMB;
import X.C0IMD;
import X.C0IME;
import X.C0IMF;
import X.C0IMG;
import X.C0IMI;
import X.C0IMJ;
import X.C0IMK;
import X.C0IML;
import X.C0IMM;
import X.C0IMN;
import X.C0IMR;
import X.C0IMS;
import X.C0IMT;
import X.C0IMW;
import X.C0IMY;
import X.C0IN3;
import X.C0INJ;
import X.C0INK;
import X.C0INU;
import X.C0INY;
import X.C0IO8;
import X.C0IOS;
import X.C0IOV;
import X.C0IPE;
import X.C0IQ1;
import X.C0IT3;
import X.C1281720jLj;
import X.C1281740jLl;
import X.C13XX;
import X.C13Y0;
import X.C1C7B;
import X.C21717719sK;
import X.C2178741A8n;
import X.C2181731AKa;
import X.C2351041Gtn;
import X.C2378241HwZ;
import X.C2378381Hwn;
import X.C2378391Hwo;
import X.C2378561Hx5;
import X.C434510Gu6;
import X.C435030Guw;
import X.C437510Gyw;
import X.C445690HSy;
import X.C468830IJy;
import X.C468860IKb;
import X.C468940IKj;
import X.C468950IKk;
import X.C469020IKr;
import X.C469070IKw;
import X.C469170ILg;
import X.C469180ILh;
import X.C469250ILo;
import X.C469290ILs;
import X.C469360ILz;
import X.C469410IMe;
import X.C469420IMf;
import X.C469470IMk;
import X.C469500IMn;
import X.C469520IMp;
import X.C469540IMr;
import X.C469600IMx;
import X.C469620IMz;
import X.C469740INl;
import X.C469800INr;
import X.C469860INx;
import X.C470230IPi;
import X.C470280IPn;
import X.C473890IbQ;
import X.HandlerC468800IJv;
import X.InterfaceC2178721A8l;
import X.InterfaceC2378251Hwa;
import X.InterfaceC469050IKu;
import X.InterfaceC469150ILe;
import X.InterfaceC469190ILi;
import X.InterfaceC469200ILj;
import X.InterfaceC469210ILk;
import X.InterfaceC469220ILl;
import X.InterfaceC469440IMh;
import X.InterfaceC469460IMj;
import X.InterfaceC469490IMm;
import X.InterfaceC470380IPx;
import Y.ARunnableS150S0200000_11;
import Y.ARunnableS347S0100000_11;
import Y.ARunnableS36S0101000_11;
import Y.ARunnableS7S0210000_11;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import android.webkit.URLUtil;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.vcloud.abrmodule.ABRAudioStream;
import com.bytedance.vcloud.abrmodule.ABRBufferInfo;
import com.bytedance.vcloud.abrmodule.ABRConfig;
import com.bytedance.vcloud.abrmodule.ABRVideoStream;
import com.bytedance.vcloud.abrmodule.DefaultABRModule;
import com.bytedance.vcloud.abrmodule.IABRModule;
import com.bytedance.vcloud.abrmodule.IABRModuleSpeedRecord;
import com.bytedance.vcloud.abrmodule.IBufferInfo;
import com.bytedance.vcloud.abrmodule.IPlayStateSupplier;
import com.bytedance.vcloud.abrmodule.ISegmentInfo;
import com.bytedance.vcloud.cacheModule.PlayTaskKeyManager;
import com.bytedance.vcloud.networkpredictor.DefaultSpeedPredictor;
import com.bytedance.vcloud.strategy.IPlaySessionRef;
import com.bytedance.vcloud.strategy.IPlayStrategyRef;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.dasp.DaspMLFeatureCenter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.DaspSignal;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.modeldownload.ModelDownloadInfo;
import com.ss.texturerender.modeldownload.ModelDownloadTaskEnum;
import com.ss.ttm.player.AudioProcessor;
import com.ss.ttm.player.FrameMetadataListener;
import com.ss.ttm.player.IMediaDataSource;
import com.ss.ttm.player.LoadControl;
import com.ss.ttm.player.MaskInfo;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.NativeAudioProcessor;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.RenderTrait;
import com.ss.ttm.player.SubInfo;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttm.player.TraitObject;
import com.ss.ttvideoengine.MediaPlayerWrapper;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.preloader.TTAVPreloaderItem;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class TTVideoEngineImpl extends AbstractC468780IJt implements InterfaceC2178721A8l {
    public static C469600IMx mh;
    public C0IO8 A7;
    public int Ac;
    public int Ad;
    public boolean Ae;
    public final AtomicBoolean Af;
    public int Ag;
    public TTVideoEngineMonitor B7;
    public int Bc;
    public int Bd;
    public int Be;
    public boolean Bf;
    public int Bg;
    public VideoInfoFetcher C7;
    public int Cc;
    public int Cd;
    public int Ce;
    public int Cf;
    public boolean Cg;
    public C0H45 D7;
    public int Dc;
    public int Dd;
    public int De;
    public long Df;
    public boolean Dg;
    public C469500IMn E7;
    public String Ec;
    public int Ed;
    public C0INU Ee;
    public int Ef;
    public boolean Eg;
    public String Fc;
    public int Fd;
    public int Fe;
    public int Ff;
    public final List<DaspSignal> Fg;
    public String Gc;
    public int Gd;
    public boolean Ge;
    public int Gf;
    public JSONObject Gg;
    public String Hc;
    public int Hd;
    public boolean He;
    public int Hf;
    public Set<Integer> Hg;
    public Resolution I7;
    public int Ic;
    public int Id;
    public boolean Ie;
    public int If;
    public final TTVideoEngine Ig;
    public Resolution J7;
    public String Jc;
    public int Jd;
    public boolean Je;
    public int Jf;
    public boolean Jg;
    public int K6;
    public Resolution K7;
    public int K8;
    public int Kc;
    public int Kd;
    public int Ke;
    public int Kf;
    public boolean Kg;
    public int Lc;
    public int Ld;
    public int Le;
    public int Lf;
    public C435030Guw Lg;
    public int Mc;
    public int Md;
    public String Me;
    public int Mf;
    public String Mg;
    public float Nc;
    public int Nd;
    public C0IKP Ne;
    public int Nf;
    public String Ng;
    public boolean O9;
    public float Oc;
    public int Od;
    public long Oe;
    public int Of;
    public boolean Og;
    public VideoInfo P7;
    public boolean P9;
    public float Pc;
    public int Pd;
    public int Pe;
    public int Pf;
    public boolean Pg;
    public VideoInfo Q7;
    public boolean Q9;
    public MediaPlayer Qb;
    public int Qc;
    public String Qd;
    public int Qe;
    public int Qf;
    public boolean Qg;
    public Map<Resolution, Integer> R7;
    public boolean R9;
    public int Rc;
    public boolean Rd;
    public int Re;
    public int Rf;
    public boolean Rg;
    public Map<String, C0ILN> S7;
    public C469540IMr S8;
    public int Sc;
    public C468830IJy Sd;
    public int Se;
    public int Sf;
    public int Sg;
    public Map<Resolution, String> T7;
    public int Tc;
    public final HashMap<String, String> Td;
    public int Te;
    public int Tf;
    public String Tg;
    public Map<Integer, String> U7;
    public boolean U9;
    public int Uc;
    public String Ud;
    public final ArrayList<String> Ue;
    public int Uf;
    public int Ug;
    public Map<Integer, String> V7;
    public int Vc;
    public String Vd;
    public int Ve;
    public int Vf;
    public int Vg;
    public String W7;
    public LoadControl Wa;
    public float Wc;
    public String Wd;
    public int We;
    public int Wf;
    public int Wg;
    public C0ILA Xa;
    public float Xc;
    public long Xd;
    public int Xe;
    public int Xf;
    public int Xg;
    public C0ILC Ya;
    public int Yc;
    public String Yd;
    public int Ye;
    public int Yf;
    public int Yg;
    public int Z9;
    public SubInfo Za;
    public int Zc;
    public final List<String> Zd;
    public boolean Ze;
    public int Zf;
    public int Zg;
    public int ad;
    public int ae;
    public int af;
    public int ag;
    public C468860IKb ah;
    public int bd;
    public int be;
    public final Map<String, Object> bf;
    public int bg;
    public int bh;
    public int cd;
    public int ce;
    public int cf;
    public int cg;
    public int ch;
    public int dd;
    public int de;
    public int df;
    public int dg;
    public boolean dh;
    public String e7;
    public int ed;
    public int ee;
    public int ef;
    public int eg;
    public int eh;
    public Map<String, String> f7;
    public int fd;
    public int fe;
    public int ff;
    public int fg;
    public final C0ILG fh;
    public TTVNetClient g7;
    public int gd;
    public int ge;
    public int gf;
    public int gg;
    public DataSource h7;
    public int hd;
    public int he;
    public int hf;
    public int hg;
    public int id;
    public int ie;

    /* renamed from: if, reason: not valid java name */
    public int f77if;
    public int ig;
    public C469290ILs j7;
    public int jd;
    public int je;
    public int jf;
    public int jg;
    public C469420IMf k7;
    public int kd;
    public int ke;
    public int kf;
    public int kg;
    public C0IM8 l7;
    public TextureRenderManager l9;
    public int ld;
    public int le;
    public int lf;
    public int lg;
    public C469410IMe m7;
    public VideoSurface m9;
    public int md;

    /* renamed from: me, reason: collision with root package name */
    public int f14123me;
    public int mf;
    public int mg;
    public TransmitHandler n4;
    public VideoInfoListener n7;
    public C0IK4 na;
    public int nd;
    public int ne;
    public int nf;
    public int ng;
    public ARunnableS36S0101000_11 o4;
    public VideoEngineInfoListener o7;
    public int od;
    public int oe;
    public int of;
    public int og;
    public C2181731AKa p4;
    public C0IMI p7;
    public int pd;
    public int pe;
    public int pf;
    public int pg;
    public C0IM6 q7;
    public DefaultABRModule qc;
    public int qd;
    public int qe;
    public int qf;
    public int qg;
    public int rd;
    public int re;
    public int rf;
    public int rg;
    public int sd;
    public int se;
    public int sf;
    public int sg;
    public int td;
    public int te;
    public int tf;
    public int tg;
    public IVideoModel u7;
    public long uc;
    public int ud;
    public int ue;
    public int uf;
    public int ug;
    public String v7;
    public int vd;
    public long ve;
    public int vf;
    public int vg;
    public String w7;
    public String w9;
    public boolean wd;
    public float we;
    public Surface wf;
    public int wg;
    public boolean x7;
    public String x9;
    public int xd;
    public int xe;
    public C470280IPn xf;
    public int xg;
    public int y7;
    public String y9;
    public int yd;
    public int ye;
    public String yf;
    public int yg;
    public C2378381Hwn z7;
    public int zd;
    public int ze;
    public int zf;
    public int zg;
    public static final AtomicInteger gh = new AtomicInteger(0);
    public static boolean hh = true;
    public static final Lock ih = new ReentrantLock();
    public static C469070IKw jh = null;
    public static boolean kh = false;
    public static boolean lh = false;
    public static final Map<Surface, Boolean> nh = new ConcurrentHashMap(15);
    public static String oh = null;
    public final Set<Integer> k4 = new HashSet();
    public int l4 = LivePhotoEditExperiments.DEFAULT;
    public int m4 = -1;
    public int q4 = 0;
    public boolean r4 = false;
    public String s4 = "h264";
    public boolean t4 = false;
    public boolean u4 = false;
    public boolean v4 = false;
    public boolean w4 = false;
    public boolean x4 = false;
    public boolean y4 = false;
    public boolean z4 = false;
    public boolean A4 = false;
    public boolean B4 = false;
    public boolean C4 = false;
    public boolean D4 = false;
    public int E4 = 0;
    public int F4 = 0;
    public int G4 = -1;
    public int H4 = 0;
    public int I4 = 0;
    public int J4 = 0;
    public int K4 = 3;
    public int L4 = 0;
    public int M4 = 0;
    public int N4 = 0;
    public int O4 = 0;
    public int P4 = 0;
    public int Q4 = 0;
    public int R4 = 0;
    public int S4 = 0;
    public boolean T4 = false;
    public int U4 = 0;
    public int V4 = 0;
    public int W4 = 0;
    public int X4 = 0;
    public int Y4 = 0;
    public boolean Z4 = false;
    public boolean a5 = false;
    public int b5 = 0;
    public int c5 = 0;
    public int d5 = 0;
    public int e5 = 0;
    public int f5 = 0;
    public int g5 = 0;
    public int h5 = 0;
    public int i5 = 0;
    public String j5 = "";
    public int k5 = 0;
    public int l5 = 0;
    public int m5 = 1;
    public int n5 = 1;
    public int o5 = 0;
    public int p5 = -1;
    public int q5 = 0;
    public int r5 = 0;
    public int s5 = 0;
    public int t5 = 0;
    public int u5 = 10;
    public int v5 = 300;
    public int w5 = 3;
    public int x5 = 0;
    public int y5 = 0;
    public int z5 = 10;
    public int A5 = 300;
    public int B5 = 3;
    public int C5 = 0;
    public int D5 = 0;
    public int E5 = -1;
    public int F5 = 2;
    public int G5 = 1;
    public int H5 = 0;
    public int I5 = 0;
    public int J5 = 1;
    public int K5 = 0;
    public int L5 = 0;
    public int M5 = 0;
    public int N5 = 0;
    public int O5 = 0;
    public int P5 = -1;
    public int Q5 = 0;
    public float R5 = 0.25f;
    public float S5 = -18.0f;
    public float T5 = 8.0f;
    public float U5 = 0.007f;
    public float V5 = 0.0f;
    public float W5 = 0.0f;
    public float X5 = 0.0f;
    public float Y5 = 200.0f;
    public float Z5 = 3.0f;
    public int a6 = 0;
    public float b6 = 0.0f;
    public float c6 = 0.0f;
    public float d6 = 0.0f;
    public float e6 = 0.0f;
    public float f6 = 0.0f;
    public int g6 = 0;
    public int h6 = 0;
    public boolean i6 = false;
    public String j6 = "";
    public String k6 = "";
    public String l6 = "";
    public String m6 = "";
    public boolean n6 = false;
    public int o6 = -2;
    public int p6 = -1;
    public int q6 = 0;
    public int r6 = 0;
    public int s6 = 0;
    public int t6 = 0;
    public int u6 = 5000;
    public int v6 = 0;
    public int w6 = 0;
    public int x6 = 0;
    public int y6 = 30;
    public int z6 = 5;
    public boolean A6 = true;
    public int B6 = 0;
    public float C6 = 50.0f;
    public int D6 = 0;
    public int E6 = 0;
    public int F6 = 0;
    public int G6 = 0;
    public int H6 = 1;
    public int I6 = -1;
    public int J6 = 0;
    public int L6 = 0;
    public int M6 = 0;
    public int N6 = 0;
    public int O6 = 0;
    public int P6 = 0;
    public int Q6 = 0;
    public int R6 = 0;
    public int S6 = 0;
    public int T6 = 0;
    public int U6 = 0;
    public int V6 = 4;
    public int W6 = 0;
    public int X6 = 0;
    public int Y6 = 0;
    public int Z6 = 0;
    public int a7 = 0;
    public int b7 = 0;
    public int c7 = 0;
    public boolean d7 = false;
    public InterfaceC469200ILj i7 = null;
    public C0IM4 r7 = null;
    public final LinkedList<Pair<Surface, Integer>> s7 = new LinkedList<>();
    public C0IMT t7 = null;
    public long F7 = -1;
    public long G7 = -1;
    public long H7 = -1;
    public int L7 = 0;
    public Resolution M7 = null;
    public String N7 = "";
    public long O7 = 0;
    public boolean X7 = false;
    public boolean Y7 = false;
    public long Z7 = 0;
    public boolean a8 = false;
    public boolean b8 = false;
    public int c8 = 0;
    public int d8 = 0;
    public int e8 = 0;
    public int f8 = 0;
    public int g8 = 0;
    public int h8 = 0;
    public int i8 = 0;
    public int j8 = 0;
    public int k8 = 0;
    public boolean l8 = true;
    public String m8 = "";
    public String n8 = "";
    public String o8 = "";
    public String p8 = "";
    public boolean q8 = false;
    public TTAVPreloaderItem r8 = null;
    public String s8 = "";
    public String t8 = "";
    public String u8 = "";
    public String v8 = "";
    public String w8 = "";
    public boolean x8 = false;
    public boolean y8 = false;
    public TTVideoEnginePlayItem z8 = null;
    public boolean A8 = true;
    public boolean B8 = true;
    public boolean C8 = true;
    public boolean D8 = true;
    public boolean E8 = true;
    public boolean F8 = true;
    public boolean G8 = false;
    public boolean H8 = true;
    public boolean I8 = false;
    public boolean J8 = false;
    public long L8 = 0;
    public FileDescriptor M8 = null;
    public long N8 = 0;
    public long O8 = 0;
    public IMediaDataSource P8 = null;
    public boolean Q8 = false;
    public int R8 = 0;
    public boolean T8 = false;
    public int U8 = -1;
    public boolean V8 = false;
    public int W8 = 0;
    public HashMap<String, Resolution> X8 = null;
    public boolean Y8 = false;
    public int Z8 = 0;
    public final ArrayList<String> a9 = new ArrayList<>();
    public final ArrayList<String> b9 = new ArrayList<>();
    public String c9 = null;
    public boolean d9 = false;
    public int e9 = 0;
    public int f9 = 0;
    public AudioProcessor g9 = null;
    public int h9 = 0;
    public final C0IKZ i9 = new C0IKZ();
    public int j9 = 0;
    public int k9 = 0;
    public int n9 = 0;
    public boolean o9 = false;
    public boolean p9 = false;
    public String q9 = null;
    public boolean r9 = false;
    public int s9 = 0;
    public final C0IKQ t9 = new C0IKQ();
    public int u9 = -1;
    public int v9 = -1;
    public int z9 = 0;
    public int A9 = 0;
    public int B9 = 0;
    public String C9 = "";
    public int D9 = 0;
    public int E9 = 0;
    public Bundle F9 = null;
    public Bundle G9 = null;
    public int H9 = 0;
    public boolean I9 = false;
    public boolean J9 = false;
    public int K9 = 0;
    public int L9 = 0;
    public String M9 = "";
    public Bundle N9 = null;
    public int S9 = 0;
    public boolean T9 = false;
    public int V9 = 31;
    public boolean W9 = false;
    public final C0IK0 X9 = new C0IK0();
    public int Y9 = 0;
    public int aa = 0;
    public int ba = 0;
    public final Queue<Bundle> ca = new LinkedList();
    public final SparseArray<String> da = new SparseArray<>();
    public Map<Integer, String> ea = null;
    public Map<Integer, String> fa = null;
    public String ga = "";
    public String ha = "";
    public int ia = 0;
    public int ja = 0;
    public int ka = -1;
    public boolean la = false;
    public boolean ma = false;
    public boolean oa = false;
    public boolean pa = false;
    public boolean qa = false;
    public boolean ra = true;
    public int sa = 0;
    public int ta = 2;
    public int ua = 0;
    public String va = null;
    public int wa = 0;
    public int xa = 1;
    public int ya = 0;
    public int za = 0;
    public int Aa = 0;
    public int Ba = 0;
    public int Ca = 0;
    public int Da = 0;
    public int Ea = 0;
    public int Fa = 0;
    public int Ga = 0;
    public int Ha = 0;
    public int Ia = 0;
    public int Ja = 1;
    public int Ka = 0;
    public int La = -1;
    public int Ma = 0;
    public int Na = 1;
    public boolean Oa = false;
    public long Pa = 0;
    public int Qa = 0;
    public int Ra = 0;
    public int Sa = 0;
    public int Ta = 0;
    public int Ua = 0;
    public int Va = 0;
    public int ab = 0;
    public int bb = 0;
    public int cb = 1000;
    public float db = 0.0f;
    public int eb = 0;
    public int fb = 0;
    public int gb = 0;
    public final long hb = System.currentTimeMillis();
    public int ib = 0;
    public int jb = 0;
    public int kb = 0;
    public int lb = 0;
    public int mb = 0;
    public int nb = 0;
    public int ob = 1;
    public int pb = 0;
    public int qb = 0;
    public int rb = 0;
    public int sb = 1;
    public int tb = 1;
    public int ub = 2;
    public int vb = 1048576;
    public int wb = 409600;
    public int xb = 5000;
    public int yb = 10000;
    public int zb = 0;
    public int Ab = 0;
    public int Bb = 5000000;
    public int Cb = 0;
    public int Db = 0;
    public int Eb = 1;
    public long Fb = 0;
    public long Gb = 0;
    public final C0ILR Hb = new C0ILR();
    public int Ib = 0;
    public String Jb = "";
    public int Kb = -1;
    public int Lb = 0;
    public int Mb = 0;
    public boolean Nb = false;
    public boolean Ob = false;
    public int Pb = 0;
    public int Rb = 0;
    public int Sb = 0;
    public int Tb = 0;
    public int Ub = 2;
    public int Vb = -1;
    public int Wb = -1;
    public long Xb = -1;
    public long Yb = -1;
    public long Zb = -1;
    public long ac = -1;
    public long bc = -1;
    public long cc = -1;
    public float dc = -1.0f;
    public float ec = -1.0f;
    public float fc = -1.0f;
    public float gc = -1.0f;
    public int hc = -1;
    public String ic = null;
    public String jc = null;
    public String kc = "";
    public String lc = "";
    public String mc = "";
    public int nc = 0;
    public C0IKX oc = new C0IKX();
    public final Map pc = new HashMap();
    public int rc = 0;
    public boolean sc = false;
    public int tc = 0;
    public int vc = LivePhotoEditExperiments.DEFAULT;
    public int wc = 0;
    public int xc = 0;
    public int yc = 0;
    public int zc = 4;

    @Override // X.InterfaceC2178721A8l
    public final void setExternLogListener(C0IMR c0imr, String str) {
    }

    @Override // X.InterfaceC2178721A8l
    public final void setFFmpegProtocolObject(C0IMM c0imm) {
    }

    @Override // X.InterfaceC2178721A8l
    public final void setStrategySource(InterfaceC470380IPx interfaceC470380IPx) {
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean getCacheControlEnabled() {
        return this.G8;
    }

    @Override // X.InterfaceC2178721A8l
    public final Context getContext() {
        return this.d;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getCurrentQualityDesc() {
        return this.ha;
    }

    @Override // X.InterfaceC2178721A8l
    public final int getCurrentQualityType() {
        return this.ja;
    }

    @Override // X.InterfaceC2178721A8l
    public final Resolution getCurrentResolution() {
        return this.I7;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getDirectUrl() {
        return this.v;
    }

    @Override // X.InterfaceC2178721A8l
    public final C0IKX getGearStrategyEngineConfig() {
        return this.oc;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getGroupID() {
        return this.p8;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getHash() {
        return this.Me;
    }

    @Override // X.InterfaceC2178721A8l
    public final IVideoModel getIVideoModel() {
        return this.u7;
    }

    @Override // X.InterfaceC2178721A8l
    public final IVideoEventLogger getLogger() {
        return this.z7;
    }

    @Override // X.InterfaceC2178721A8l
    public final MediaPlayer getMediaPlayer() {
        return this.e;
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean getMirrorHorizontal() {
        return this.Z4;
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean getMirrorVertical() {
        return this.a5;
    }

    @Override // X.InterfaceC2178721A8l
    public final int getPlayAPIVersion() {
        return this.i5;
    }

    @Override // X.InterfaceC2178721A8l
    public final PlaybackParams getPlaybackParams() {
        return this.o;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getQualityDescBeforeDowngrade() {
        return this.N7;
    }

    @Override // X.InterfaceC2178721A8l
    public final Resolution getResolutionBeforeDowngrade() {
        return this.M7;
    }

    @Override // X.InterfaceC2178721A8l
    public final int getRotation() {
        return this.Y4;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getSubTag() {
        return this.b;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getTag() {
        return this.a;
    }

    @Override // X.InterfaceC2178721A8l
    public final VideoSurface getTextureSurface() {
        return this.m9;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getTraceId() {
        return this.Qd;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getVideoID() {
        return this.e7;
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isDashSource() {
        return this.x4;
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isPrepared() {
        return this.f1605J;
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isReleased() {
        return this.K;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0247 A[PHI: r13
      0x0247: PHI (r13v10 boolean) = (r13v7 boolean), (r13v11 boolean) binds: [B:143:0x0242, B:145:0x0245] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0251 A[PHI: r13
      0x0251: PHI (r13v8 boolean) = (r13v10 boolean), (r13v11 boolean) binds: [B:147:0x024f, B:145:0x0245] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x08ae  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0913  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x0f19  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLL(java.lang.String r21, java.util.Map<java.lang.String, java.lang.String> r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 4510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LJLLLL(java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x05b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLL(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 6486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LJJJLL(int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0d07 A[PHI: r4
      0x0d07: PHI (r4v25 int) = (r4v24 int), (r4v26 int) binds: [B:362:0x0d80, B:340:0x0d05] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r3v152 */
    /* JADX WARN: Type inference failed for: r3v153 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(com.ss.ttvideoengine.model.IVideoModel r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 4501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LJJJIL(com.ss.ttvideoengine.model.IVideoModel):void");
    }

    @Override // X.AbstractC468780IJt
    public final void LJIJ() {
        super.LJIJ();
        this.e.setIntOption(823, this.wa);
        this.e.setIntOption(619, this.ya);
        this.e.setIntOption(828, this.za);
        this.e.setIntOption(1601, this.Aa);
        this.e.setIntOption(1602, this.Ba);
        this.e.setIntOption(1800, this.Ca);
        this.e.setIntOption(1900, this.Ga);
        this.e.setIntOption(1901, this.Ha);
        this.e.setIntOption(1902, this.Ia);
        this.e.setIntOption(870, this.xe);
        this.e.setIntOption(853, this.oe);
        this.e.setIntOption(829, this.pe);
        this.e.setIntOption(854, this.qe);
        this.e.setIntOption(185, this.xa);
        this.e.setIntOption(201, this.e9);
        this.e.setIntOption(95, this.q5);
        this.e.setIntOption(96, this.r5);
        this.e.setIntOption(133, this.k5);
        this.e.setIntOption(81, this.y6);
        this.e.setIntOption(9, this.z6 * 1000000);
        this.e.setIntOption(197, this.n5);
        this.e.setIntOption(253, this.Lb);
        int i = this.m5;
        if (i == 0) {
            this.e.setIntOption(183, i);
        }
        this.e.setIntOption(42406, this.G4);
        this.e.setIntOption(827, this.g5);
        this.e.setIntOption(67, this.f5);
        this.e.setIntOption(86, this.h5);
        this.e.setIntOption(110, this.u6);
        this.e.setIntOption(111, this.K8);
        this.e.setIntOption(159, this.F5);
        this.e.setIntOption(195, this.H5);
        this.e.setIntOption(79, this.m4);
        this.e.setIntOption(66, this.l4);
        int i2 = this.q4;
        if (i2 != 0 && this.G8) {
            this.e.setIntOption(24, i2);
        }
        this.e.setIntOption(83, this.e5);
        this.e.setIntOption(37, this.H4);
        this.e.setIntOption(38, this.I4);
        this.e.setIntOption(36, this.J4);
        int i3 = EngineGlobalConfig.getInstance().LIZIZ;
        if (i3 != -1) {
            this.e.setIntOption(56, i3);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set renderType from static context, renderType:");
                sb.append(i3);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
        } else {
            this.e.setIntOption(56, this.K4);
            if (this.m9 == null && this.O4 == 1 && this.K4 == 5 && this.zd == 1) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i(LJ(), "enabled HardwareBuffer native render");
                }
                MediaPlayer mediaPlayer = this.e;
                if (mediaPlayer != null) {
                    mediaPlayer.setIntOption(4028, Math.max(1, this.P4));
                    this.e.setIntOption(56, 8);
                }
            }
        }
        this.e.setIntOption(301, this.x6);
        this.e.setIntOption(211, this.L5);
        this.e.setIntOption(247, this.s6);
        this.e.setIntOption(248, this.t6);
        this.e.setIntOption(134, this.s5);
        this.e.setIntOption(1010, this.t5);
        this.e.setIntOption(1011, this.u5);
        this.e.setIntOption(1012, this.v5);
        this.e.setIntOption(1014, this.w5);
        this.e.setIntOption(50302, this.x5);
        this.e.setIntOption(50303, this.y5);
        this.e.setIntOption(50304, this.z5);
        this.e.setIntOption(50305, this.A5);
        this.e.setIntOption(50306, this.B5);
        this.e.setIntOption(1055, this.C5);
        this.e.setIntOption(1056, this.D5);
        int i4 = this.E5;
        if (i4 != -1) {
            this.e.setIntOption(1057, i4);
        }
        this.e.setIntOption(192, this.G5);
        this.e.setIntOption(358, this.B6);
        this.e.setIntOption(278, this.Ta);
        this.e.setIntOption(276, this.Sa);
        this.e.setIntOption(263, this.Ra);
        this.e.setIntOption(199, this.I5);
        this.e.setIntOption(256, this.Ub);
        this.e.setIntOption(285, this.bb);
        this.e.setIntOption(286, this.cb);
        this.e.setIntOption(292, this.eb);
        this.e.setIntOption(293, this.fb);
        this.e.setIntOption(297, this.gb);
        this.e.setIntOption(647, this.se);
        LJJIIZ();
        this.e.setIntOption(565, this.Ye);
        this.e.setIntOption(664, this.ef);
        this.e.setIntOption(666, this.Cf);
        this.e.setIntOption(1004, this.J6);
        this.e.setLongOption(668, this.Df);
        this.e.setFloatOption(359, this.C6);
        this.e.setFloatOption(483, this.Wc);
        this.e.setFloatOption(484, this.Xc);
        int i5 = this.Nf;
        if (i5 != -1) {
            this.e.setIntOption(1041, i5);
        }
        if (this.o3.LJFF == 1) {
            this.e.setIntOption(254, this.Sb);
            this.e.setIntOption(400, this.Rb);
            this.e.setIntOption(90, this.v6);
            this.e.setIntOption(215, this.N5);
            this.e.setIntOption(216, this.M5);
            int i6 = this.O5;
            if (i6 == 1) {
                this.e.setIntOption(212, i6);
                this.e.setIntOption(213, this.P5);
            }
            if (this.g8 == 1) {
                this.e.setIntOption(184, 1);
            }
            this.e.setIntOption(279, this.Ua);
            int i7 = this.Va;
            if (i7 == 1) {
                this.e.setIntOption(280, i7);
            }
            this.e.setIntOption(401, this.ab);
        }
        this.e.setIntOption(1744, this.p5);
        if (this.l5 == 1) {
            this.e.setIntOption(189, 1);
        }
        if (this.jb == 1) {
            this.e.setIntOption(312, 1);
        }
        if (EngineGlobalConfig.getInstance().LJFF > 0) {
            this.e.setLongOption(231, EngineGlobalConfig.getInstance().LJFF);
        }
        this.e.setIntOption(223, this.w6);
        if (EngineGlobalConfig.getInstance().LIZLLL >= 0) {
            this.e.setIntOption(1501, EngineGlobalConfig.getInstance().LIZLLL);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ2 = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("set media Player percise loglever:");
                sb2.append(EngineGlobalConfig.getInstance().LIZLLL);
                TTVideoEngineLog.d(strLJ2, StringBuilderCache.release(sb2));
            }
        } else {
            this.e.setIntOption(984, EngineGlobalConfig.getInstance().LIZJ);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ3 = LJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("set media Player loglever:");
                sb3.append(EngineGlobalConfig.getInstance().LIZJ);
                TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb3));
            }
        }
        if (EngineGlobalConfig.getInstance().LJ >= 0) {
            this.e.setIntOption(1502, EngineGlobalConfig.getInstance().LJ);
        }
        AudioProcessor audioProcessor = this.g9;
        if (audioProcessor != null) {
            ((MediaPlayerWrapper) this.e).setAudioProcessor(audioProcessor);
        }
        C0IKZ c0ikz = this.i9;
        c0ikz.getClass();
        for (Map.Entry entry : new HashMap(c0ikz.LIZ).entrySet()) {
            ((MediaPlayerWrapper) this.e).setTraitObject(((Integer) entry.getKey()).intValue(), (TraitObject) entry.getValue());
        }
        this.e.setIntOption(48, this.Kb);
        int i8 = this.b5;
        if (i8 > 0) {
            this.e.setIntOption(252, i8);
        }
        this.e.setIntOption(88, this.J5);
        this.e.setIntOption(97, this.K5);
        this.e.setIntOption(536, this.Bb);
        this.e.setIntOption(537, this.Cb);
        this.e.setIntOption(538, this.Db);
        this.e.setIntOption(539, this.Eb);
        this.e.setIntOption(5003, this.Vc);
        LJJIIZI();
        this.e.setIntOption(542, this.Yc);
        this.e.setIntOption(550, this.Zc);
        this.e.setIntOption(551, this.ad);
        this.e.setIntOption(552, this.bd);
        this.e.setIntOption(556, this.E6);
        this.e.setIntOption(654, this.F6);
        this.e.setIntOption(348, this.G6);
        this.e.setIntOption(557, this.cd);
        this.e.setIntOption(558, this.dd);
        this.e.setIntOption(559, this.ed);
        this.e.setIntOption(257, this.H6);
        this.e.setIntOption(560, this.fd);
        this.e.setIntOption(952, this.Pe);
        this.e.setIntOption(561, this.gd);
        this.e.setIntOption(562, this.hd);
        this.e.setIntOption(322, this.id);
        this.e.setIntOption(761, this.jd);
        this.e.setIntOption(762, this.kd);
        this.e.setIntOption(563, this.ld);
        this.e.setIntOption(564, this.md);
        this.e.setIntOption(566, this.nd);
        this.e.setIntOption(149, this.Ze ? 1 : 0);
        this.e.setIntOption(164, this.od);
        this.e.setIntOption(571, this.pd);
        this.e.setIntOption(572, this.qd);
        this.e.setIntOption(573, this.rd);
        this.e.setIntOption(574, this.sd);
        this.e.setIntOption(575, this.td);
        this.e.setIntOption(576, this.ud);
        int i9 = EngineGlobalConfig.getInstance().LJI;
        if (i9 > 0) {
            this.e.setIntOption(580, i9);
        } else {
            this.e.setIntOption(580, this.vd);
        }
        this.e.setIntOption(582, this.xd);
        this.e.setIntOption(587, this.yd);
        this.e.setIntOption(1050, this.Be);
        this.e.setIntOption(1052, this.Ce);
        this.e.setIntOption(480, this.De);
        this.e.setIntOption(672, this.o5);
        this.e.setIntOption(591, this.zd);
        this.e.setIntOption(673, this.Ad);
        this.e.setIntOption(674, this.Bd);
        this.e.setIntOption(675, this.Cd);
        this.e.setIntOption(676, this.Dd);
        this.e.setIntOption(677, this.Ed);
        this.e.setIntOption(592, this.Fd);
        this.e.setIntOption(593, this.Gd);
        this.e.setIntOption(594, this.Hd);
        this.e.setIntOption(595, this.Id);
        this.e.setIntOption(4001, this.Jd);
        this.e.setIntOption(4002, this.Kd);
        this.e.setIntOption(4003, this.Ld);
        this.e.setIntOption(4005, this.Nd);
        this.e.setIntOption(1071, this.gf);
        this.e.setIntOption(1072, this.hf);
        this.e.setIntOption(1074, this.f77if);
        this.e.setIntOption(1075, this.jf);
        this.e.setIntOption(1076, this.kf);
        this.e.setIntOption(581, this.Q6);
        this.e.setIntOption(4008, this.R6);
        this.e.setIntOption(1079, this.lf);
        this.e.setIntOption(756, this.mf);
        this.e.setIntOption(1094, this.nf);
        this.e.setIntOption(1096, this.of);
        this.e.setIntOption(598, this.T6);
        this.e.setIntOption(1084, this.rf);
        this.e.setIntOption(1098, this.sf);
        this.e.setIntOption(1086, this.tf);
        this.e.setIntOption(42005, this.uf);
        this.e.setIntOption(42016, this.vf);
        this.e.setIntOption(4009, this.U6);
        this.e.setIntOption(4010, this.V6);
        this.e.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_USE_TARGET_WINDOW, this.W6);
        this.e.setIntOption(42049, this.b7);
        this.e.setIntOption(339, this.ee);
        this.e.setIntOption(597, this.le);
        if (this.o3.LJFF <= 0) {
            this.e.setIntOption(4007, this.N6);
        }
        int i10 = this.Qe;
        if (i10 != -1) {
            this.e.setIntOption(982, i10);
        }
        int i11 = this.Re;
        if (i11 != -1) {
            this.e.setIntOption(985, i11);
        }
        int i12 = this.Se;
        if (i12 != -1) {
            this.e.setIntOption(1000, i12);
        }
        int i13 = this.Ef;
        if (i13 != -1) {
            this.e.setIntOption(1070, i13);
        }
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null) {
            MediaPlayer mediaPlayer2 = this.e;
            int videoRefInt = this.I6;
            if (videoRefInt == -1) {
                videoRefInt = iVideoModel.getVideoRefInt(230);
            }
            mediaPlayer2.setIntOption(662, videoRefInt);
        } else {
            this.e.setIntOption(662, this.I6);
        }
        LLII();
        int i14 = this.Te;
        if (i14 != -1) {
            this.e.setIntOption(1003, i14);
            for (int i15 = 0; i15 < this.Ue.size(); i15++) {
                this.e.setStringOption(1002, this.Ue.get(i15));
            }
        }
        int i16 = this.Ve;
        if (i16 != -1) {
            this.e.setIntOption(1005, i16);
        }
        int i17 = this.We;
        if (i17 != -1) {
            this.e.setIntOption(1020, i17);
        }
        int i18 = this.Gf;
        if (i18 != -1) {
            this.e.setIntOption(1007, i18);
        }
        int i19 = this.Hf;
        if (i19 != -1) {
            this.e.setIntOption(1008, i19);
        }
        int i20 = this.If;
        if (i20 != -1) {
            this.e.setIntOption(1009, i20);
        }
        int i21 = this.Xe;
        if (i21 != -1) {
            this.e.setIntOption(1036, i21);
        }
        int i22 = this.Zf;
        if (i22 != -1) {
            this.e.setIntOption(1035, i22);
        }
        if (this.I8) {
            this.e.setIntOption(1063, 1);
        }
        int i23 = this.Jf;
        if (i23 != -1) {
            this.e.setIntOption(1038, i23);
        }
        int i24 = this.Kf;
        if (i24 != -1) {
            this.e.setIntOption(1039, i24);
        }
        int i25 = this.Lf;
        if (i25 != -1) {
            this.e.setIntOption(57, i25);
        }
        int i26 = this.Mf;
        if (i26 != -1) {
            this.e.setIntOption(1040, i26);
        }
        int i27 = this.Of;
        if (i27 != -1) {
            this.e.setIntOption(1034, i27);
        }
        int i28 = this.Pf;
        if (i28 != -1) {
            this.e.setIntOption(1043, i28);
        }
        int i29 = this.Qf;
        if (i29 != -1) {
            this.e.setIntOption(1311, i29);
        }
        int i30 = this.Rf;
        if (i30 != -1) {
            this.e.setIntOption(1044, i30);
        }
        int i31 = this.Sf;
        if (i31 != -1) {
            this.e.setIntOption(1045, i31);
        }
        int i32 = this.Tf;
        if (i32 != -1) {
            this.e.setIntOption(1046, i32);
        }
        int i33 = this.Uf;
        if (i33 != -1) {
            this.e.setIntOption(1049, i33);
        }
        int i34 = this.Vf;
        if (i34 != -1) {
            this.e.setIntOption(1047, i34);
        }
        int i35 = this.Wf;
        if (i35 != -1) {
            this.e.setIntOption(1048, i35);
        }
        int i36 = this.Xf;
        if (i36 != -1) {
            this.e.setIntOption(1316, i36);
        }
        int i37 = this.Yf;
        if (i37 != -1) {
            this.e.setIntOption(1310, i37);
        }
        int i38 = this.cg;
        if (i38 == 1) {
            this.e.setIntOption(475, i38);
        }
        int i39 = this.dg;
        if (i39 != -1) {
            this.e.setIntOption(1313, i39);
        }
        int i40 = this.eg;
        if (i40 != -1) {
            this.e.setIntOption(1321, i40);
        }
        int i41 = this.fg;
        if (i41 != -1) {
            this.e.setIntOption(1326, i41);
        }
        int i42 = this.gg;
        if (i42 != -1) {
            this.e.setIntOption(1327, i42);
        }
        int i43 = this.hg;
        if (i43 != -1) {
            this.e.setIntOption(1328, i43);
        }
        int i44 = this.ig;
        if (i44 != -1) {
            this.e.setIntOption(1329, i44);
        }
        int i45 = this.jg;
        if (i45 != -1) {
            this.e.setIntOption(1330, i45);
        }
        int i46 = this.kg;
        if (i46 != -1) {
            this.e.setIntOption(1332, i46);
        }
        int i47 = this.lg;
        if (i47 != -1) {
            this.e.setIntOption(1325, i47);
        }
        int i48 = this.mg;
        if (i48 != -1) {
            this.e.setIntOption(1333, i48);
        }
        int i49 = this.ng;
        if (i49 != -1) {
            this.e.setIntOption(1334, i49);
        }
        int i50 = this.og;
        if (i50 != -1) {
            this.e.setIntOption(1336, i50);
        }
        int i51 = this.pg;
        if (i51 != -1) {
            this.e.setIntOption(1312, i51);
        }
        int i52 = this.qg;
        if (i52 != -1) {
            this.e.setIntOption(1341, i52);
        }
        int i53 = this.rg;
        if (i53 != -1) {
            this.e.setIntOption(1340, i53);
        }
        int i54 = this.sg;
        if (i54 != -1) {
            this.e.setIntOption(1337, i54);
        }
        int i55 = this.tg;
        if (i55 != -1) {
            this.e.setIntOption(1338, i55);
        }
        int i56 = this.ug;
        if (i56 != -1) {
            this.e.setIntOption(1344, i56);
        }
        int i57 = this.vg;
        if (i57 != -1) {
            this.e.setIntOption(1345, i57);
        }
        int i58 = this.wg;
        if (i58 != -1) {
            this.e.setIntOption(1346, i58);
        }
        int i59 = this.xg;
        if (i59 != -1) {
            this.e.setIntOption(1347, i59);
        }
        int i60 = this.yg;
        if (i60 != -1) {
            this.e.setIntOption(1348, i60);
        }
        int i61 = this.Ag;
        if (i61 != -1) {
            this.e.setIntOption(1355, i61);
        }
        int i62 = this.Z9;
        if ((i62 == 2 || i62 == 4) && this.m9 != null) {
            this.aa = 1;
            this.e.setIntOption(820, 1);
            if (this.Z9 == 4) {
                this.Z = true;
            }
        }
        this.e.setIntOption(333, this.aa);
        MediaPlayer mediaPlayer3 = this.e;
        if (mediaPlayer3 instanceof MediaPlayerWrapper) {
            ((MediaPlayerWrapper) mediaPlayer3).setFrameMetadataListener(new FrameMetadataListener(this) { // from class: X.0IK6
                public final WeakReference<TTVideoEngineImpl> LIZ;

                @Override // com.ss.ttm.player.FrameMetadataListener
                public final /* synthetic */ void didReceivePacket(int i63, long j, long j2, Map map) {
                    FrameMetadataListener.CC.$default$didReceivePacket(this, i63, j, j2, map);
                }

                @Override // com.ss.ttm.player.FrameMetadataListener
                public final void frameDTSNotify(int i63, long j, long j2) {
                }

                @Override // com.ss.ttm.player.FrameMetadataListener
                public final /* synthetic */ void onAbrDecisionInfo(long j, String str) {
                    FrameMetadataListener.CC.$default$onAbrDecisionInfo(this, j, str);
                }

                @Override // com.ss.ttm.player.FrameMetadataListener
                public final void receiveBinarySei(ByteBuffer byteBuffer) {
                }

                @Override // com.ss.ttm.player.FrameMetadataListener
                public final void updateFrameTerminatedDTS(int i63, long j, long j2) {
                }

                @Override // com.ss.ttm.player.FrameMetadataListener
                public final /* synthetic */ void willRenderFrame(int i63, long j, long j2, String str) {
                    FrameMetadataListener.CC.$default$willRenderFrame(this, i63, j, j2, str);
                }

                {
                    this.LIZ = new WeakReference<>(this);
                }

                @Override // com.ss.ttm.player.FrameMetadataListener
                public final void onFrameAboutToBeRendered(int i63, long j, long j2, Map<Integer, String> map) {
                    int i64;
                    VideoSurface videoSurface;
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                    if (tTVideoEngineImpl != null && (videoSurface = tTVideoEngineImpl.m9) != null) {
                        videoSurface.frameMetaCallback(j, j2, map);
                    }
                    if (tTVideoEngineImpl.Sd.LIZIZ()) {
                        HashMap map2 = new HashMap();
                        map2.put("type", Integer.valueOf(i63));
                        map2.put("pts", Long.valueOf(j));
                        map2.put("wallClockTime", Long.valueOf(j2));
                        map2.put("frameData", map);
                        tTVideoEngineImpl.Sd.LJII(421, 0, 0, map2);
                    } else {
                        tTVideoEngineImpl.k7.onFrameAboutToBeRendered(tTVideoEngineImpl.Ig, i63, j, j2, map);
                    }
                    String str = map.get(69);
                    if (tTVideoEngineImpl.Rg && !TextUtils.isEmpty(str) && (i64 = Integer.parseInt(str)) >= 0 && i64 != tTVideoEngineImpl.Sg) {
                        tTVideoEngineImpl.z7.LJJJJIZL(i64, tTVideoEngineImpl.L0.LIZIZ());
                        tTVideoEngineImpl.Sg = i64;
                    }
                }
            });
        }
        if (gh.get() == 0) {
            if (PlayerSettingCenter.getCcv2()) {
                this.y2.LJ(42082, 0);
            } else {
                this.Lg.LIZJ(42082, 0);
            }
        }
        LJJIIJ();
        this.Lg.LIZ(this.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:307:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0206  */
    @Override // X.AbstractC468780IJt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.ss.ttm.player.MediaPlayer r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 2294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LJIIJ(com.ss.ttm.player.MediaPlayer, int, int):void");
    }

    @Override // X.AbstractC468780IJt
    public final String LJ() {
        return this.Ig.logcatTag();
    }

    @Override // X.AbstractC468780IJt
    public final void LJIILIIL() {
        LLFF(true);
    }

    public final boolean LJJIZ() {
        return super.isMute();
    }

    @Override // X.InterfaceC2178721A8l
    public final List<String> getCacheKeys() {
        return new ArrayList(this.a9);
    }

    @Override // X.InterfaceC2178721A8l
    public final InterfaceC470380IPx getStrategySource() {
        return this.xf.LIZIZ;
    }

    @Override // X.InterfaceC2178721A8l
    public final SurfaceHolder getSurfaceHolder() {
        return LLJILLL();
    }

    @Override // X.InterfaceC2178721A8l
    public final InterfaceC2378251Hwa getVideoEngineDataSource() {
        return new C469360ILz(this);
    }

    @Override // X.InterfaceC2178721A8l
    public final float getVolume() {
        return TTHelper.LJIILJJIL(this.d);
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isReportLogEnable() {
        return this.z7.LJLJJI;
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isSupportHDR() {
        throw new UnsupportedOperationException("tob only");
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isSupportSR() {
        throw new UnsupportedOperationException("tob only");
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isSystemPlayer() {
        return LJJJ();
    }

    public final int LJLI() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getCurrentPosition();
    }

    @Override // X.InterfaceC2178721A8l
    public final void autoReleaseInternal() {
        this.P3 = true;
        this.V3 = getCurrentPlaybackTime();
        release();
    }

    @Override // X.InterfaceC2178721A8l
    public final void clearTextureRef() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.setSurfaceTimeOut(null, 0);
        }
        LLJZ();
    }

    @Override // X.InterfaceC2178721A8l
    public final synchronized void createPlayer() {
        if (this.Qb == null) {
            this.Qb = LLIZLLLIL();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final int getAudioLatencyTime() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getIntOption(567, 0);
    }

    @Override // X.InterfaceC2178721A8l
    public final String getCurrentPlayPath() {
        if (this.z) {
            return this.A;
        }
        return this.Hb.LIZ;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getCurrentResolutionCodecType() {
        VideoInfo videoInfo = this.P7;
        if (videoInfo != null) {
            return videoInfo.getValueStr(8);
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final TTVNetClient getNetClientSetByUser() {
        TTVNetClient tTVNetClient = this.g7;
        if (tTVNetClient != null) {
            return tTVNetClient;
        }
        TTVNetClient tTVNetClient2 = C0ILX.LIZ;
        if (tTVNetClient2 != null) {
            return tTVNetClient2;
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getPlayerSessionId() {
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            return c2378381Hwn.LJJIIZ(86);
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final MediaPlayer.TrackInfo[] getTrackInfo() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return null;
        }
        return mediaPlayer.getTrackInfo();
    }

    @Override // X.InterfaceC2178721A8l
    public final VideoModel getVideoModel() {
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel instanceof VideoModel) {
            return (VideoModel) iVideoModel;
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final void saveEvent() {
        this.Sd.LJIIIZ(new ARunnableS347S0100000_11(this, 42));
    }

    @Override // X.InterfaceC2178721A8l
    public final String[] supportedQualityInfos() {
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null) {
            return iVideoModel.getSupportQualityInfos();
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final List<C469740INl> supportedSubInfoList() {
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null) {
            return iVideoModel.getSubInfoList();
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final int[] supportedSubtitleLangs() {
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null) {
            return iVideoModel.getSupportSubtitleLangs();
        }
        return null;
    }

    public final void LJJIII() {
        Surface surface;
        if (LIZIZ(520, this.n6 ? 1 : 0) == 0) {
            return;
        }
        SurfaceHolder surfaceHolderLLJILLL = LLJILLL();
        if (surfaceHolderLLJILLL != null) {
            surface = surfaceHolderLLJILLL.getSurface();
        } else {
            surface = this.i;
        }
        clearSurface(surface, false);
    }

    public final boolean LJJJ() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            int i = this.g;
            if (i != 2 && i != 5) {
                return false;
            }
            return true;
        }
        if (!mediaPlayer.isOSPlayer() && mediaPlayer.getPlayerType() != 5) {
            return false;
        }
        return true;
    }

    public final void LJZL() {
        for (Resolution resolution : Resolution.getAllResolutions()) {
            this.R7.put(resolution, 0);
            this.T7.put(resolution, "");
        }
    }

    public final void LL() {
        this.a9.clear();
        this.b9.clear();
        this.c9 = null;
        ((ConcurrentHashMap) this.bf).clear();
    }

    public final SurfaceHolder LLJILLL() {
        WeakReference<SurfaceHolder> weakReference = this.l;
        if (this.k > 0 && weakReference != null) {
            return weakReference.get();
        }
        return this.j;
    }

    public final boolean LLJJIJI() {
        if (EngineGlobalConfig.getInstance().LJIIJJI == 1) {
            if (this.Ja != 1) {
                return false;
            }
            return true;
        }
        if (this.c5 <= 0) {
            return false;
        }
        return true;
    }

    public final boolean LLJJIJIL() {
        if (!isPlayerType(0) && !isPlayerType(1) && !isPlayerType(3) && !isPlayerType(4)) {
            return false;
        }
        return true;
    }

    public final void LLJLIL() {
        if (this.Sd.LIZIZ()) {
            this.Sd.LJII(404, 0, 0, null);
        } else {
            this.k7.onPrepare(this.Ig);
        }
    }

    public final void LLJLL() {
        if (LIZIZ(656, this.He ? 1 : 0) != 1) {
            LLIILZL();
            if (LIZIZ(BalanceExecutionNormalLow.ID, this.W8) > 0) {
                int i = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJZZIII();
            }
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void forceDraw() {
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZJ(27);
        } else {
            LLJ();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final int getCurrentPlaybackTimeAsync() {
        int i = this.g;
        if (i != 2 && i != 5 && LIZIZ(602, this.se) > 0) {
            return this.re;
        }
        return getCurrentPlaybackTime();
    }

    @Override // X.InterfaceC2178721A8l
    public final float getMaxVolume() {
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
        Context context = this.d;
        if (context == null) {
            return 0.0f;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        int i = 0;
        if (audioManager != null) {
            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3);
            if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume >= 0) {
            }
            return i;
        }
        iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = 0;
        i = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
        return i;
    }

    @Override // X.InterfaceC2178721A8l
    public final void pauseByInterruption() {
        TTVideoEngineLog.i(LJ(), "pause by interruption");
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZJ(11);
        } else {
            LJLLJ();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final Bitmap saveFrame() {
        VideoSurface videoSurface = this.m9;
        Bitmap bitmapSaveFrame = null;
        if (videoSurface == null) {
            return null;
        }
        try {
            bitmapSaveFrame = videoSurface.saveFrame();
            return bitmapSaveFrame;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "safra", "java/lang/Exception", ProfileManager.VERSION);
            return bitmapSaveFrame;
        }
    }

    public final void LJJIIJ() {
        if (this.da.size() != 0 && this.e != null) {
            for (int i = 0; i < this.da.size(); i++) {
                this.e.setStringOption(this.da.keyAt(i), this.da.valueAt(i));
            }
        }
    }

    public final void LJJIIZ() {
        int iLIZJ = C0IN3.LIZ.LIZJ(LIZIZ(566, this.Ye), "native_render_rotation_adapt");
        if (this.H2 > 0) {
            this.C2.setIntOption(566, iLIZJ);
        } else {
            this.Ye = iLIZJ;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("native render rotation adapt: ");
            sb.append(iLIZJ);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LJJIIZI() {
        int iLIZJ = C0IN3.LIZ.LIZJ(LIZIZ(543, this.Yc), "native_yv12_render");
        if (this.H2 > 0) {
            this.C2.setIntOption(543, iLIZJ);
        } else {
            this.Yc = iLIZJ;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enabled native YV12: ");
            sb.append(iLIZJ);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final JSONObject LJJIJLIJ() {
        String str;
        try {
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer == null || mediaPlayer.getIntOption(5000, 0) == 0) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            String stringOption = this.e.getStringOption(5001);
            if (this.e.getIntOption(26, 1) == 1) {
                str = "breakpad crash";
            } else {
                str = "simple crash";
            }
            jSONObject.put(str, stringOption);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv", "dog1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJJJJIZL() throws Throwable {
        this.N = true;
        this.g1 = false;
        C0IKE c0ike = this.o3;
        c0ike.LJIJJ = false;
        c0ike.LJIJJLI = false;
        this.G = false;
        this.R = 0;
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null) {
            iVideoModel.setUpResolution(this.X8);
        }
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJLIIIL(65);
        }
        LJLLL(false);
        this.o3.LJIILL = false;
    }

    public final void LJJJJJ() throws Throwable {
        this.g1 = false;
        C0IKE c0ike = this.o3;
        c0ike.LJIJJ = false;
        c0ike.LJIJJLI = false;
        this.G = false;
        this.N = false;
        this.R = 0;
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null) {
            iVideoModel.setUpResolution(this.X8);
        }
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJLIIIL(65);
        }
        LJLLL(false);
        this.o3.LJIILL = false;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0IKb] */
    public final void LJL() {
        WeakReference<IPlaySessionRef> weakReference;
        String str;
        String str2 = this.Qd;
        this.Qd = C0HKR.LIZIZ(C21717719sK.LJ);
        if (!this.K) {
            this.ah = new IPlaySessionRef(this) { // from class: X.0IKb
                public final WeakReference<TTVideoEngineImpl> LIZ;

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final void strategyOnEvent(int i, int i2, String str3, String str4) {
                }

                {
                    this.LIZ = new WeakReference<>(this);
                }

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final void strategyConfigFloatOption(int i, int i2, float f) {
                    VideoSurface videoSurface;
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                    if (tTVideoEngineImpl == null) {
                        return;
                    }
                    if (i == 0) {
                        tTVideoEngineImpl.setFloatOption(i2, f);
                    } else {
                        if (i != 2 || (videoSurface = tTVideoEngineImpl.m9) == null) {
                            return;
                        }
                        videoSurface.setFloatOption(i2, f);
                    }
                }

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final void strategyConfigIntOption(int i, int i2, int i3) {
                    VideoSurface videoSurface;
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                    if (tTVideoEngineImpl == null) {
                        return;
                    }
                    if (i == 0) {
                        tTVideoEngineImpl.setIntOption(i2, i3);
                    } else {
                        if (i != 2 || (videoSurface = tTVideoEngineImpl.m9) == null) {
                            return;
                        }
                        videoSurface.setIntOption(i2, i3);
                    }
                }

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final void strategyConfigStringOption(int i, int i2, String str3) {
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                    if (tTVideoEngineImpl != null && i == 0) {
                        tTVideoEngineImpl.setStringOption(i2, str3);
                    }
                }

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final float strategyFetchFloatOption(int i, int i2, float f) {
                    VideoSurface videoSurface;
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                    if (tTVideoEngineImpl == null) {
                        return f;
                    }
                    if (i == 0) {
                        return tTVideoEngineImpl.getFloatOption(i2);
                    }
                    if (i == 2 && (videoSurface = tTVideoEngineImpl.m9) != null) {
                        return videoSurface.getFloatOption(i2);
                    }
                    return f;
                }

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final int strategyFetchIntOption(int i, int i2, int i3) {
                    VideoSurface videoSurface;
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                    if (tTVideoEngineImpl == null) {
                        return i3;
                    }
                    if (i == 0) {
                        return tTVideoEngineImpl.LJJIJIL(i2);
                    }
                    if (i == 2 && (videoSurface = tTVideoEngineImpl.m9) != null) {
                        return videoSurface.getIntOption(i2);
                    }
                    return i3;
                }

                @Override // com.bytedance.vcloud.strategy.IPlaySessionRef
                public final String strategyFetchStringOption(int i, int i2, String str3) {
                    VideoSurface videoSurface;
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                    if (tTVideoEngineImpl == null) {
                        return str3;
                    }
                    if (i == 0) {
                        return tTVideoEngineImpl.LJJIL(i2);
                    }
                    if (i == 2 && (videoSurface = tTVideoEngineImpl.m9) != null) {
                        return videoSurface.getStringOption(i2);
                    }
                    return str3;
                }
            };
            weakReference = new WeakReference<>(this.ah);
            str = this.Qd;
        } else {
            weakReference = null;
            str = null;
        }
        this.C3 = C0IOV.LIZ.LJIIIZ().relatePlaySessionRef(str, str2, weakReference);
    }

    public final void LJLLJ() {
        TTVideoEngineLog.i(LJ(), "_pause ");
        if (!this.f1605J) {
            this.H = true;
            return;
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            TTVideoEngineLog.i(LJ(), "player will pause by interruption");
            mediaPlayer.pause();
            this.n = 2;
        }
    }

    public final void LJLZ() {
        TTVideoEngineLog.i(LJ(), "refresh surface");
        if (this.Dg) {
            return;
        }
        this.Dg = true;
        VideoSurface videoSurface = this.m9;
        if (videoSurface == null) {
            C468830IJy c468830IJy = this.Sd;
            if (c468830IJy != null && c468830IJy.LIZIZ()) {
                this.Sd.LJII(424, 0, 0, null);
                return;
            }
            C469420IMf c469420IMf = this.k7;
            if (c469420IMf == null) {
                return;
            }
            c469420IMf.onRefreshSurface(this.Ig);
            return;
        }
        this.Eg = true;
        videoSurface.setIntOption(133, 1);
    }

    public final void LLIFFJFJJ() {
        if (this.m9 != null) {
            while (this.s7.peek() != null) {
                Pair<Surface, Integer> pairPoll = this.s7.poll();
                this.m9.setExtraRenderSurface((Surface) pairPoll.first, ((Integer) pairPoll.second).intValue());
            }
        }
    }

    public final void LLJ() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("forceDraw ");
            sb.append(this.m9);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        VideoSurface videoSurface = this.m9;
        if (videoSurface != null) {
            videoSurface.setIntOption(25, 1);
        }
    }

    public final boolean LLJJIJIIJIL() {
        VideoSurface videoSurface = this.m9;
        boolean z = true;
        if (videoSurface == null ? this.Xg != 1 : videoSurface.getIntOption(15) != 1) {
            z = false;
        }
        boolean zLIZJ = this.t9.LIZJ();
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isplaybackUsedSharpen = ");
        sb.append(zLIZJ);
        sb.append("ret = ");
        sb.append(z);
        TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        return z;
    }

    public final void LLJJJJLIIL() {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        int i2 = dataLoaderHelper.LJJLIIIJILLIZJL;
        if (i2 == IVideoEventLogger.MdlInitializeState.InitializeError.ordinal()) {
            String str = dataLoaderHelper.LJJLIIIJJIZ;
            if (str == null) {
                str = null;
            } else {
                dataLoaderHelper.LJJLIIIJJIZ = null;
            }
            this.z7.LJLL(176, str);
        }
        this.z7.LJJZZI(175, i2);
    }

    public final void LLJJL() {
        String str = this.e7;
        Hashtable<String, C469620IMz> hashtable = C469600IMx.LIZIZ;
        if (!TextUtils.isEmpty(str)) {
            C469600IMx.LIZIZ.remove(str);
        }
        try {
            C469470IMk.LIZIZ(this.Ne);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv", "mdlfet1rem", "java/lang/Throwable", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "fetcherMakerNew exception " + th);
            }
        }
        this.Ne = null;
    }

    public final String LLJLLIL() {
        String str;
        int i = C21717719sK.LIZ;
        String strLJJIIZI = this.z7.LJJIIZI();
        if (TextUtils.isEmpty(strLJJIIZI)) {
            strLJJIIZI = "null";
        }
        String str2 = C2378241HwZ.LJLILLLLZI;
        if (TextUtils.isEmpty(this.a)) {
            str = "default";
        } else {
            str = this.a;
        }
        return String.format("appId:%d,os:Android,traceId:%s,appSessionId:%s,tag:%s", Integer.valueOf(i), strLJJIIZI, str2, str);
    }

    public final void LLLFZ() {
        VideoSurface videoSurface = this.m9;
        SurfaceHolder surfaceHolderLLJILLL = LLJILLL();
        if (surfaceHolderLLJILLL != null && videoSurface != null) {
            Rect surfaceFrame = surfaceHolderLLJILLL.getSurfaceFrame();
            if (surfaceFrame != null && TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setSurfaceDimensionsToTextureRender vs:");
                sb.append(videoSurface);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            videoSurface.setSurfaceDimensions(surfaceFrame.right - surfaceFrame.left, surfaceFrame.bottom - surfaceFrame.top);
        }
    }

    public final boolean LLLIIII() {
        if (this.m9 != null && this.v1 != 1 && this.K6 == 1) {
            C0IKE c0ike = this.o3;
            if (!c0ike.LJIILIIL && !this.X7 && c0ike.LIZJ == 1 && this.n == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LLLIIIL() {
        if (this.X7 && this.Ae) {
            return;
        }
        if (this.Sd.LIZIZ()) {
            this.Sd.LJII(406, 0, 0, this.Qd);
        } else {
            this.k7.onRenderStart(this.Ig);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void createPlayerAsync() {
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZJ(34);
            return;
        }
        TTVideoEngineLog.i(LJ(), "create player async");
        if (this.Qb != null) {
            return;
        }
        this.Qb = LLIZLLLIL();
    }

    @Override // X.InterfaceC2178721A8l
    public final Surface getSurface() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSurface:");
            sb.append(C13Y0.LJ(this.i));
            sb.append(", this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        return this.i;
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final boolean isMute() {
        boolean z = this.Z;
        C0IKE c0ike = this.o3;
        if (c0ike.LIZIZ != 3 || (!c0ike.LJIJJ && this.n != 2)) {
            return z;
        }
        if (this.Sd.LIZ(true)) {
            this.Sd.LJIIJ(155, -1L);
            this.Sd.LIZLLL.setDataPosition(0);
            if (this.Sd.LIZLLL.readInt() == 1) {
                return true;
            }
            return false;
        }
        return super.isMute();
    }

    @Override // X.InterfaceC2178721A8l
    public final void notifyCacheEnd() {
        if (this.o7 != null) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notify cache end. source id: ");
                sb.append(this.c9);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
            videoEngineInfos.setKey("mdlcacheend");
            LLJL(videoEngineInfos, true);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void pause() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause,");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZJ(2);
        } else {
            LJJJJ();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void preDemux() throws Throwable {
        String strLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preDemux,");
        sb.append(this);
        TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZJ(25);
        } else {
            LJJJJIZL();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void prepare() throws Throwable {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepare,");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZJ(22);
        } else {
            LJJJJJ();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean supportByteVC1Playback() {
        if (this.Sd.LIZ(true)) {
            this.Sd.LJIIJ(156, -1L);
            this.Sd.LIZLLL.setDataPosition(0);
            if (this.Sd.LIZLLL.readInt() == 1) {
                return true;
            }
            return false;
        }
        return LJJLJ();
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean supportByteVC2Playback() {
        if (this.Sd.LIZ(true)) {
            this.Sd.LJIIJ(157, -1L);
            this.Sd.LIZLLL.setDataPosition(0);
            if (this.Sd.LIZLLL.readInt() == 1) {
                return true;
            }
            return false;
        }
        return LJJLJLI();
    }

    @Override // X.InterfaceC2178721A8l
    public final Resolution[] supportedResolutionTypes() {
        if (this.q8 && this.r8 != null) {
            ArrayList arrayList = new ArrayList();
            return (Resolution[]) arrayList.toArray(new Resolution[arrayList.size()]);
        }
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null) {
            return iVideoModel.getSupportResolutions();
        }
        return new Resolution[0];
    }

    public final void LJJII() {
        MediaPlayer mediaPlayer = this.Qb;
        if (mediaPlayer == null) {
            mediaPlayer = this.e;
        }
        VideoSurface videoSurface = this.m9;
        if (mediaPlayer == null || videoSurface == null || videoSurface.getIntOption(133) != -1) {
            return;
        }
        int intOption = mediaPlayer.getIntOption(139, -1);
        if (intOption == -1) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update texturesurface:");
            sb.append(videoSurface);
            sb.append(" render device failed");
            TTVideoEngineLog.e(strLJ, StringBuilderCache.release(sb));
            return;
        }
        String strLJ2 = LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update texturesurface:");
        sb2.append(videoSurface);
        sb2.append(" render device:");
        sb2.append(intOption);
        TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
        videoSurface.setIntOption(133, intOption);
        if (intOption == 1) {
            C468830IJy c468830IJy = this.Sd;
            if (c468830IJy != null && c468830IJy.LIZIZ()) {
                this.Sd.LJII(424, 0, 0, null);
                return;
            }
            C469420IMf c469420IMf = this.k7;
            if (c469420IMf == null) {
                return;
            }
            c469420IMf.onRefreshSurface(this.Ig);
        }
    }

    public final void LJJIJIIJI() {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJIILLIIL(this.c9, this.Ig);
        if (this.a9 != null) {
            for (int i2 = 0; i2 < this.a9.size(); i2++) {
                DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
                dataLoaderHelper.LJI.LJFF(this.a9.get(i2));
            }
            if (C0IQ1.LIZ.LJJJJ(9016) == 1) {
                for (int i3 = 0; i3 < this.a9.size(); i3++) {
                    PlayTaskKeyManager.getInstance().removePlayTask(this.a9.get(i3));
                }
            }
        }
        LL();
        this.Td.clear();
    }

    public final void LJJJJ() {
        this.o3.LJIJJ = false;
        this.z7.LJJJJJ();
        TTVideoEngineLog.i(LJ(), "_pause");
        if (!this.f1605J) {
            this.H = true;
            LLLIILIL(2);
        } else {
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null) {
                TTVideoEngineLog.d(LJ(), "player will pause");
                mediaPlayer.pause();
                LLLIILIL(2);
                LLILLIZIL(2);
            }
            DefaultABRModule defaultABRModule = this.qc;
            if (defaultABRModule != null) {
                defaultABRModule.stop();
                this.z7.LJI.LJJLIL = 0;
            }
        }
        SystemClock.elapsedRealtime();
        C0IKN c0ikn = this.L0;
        if (c0ikn != null) {
            c0ikn.LJ();
        }
        VideoSurface videoSurface = this.m9;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
    }

    public final void LJJJJI() throws Throwable {
        updateDaspSignal(new DaspSignal("set_start_time", this.c8));
        updateDaspSignal(new DaspSignal("prepare_on_main_thread", Intrinsics.areEqual(DaspMLFeatureCenter.LIZIZ.getValue(), ThreadMethodProxy.currentThread())));
        if (this.na == null) {
            C0IK4 c0ik4 = new C0IK4(this, TTHelper.LJIIJJI());
            QmiHandler.setName2(c0ik4, "TTVideoEngineImpl__initUsingHandle_mHandler");
            this.na = c0ik4;
        }
        C0IKE c0ike = this.o3;
        boolean z = true;
        c0ike.LJIJJ = true;
        c0ike.LJIJJLI = false;
        this.G = false;
        this.N = false;
        this.R = 0;
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null) {
            iVideoModel.setUpResolution(this.X8);
        }
        if (this.L) {
            this.z7.LJJZZI(14, 1);
            this.L = false;
        }
        C468940IKj.LIZIZ().LIZ(this.Ig);
        if (!this.g1 && this.f1606O <= 0 && !this.f1605J) {
            z = false;
        }
        LJLLL(z);
        this.o3.LJIILL = false;
    }

    public final void LJJJJJL() {
        C1C7B.LIZ(new C0IMY(this.hb), false);
        this.o3.LJIJJ = false;
        LLIIJLIL(1, false);
        LLJZ();
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.release();
                if (!PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                    this.y2.LIZLLL();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "dor", "java/lang/Exception", ProfileManager.VERSION);
            } catch (Throwable th) {
                this.e = null;
                throw th;
            }
            this.e = null;
            LJJIII();
        }
        DefaultABRModule defaultABRModule = this.qc;
        if (defaultABRModule != null) {
            defaultABRModule.release();
            this.qc = null;
        }
        LJJJJLI();
    }

    public final void LJJJJL() {
        if (!isInHousePlayer()) {
            release();
            return;
        }
        C1C7B.LIZ(new C0IMY(this.hb), false);
        this.o3.LJIJJ = false;
        LLIIJLIL(2, false);
        if (this.e != null) {
            if (LIZIZ(951, this.f1609m) != 0) {
                if (LLJILLL() != null) {
                    this.e.setDisplay(null);
                }
                if (this.i != null) {
                    LLLI(null, 0L, false);
                }
            } else if (LLJILLL() != null || this.i != null) {
                LLLI(null, 0L, false);
            }
            LLJZ();
        }
        MediaPlayer mediaPlayer = this.Qb;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            if (!PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                this.y2.LIZLLL();
            }
            this.Qb = null;
        }
        final MediaPlayer mediaPlayer2 = this.e;
        final DefaultABRModule defaultABRModule = this.qc;
        this.e = null;
        this.qc = null;
        if (mediaPlayer2 != null) {
            C1C7B.LIZ(new Runnable(this, mediaPlayer2, defaultABRModule) { // from class: X.0IKH
                public CallbackRunnable _d_p;
                public final WeakReference<TTVideoEngineImpl> a;
                public MediaPlayer b;
                public IABRModule c;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.b != null) {
                        try {
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                TTVideoEngineLog.i(AbstractC468780IJt.LJFF(this.a.get()), "MyReleaseRunnable release");
                            }
                            this.b.release();
                            TTVideoEngineImpl tTVideoEngineImpl = this.a.get();
                            if (tTVideoEngineImpl != null && !PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                                tTVideoEngineImpl.y2.LIZLLL();
                            }
                            this.b = null;
                            IABRModule iABRModule = this.c;
                            if (iABRModule != null) {
                                iABRModule.release();
                                this.c = null;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.ttv23", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            TTVideoEngineLog.e(AbstractC468780IJt.LJFF(this.a.get()), e.toString());
                        }
                    }
                }

                {
                    this.a = new WeakReference<>(this);
                    this.b = mediaPlayer2;
                    this.c = defaultABRModule;
                }
            }, false);
        }
        LJJJJLI();
    }

    public final void LLFII() {
        final ArrayList arrayList;
        VideoInfo videoInfo;
        if (LIZIZ(BalanceExecutionNormalLow.ID, this.W8) > 0) {
            final ArrayList arrayList2 = new ArrayList(this.b9);
            this.Gb = 0L;
            if (this.Td.size() == 2) {
                arrayList = new ArrayList(this.Td.values());
            } else if (!this.z && !this.y8 && !this.q8 && !this.u && (videoInfo = this.P7) != null && !TextUtils.isEmpty(videoInfo.getValueStr(15))) {
                arrayList = new ArrayList();
                arrayList.add(this.P7.getValueStr(15));
            } else {
                arrayList = new ArrayList(this.a9);
            }
            C1C7B.LIZ(new Runnable(this, arrayList, arrayList2) { // from class: X.0IKK
                public CallbackRunnable _d_p;
                public final ArrayList<String> a;
                public final ArrayList<String> b;
                public final WeakReference<TTVideoEngineImpl> c;

                @Override // java.lang.Runnable
                public final void run() {
                    int missReason;
                    int missReason2;
                    TTVideoEngineImpl tTVideoEngineImpl = this.c.get();
                    if (tTVideoEngineImpl != null && tTVideoEngineImpl.o3.LIZIZ != 5) {
                        String str = tTVideoEngineImpl.e7;
                        String str2 = tTVideoEngineImpl.Mg;
                        ArrayList<String> arrayList3 = this.b;
                        if (arrayList3 != null && arrayList3.size() > 0) {
                            for (int i = 0; i < this.b.size(); i++) {
                                String str3 = this.b.get(i);
                                long cacheFileSizeByFilePath = TTVideoEngine.getCacheFileSizeByFilePath(str3);
                                if (cacheFileSizeByFilePath == 0) {
                                    missReason2 = (int) TTVideoEngine.getMissReason(0, str3, str, str2);
                                } else {
                                    missReason2 = 0;
                                }
                                C0IK4 c0ik4 = tTVideoEngineImpl.na;
                                if (c0ik4 != null) {
                                    c0ik4.sendMessage(Message.obtain(c0ik4, 10, (int) cacheFileSizeByFilePath, missReason2, str3));
                                }
                            }
                            return;
                        }
                        ArrayList<String> arrayList4 = this.a;
                        if (arrayList4 != null && arrayList4.size() > 0) {
                            for (int i2 = 0; i2 < this.a.size(); i2++) {
                                String str4 = this.a.get(i2);
                                long cacheFileSize = TTVideoEngine.getCacheFileSize(str4);
                                if (cacheFileSize == 0) {
                                    missReason = (int) TTVideoEngine.getMissReason(1, str4, str, str2);
                                } else {
                                    missReason = 0;
                                }
                                C0IK4 c0ik42 = tTVideoEngineImpl.na;
                                if (c0ik42 != null) {
                                    c0ik42.sendMessage(Message.obtain(c0ik42, 10, (int) cacheFileSize, missReason, str4));
                                }
                            }
                        }
                    }
                }

                {
                    this.c = new WeakReference<>(this);
                    this.a = arrayList;
                    this.b = arrayList2;
                }
            }, PlayerSettingCenter.getEnableCommonThreadForEngineExceptMDL());
        }
    }

    public final void LLIILZL() {
        long jMax;
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            if (!LLJJIJI()) {
                int i = DataLoaderHelper.LJJLIL;
                DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
                if (dataLoaderHelper.LJJJIL > 0) {
                    C2378561Hx5 c2378561Hx5 = dataLoaderHelper.LJJJJLI;
                    if (c2378561Hx5.LIZ <= 0 || c2378561Hx5.LIZIZ <= 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            C0IKE c0ike = this.o3;
            if (!c0ike.LJIILL && !c0ike.LJIILLIIL) {
                long longOption = mediaPlayer.getLongOption(73, -1L);
                long longOption2 = mediaPlayer.getLongOption(72, -1L);
                int intOption = mediaPlayer.getIntOption(62, 0);
                int intOption2 = mediaPlayer.getIntOption(61, 0);
                if (intOption == 1 && intOption2 == 1) {
                    jMax = Math.max(0L, Math.min(longOption, longOption2));
                } else if (intOption2 == 1) {
                    jMax = Math.max(0L, longOption);
                } else if (intOption != 1) {
                    return;
                } else {
                    jMax = Math.max(0L, longOption2);
                }
                LLLFFI(5, jMax);
                return;
            }
            TTVideoEngineLog.d(LJ(), "_syncPlayInfoToMdl complete");
        }
    }

    public final void LLJZ() {
        if (this.l9 == null) {
            return;
        }
        VideoSurface videoSurface = this.m9;
        if (videoSurface != null) {
            this.Wg = videoSurface.getIntOption(6);
            this.Xg = videoSurface.getIntOption(15);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release video surface : ");
                sb.append(videoSurface);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            LLJIJIL(0, -7880);
            videoSurface.release();
            this.m9 = null;
        }
        this.l9 = null;
        this.ba = 0;
        this.C2.remove(652);
        this.zf = 0;
        TTVideoEngineLog.i(LJ(), "mTextureRenderer become to null");
    }

    public final void LLL() {
        int i = 0;
        this.Wg = 0;
        this.Xg = 0;
        VideoSurface videoSurface = this.m9;
        if (videoSurface == null) {
            return;
        }
        videoSurface.setIntOption(29, 0);
        this.m9.setIntOption(31, 0);
        this.m9.setIntOption(30, 0);
        int i2 = this.J4;
        VideoSurface videoSurface2 = this.m9;
        if (videoSurface2 != null) {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        i = 2;
                    }
                } else {
                    i = 1;
                }
            }
            videoSurface2.setIntOption(26, i);
        }
        if (this.Y4 != 0 || this.a5 || this.Z4) {
            this.m9.setIntOption(25, 1);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final C0ILQ[] getMediaTrackInfos() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            String stringOption = mediaPlayer.getStringOption(473);
            if (!TextUtils.isEmpty(stringOption)) {
                ArrayList arrayList = new ArrayList();
                C0ILQ[] c0ilqArr = null;
                try {
                    try {
                        JSONArray jSONArray = new JSONArray(stringOption);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            JSONObject jSONObject = new JSONObject(jSONObjectOptJSONObject.getString("media_track_info"));
                            jSONObject.put("index", jSONObjectOptJSONObject.getInt("index"));
                            jSONObject.put("type", Integer.parseInt(jSONObject.getString("type")));
                            arrayList.add(new C0ILQ(jSONObject));
                        }
                        c0ilqArr = new C0ILQ[arrayList.size()];
                        arrayList.toArray(c0ilqArr);
                        return c0ilqArr;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "gmedtrainf1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return c0ilqArr;
                    }
                } catch (Throwable unused) {
                    return c0ilqArr;
                }
            }
        }
        return new C0ILQ[0];
    }

    @Override // X.InterfaceC2178721A8l
    public final JSONObject getPlayErrorInfo() {
        if (this.Sd.LIZ(true)) {
            this.Sd.LJIIJ(154, -1L);
            this.Sd.LIZLLL.setDataPosition(0);
            String str = (String) this.Sd.LIZLLL.readValue(getClass().getClassLoader());
            if (!TextUtils.isEmpty(str)) {
                try {
                    return new JSONObject(str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "gpleri", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return null;
                }
            }
            return null;
        }
        return LJJIJLIJ();
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean isplaybackUsedSR() {
        VideoSurface videoSurface = this.m9;
        boolean z = false;
        if (videoSurface == null ? this.Wg == 1 || this.Y9 != 0 : videoSurface.getIntOption(6) == 1 || this.Y9 != 0) {
            z = true;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isplaybackUsedSR ,mPlayBackUsedSR = ");
            sb.append(this.O9);
            sb.append(", mTextureSrOpen = ");
            sb.append(this.s9);
            sb.append(", ret = ");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        return z;
    }

    @Override // X.InterfaceC2178721A8l
    public final void play() throws Throwable {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.o3.LIZIZ == 5) {
            TTVideoEngineLog.e(LJ(), "already released, return");
            LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
            C469520IMp.LIZJ(42, this.p8, !this.g1);
            return;
        }
        Iterator<InterfaceC469220ILl> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZJ(1);
        } else {
            LJJJJI();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void release() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release,");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        Iterator<InterfaceC469220ILl> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.o3.LJIJJLI = true;
        this.f1605J = false;
        this.K = true;
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZJ(4);
        } else {
            LJJJJJL();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void releaseAsync() {
        C1281720jLj c1281720jLj;
        C1281740jLl c1281740jLl = C469180ILh.LIZ;
        if ((c1281740jLl.LIZJ & 512) > 0 && (c1281720jLj = c1281740jLl.LJIIJ) != null) {
            c1281720jLj.LJ();
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseAsync,");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        Iterator<InterfaceC469220ILl> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.o3.LJIJJLI = true;
        this.f1605J = false;
        this.K = true;
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZJ(5);
        } else {
            LJJJJL();
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void start() throws Throwable {
        TTVideoEngineLog.i(LJ(), "start");
        Iterator<InterfaceC469220ILl> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZJ(23);
            return;
        }
        C0IKE c0ike = this.o3;
        c0ike.LJIJJ = true;
        c0ike.LJIJJLI = false;
        this.G = false;
        this.N = false;
        this.R = 0;
        LJLLL(true);
        this.o3.LJIILL = false;
    }

    public final void LJJIFFI() {
        this.z = false;
        this.u = false;
        this.q8 = false;
        this.y8 = false;
        this.x8 = false;
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null && mediaPlayer.getPlayerType() == 0) {
            this.e.release();
            if (!PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                this.y2.LIZLLL();
            }
            this.e = null;
        }
        LJZI();
        LJZL();
        this.i9.LIZIZ();
        this.P8 = null;
        LLJJL();
        C0IKE c0ike = this.o3;
        c0ike.LIZIZ = 0;
        this.P7 = null;
        this.Q7 = null;
        this.u7 = null;
        this.A = null;
        this.e7 = null;
        this.M8 = null;
        this.v = null;
        this.o9 = false;
        c0ike.LJIJI = false;
        c0ike.LJIILJJIL = false;
        this.a8 = false;
        this.b8 = false;
        C0IKN c0ikn = this.L0;
        C0IL1 c0il1 = c0ikn.LIZ;
        c0il1.LIZ = 2;
        c0il1.LIZIZ = 0;
        c0il1.LIZJ = 0L;
        C0IL1 c0il12 = c0ikn.LIZIZ;
        c0il12.LIZ = 2;
        c0il12.LIZIZ = 0;
        c0il12.LIZJ = 0L;
        C0IL1 c0il13 = c0ikn.LIZJ;
        c0il13.LIZ = 2;
        c0il13.LIZIZ = 0;
        c0il13.LIZJ = 0L;
        C0IL1 c0il14 = c0ikn.LJ;
        c0il14.LIZ = 2;
        c0il14.LIZIZ = 0;
        c0il14.LIZJ = 0L;
        c0ike.LJIILL = false;
        this.r9 = false;
        this.uc = 0L;
        this.L = false;
        this.f1606O = 0L;
        this.Q = false;
        ((HashMap) this.U7).clear();
        ((HashMap) this.V7).clear();
        this.re = -1;
        C0IKE c0ike2 = this.o3;
        c0ike2.LJI = -1;
        this.C1 = -1;
        this.H1 = -1;
        this.L1 = -1;
        this.te = -1;
        this.ue = -1;
        this.ve = -1L;
        this.we = 0.0f;
        this.g9 = null;
        this.C4 = false;
        this.B4 = false;
        this.i6 = false;
        this.i7 = null;
        c0ike2.LJIILIIL = false;
        this.Df = 0L;
        this.C2.remove(709);
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJLIIIL(63);
        }
        ((ArrayList) this.Zd).clear();
        ((HashMap) this.S7).clear();
        this.Mg = null;
        if (TTVideoEngine.sResetConfigCenterWhenStop > 0) {
            this.C2.reset();
        }
    }

    public final void LJJLIL() {
        VideoSurface videoSurface;
        int i;
        LLIIJLIL(0, true);
        int iLIZIZ = LIZIZ(991, this.Yf);
        if (iLIZIZ == 1) {
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null && mediaPlayer.getIntOption(1320, 0) == 1) {
                LJLZ();
            } else {
                this.Dg = false;
            }
        }
        if (LIZIZ(27, this.p1) > 0) {
            MediaPlayer mediaPlayer2 = this.e;
            if (mediaPlayer2 != null) {
                mediaPlayer2.reset();
                this.f1605J = false;
            }
            int iLIZIZ2 = LIZIZ(542, this.k9);
            MediaPlayer mediaPlayer3 = this.e;
            if (mediaPlayer3 != null && this.m9 != null && (iLIZIZ2 > 0 || (iLIZIZ == 1 && this.Eg))) {
                mediaPlayer3.setSurfaceTimeOut(null, 0);
            }
            if (LIZIZ(4004, this.Md) > 0 && (i = this.o3.LJI) > 0 && i != 2) {
                LLJZ();
            }
            if (iLIZIZ == 1 && this.Eg) {
                LLJZ();
                this.Eg = false;
            }
            MediaPlayer mediaPlayer4 = this.e;
            if (mediaPlayer4 != null && mediaPlayer4.getPlayerType() == 0) {
                this.e.release();
                if (!PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                    this.y2.LIZLLL();
                }
                this.e = null;
            }
            MediaPlayer mediaPlayer5 = this.Qb;
            if (mediaPlayer5 != null) {
                mediaPlayer5.release();
                if (!PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                    this.y2.LIZLLL();
                }
                this.Qb = null;
            }
            this.o3.LIZIZ = 0;
        }
        VideoSurface videoSurface2 = this.m9;
        if (videoSurface2 != null && videoSurface2.getIntOption(133) == 1) {
            MediaPlayer mediaPlayer6 = this.Qb;
            if (mediaPlayer6 != null || (mediaPlayer6 = this.e) != null) {
                mediaPlayer6.setSurfaceTimeOut(null, 0);
            }
            LLJZ();
            TTVideoEngineLog.i(LJ(), "texturerender connected cpu,reset");
        }
        if (this.Yg > 0 && (videoSurface = this.m9) != null) {
            videoSurface.updateRenderSurface(null);
            LLJZ();
            this.m9 = null;
        }
        TransmitHandler transmitHandler = this.n4;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.o4);
        }
        LJJIJIIJI();
        this.X9.LJIIIZ();
        this.Le = 0;
        this.nc = 0;
        this.oc = new C0IKX();
        this.C2.remove(583);
    }

    public final boolean LJJLJ() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return true;
        }
        try {
            int currentPosition = mediaPlayer.getCurrentPosition();
            int duration = this.e.getDuration();
            long longOption = this.e.getLongOption(72, -1L);
            if (this.e.getIntOption(157, -1) == 5 && this.n == 1 && this.o3.LIZJ == 1 && currentPosition >= 1000 && duration - currentPosition >= 1000 && longOption >= 500) {
                int intOption = this.e.getIntOption(BalanceExecutionNormalLow.ID, 100);
                long longOption2 = this.e.getLongOption(152, -1L);
                int intOption2 = this.e.getIntOption(153, -1);
                float floatOption = this.e.getFloatOption(151, 0.0f);
                if (floatOption > LIZIZ(205, this.s5)) {
                    floatOption /= 2.0f;
                }
                int iLIZIZ = LIZIZ(207, this.F5);
                int i = (((int) floatOption) * iLIZIZ) / (iLIZIZ + 1);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d(LJ(), "cd = " + longOption2 + ", dc = " + intOption2 + ", mdps = " + i + ", vs =" + intOption);
                }
                if (longOption2 <= -350) {
                    if (intOption2 >= (i * 2) / 3 && intOption > 2) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "dos", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public final boolean LJJLJLI() {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return true;
        }
        try {
            int currentPosition = mediaPlayer.getCurrentPosition();
            int duration = this.e.getDuration();
            long longOption = this.e.getLongOption(72, -1L);
            if (this.e.getIntOption(157, -1) == 7 && this.n == 1 && this.o3.LIZJ == 1 && currentPosition >= 1000 && duration - currentPosition >= 1000 && longOption >= 500) {
                int intOption = this.e.getIntOption(BalanceExecutionNormalLow.ID, 100);
                long longOption2 = this.e.getLongOption(152, -1L);
                int intOption2 = this.e.getIntOption(153, -1);
                float floatOption = this.e.getFloatOption(151, 0.0f);
                if (floatOption > LIZIZ(205, this.s5)) {
                    floatOption /= 2.0f;
                }
                int iLIZIZ = LIZIZ(207, this.F5);
                int i = (((int) floatOption) * iLIZIZ) / (iLIZIZ + 1);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d(LJ(), "cd = " + longOption2 + ", dc = " + intOption2 + ", mdps = " + i + ", vs =" + intOption);
                }
                if (longOption2 <= -350) {
                    if (intOption2 >= (i * 2) / 3 && intOption > 2) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "dos1", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public final boolean LJLIIL() throws Throwable {
        C0INU c0inu = this.Ee;
        if (c0inu != null) {
            c0inu.LJI();
        } else {
            this.Ee = new C0INU();
        }
        int iLIZ = this.Ee.LIZ(LIZIZ(38, this.k8), this.d);
        if (iLIZ != 0) {
            if (iLIZ == -1000) {
                LLJLLL(new Error("kTTVideoErrorDomainIntertrustDRM", -9939));
                return false;
            }
            if (iLIZ == -1) {
                LLJLLL(new Error("kTTVideoErrorDomainIntertrustDRM", -9938));
                return false;
            }
            if (iLIZ == -1002) {
                LLJLLL(new Error("kTTVideoErrorDomainIntertrustDRM", -9933));
                return false;
            }
            LLJLLL(new Error("kTTVideoErrorDomainIntertrustDRM", -9938, iLIZ));
            return false;
        }
        if (this.Ee.LJFF() == -1) {
            LLJLLL(new Error("kTTVideoErrorDomainIntertrustDRM", -9938));
            return false;
        }
        this.Ee.LJFF = new InterfaceC469460IMj(this) { // from class: X.0IKD
            public final WeakReference<TTVideoEngineImpl> LIZ;

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
            @Override // X.InterfaceC469460IMj
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() throws java.lang.Throwable {
                /*
                    r5 = this;
                    java.lang.ref.WeakReference<com.ss.ttvideoengine.TTVideoEngineImpl> r0 = r5.LIZ
                    java.lang.Object r3 = r0.get()
                    com.ss.ttvideoengine.TTVideoEngineImpl r3 = (com.ss.ttvideoengine.TTVideoEngineImpl) r3
                    if (r3 != 0) goto Lb
                    return
                Lb:
                    boolean r0 = r3.G
                    if (r0 == 0) goto L10
                    return
                L10:
                    com.ss.ttvideoengine.model.IVideoModel r0 = r3.u7
                    r2 = 2
                    if (r0 == 0) goto L40
                    java.lang.String r1 = r0.getVType()
                    r1.getClass()
                    int r0 = r1.hashCode()
                    switch(r0) {
                        case 103407: goto L4e;
                        case 108321: goto L58;
                        case 3075986: goto L61;
                        default: goto L23;
                    }
                L23:
                    java.lang.String r4 = X.AbstractC468780IJt.LJFF(r3)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "intertrust drm unsupported vtype:"
                    r1.append(r0)
                    com.ss.ttvideoengine.model.IVideoModel r0 = r3.u7
                    java.lang.String r0 = r0.getVType()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.ttvideoengine.utils.TTVideoEngineLog.w(r4, r0)
                L40:
                    X.0INU r1 = r3.Ee
                    if (r1 != 0) goto L6a
                    java.lang.String r1 = X.AbstractC468780IJt.LJFF(r3)
                    java.lang.String r0 = "mIntertrustDrmHelper is null, return."
                    com.ss.ttvideoengine.utils.TTVideoEngineLog.e(r1, r0)
                    return
                L4e:
                    java.lang.String r0 = "hls"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L23
                    r2 = 1
                    goto L40
                L58:
                    java.lang.String r0 = "mpd"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L40
                    goto L23
                L61:
                    java.lang.String r0 = "dash"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto L40
                    goto L23
                L6a:
                    X.0ILR r0 = r3.Hb
                    java.lang.String r0 = r0.LIZ
                    java.lang.String r1 = r1.LIZIZ(r2, r0)
                    boolean r0 = android.text.TextUtils.isEmpty(r1)
                    if (r0 == 0) goto L85
                    com.ss.ttvideoengine.utils.Error r2 = new com.ss.ttvideoengine.utils.Error
                    java.lang.String r1 = "kTTVideoErrorDomainIntertrustDRM"
                    r0 = -9936(0xffffffffffffd930, float:NaN)
                    r2.<init>(r1, r0)
                    r3.LLJLLL(r2)
                    return
                L85:
                    java.util.Map<java.lang.String, java.lang.String> r0 = r3.f7
                    r3.LJLLLL(r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0IKD.LIZ():void");
            }

            {
                this.LIZ = new WeakReference<>(this);
            }

            @Override // X.InterfaceC469460IMj
            public final void onError(Error error) throws Throwable {
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl != null && error != null) {
                    tTVideoEngineImpl.LLJLLL(error);
                }
            }
        };
        if (!TextUtils.isEmpty(this.o8)) {
            this.Ee.LJ(this.o8);
            return true;
        }
        return true;
    }

    public final void LJLJJI() {
        MediaPlayer mediaPlayer = this.e;
        if (!this.o3.LJIILJJIL) {
            LLILIL();
            C2378381Hwn c2378381Hwn = this.z7;
            if (c2378381Hwn != null) {
                c2378381Hwn.LJZ();
            }
            this.o3.LJIILJJIL = true;
            if (PlayerSettingCenter.getEngineInstanceCountReport() || PlayerSettingCenter.getCrosstalkCheckOtherPlayers()) {
                TTVideoEngineMonitor.getInstance(this.d).updateEngineCurActivtyProp(this.Me, C0I2A.LIZ(), C0I2A.LIZLLL());
            }
            if (mediaPlayer == null) {
                return;
            }
        } else {
            if (mediaPlayer == null) {
                return;
            }
            this.H1 = mediaPlayer.getIntOption(141, -1);
            this.te = mediaPlayer.getIntOption(402, -1);
            this.ue = mediaPlayer.getIntOption(403, -1);
        }
        this.o3.LJI = mediaPlayer.getIntOption(157, -1);
        this.C1 = mediaPlayer.getIntOption(158, -1);
        this.L1 = mediaPlayer.getIntOption(140, -1);
        this.ve = mediaPlayer.getLongOption(171, -1L);
        this.we = mediaPlayer.getFloatOption(151, 0.0f);
    }

    public final void LJLLLLLL() throws Throwable {
        String str;
        String str2;
        C0IKN c0ikn = this.L0;
        if (c0ikn != null) {
            c0ikn.LIZ();
        }
        C2378381Hwn c2378381Hwn = this.z7;
        String str3 = this.a;
        if (c2378381Hwn.LJI != null && str3 != null && !str3.isEmpty()) {
            c2378381Hwn.LJI.LJJJIL = str3;
        }
        C2378381Hwn c2378381Hwn2 = this.z7;
        String str4 = this.b;
        if (c2378381Hwn2.LJI != null && str4 != null && !str4.isEmpty()) {
            c2378381Hwn2.LJI.LJJJJ = str4;
        }
        if (this.uc == 0) {
            this.uc = System.currentTimeMillis();
        }
        if (!this.z && !this.u && this.M8 == null && this.P8 == null) {
            if (this.q8) {
                System.currentTimeMillis();
                this.r8.getClass();
                this.r8.getClass();
                LJLJLJ(null);
                this.r8.getClass();
                LJLJI(null);
                this.r8.getClass();
                LLIIJI(null, this.f7);
            } else if (this.y8) {
                LJLJI(this.e7);
                LJLJLJ(this.z8.playURL);
                LLIIJI(this.z8.playURL, this.f7);
            } else if (this.x8) {
                LJLJI(this.e7);
                LJLLILLLL(this.u7);
            } else {
                LJLJI(this.e7);
                LJJZ();
            }
        } else {
            LJLJI(this.e7);
            if (this.z) {
                str = this.A;
            } else {
                str = this.v;
            }
            LJLJLJ(str);
            if (this.z) {
                str2 = this.A;
            } else {
                str2 = this.v;
            }
            LLIIJI(str2, this.f7);
        }
        if (this.e != null && LLJJIJI()) {
            LLLFFI(5, 0L);
        }
    }

    public final void LLF() {
        IVideoModel iVideoModel;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resumed video, shouldplay:");
            sb.append(this.o3.LJIJJ);
            sb.append(", mediaplayer:");
            sb.append(this.e);
            sb.append(", prepared:");
            sb.append(this.f1605J);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null && this.o3.LJIJJ) {
            mediaPlayer.setScreenOnWhilePlaying(true);
            if (!this.f1605J && !LJIILL()) {
                this.H = false;
                return;
            }
            if ((this.n == 0 || this.o3.LJIILL) && !TextUtils.isEmpty(this.e7) && !this.x8 && (iVideoModel = this.u7) != null && this.n7 != null) {
                if (this.Sd.LIZIZ()) {
                    this.Sd.LJII(411, 0, 0, iVideoModel);
                } else {
                    this.n7.onFetchedVideoInfo((VideoModel) iVideoModel);
                }
            }
            mediaPlayer.setIntOption(100, this.c8);
            mediaPlayer.start();
            LJJLL("_renderVideo");
            LLILLIZIL(1);
            if (this.o3.LJIILJJIL) {
                C0IKN c0ikn = this.L0;
                if (c0ikn != null) {
                    c0ikn.LIZLLL();
                }
                LLLIILIL(1);
            }
            if (this.qc != null && this.rc > 0 && LLJJJJ(this.u7)) {
                this.qc.start(TTVideoEngine.sABRAlgorithmType, LIZIZ(LivePhotoEditExperiments.DEFAULT, this.vc));
                this.z7.LJI.LJJLIL = 1;
            }
            if (LLLIIII()) {
                this.m9.setIntOption(33, 1);
            }
            boolean z = !this.f1605J;
            this.I = z;
            C2378391Hwo c2378391Hwo = this.z7.LIZIZ;
            if (c2378391Hwo == null) {
                return;
            }
            c2378391Hwo.V1 = z;
        }
    }

    public final void LLFZ() {
        String dynamicType;
        boolean z;
        ArrayList arrayList = new ArrayList();
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel == null) {
            dynamicType = "";
        } else {
            dynamicType = iVideoModel.getDynamicType();
        }
        VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
        if (this.H2 > 0) {
            if (this.C2.getIntOption(17) == 1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = this.t4;
        }
        if (z && !TextUtils.isEmpty(dynamicType) && dynamicType.equals("segment_base")) {
            VideoInfo videoInfoLLILZ = LLILZ(this.I7, VideoRef.TYPE_VIDEO, this.ea);
            Map<Integer, String> map = this.ea;
            if (map == null) {
                map = new HashMap<>();
            }
            int videoRefInt = this.I6;
            if (videoRefInt == -1) {
                videoRefInt = this.u7.getVideoRefInt(230);
            }
            if (videoRefInt >= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(videoRefInt);
                map.put(42, StringBuilderCache.release(sb));
            }
            VideoInfo videoInfoLLILZ2 = LLILZ(this.I7, VideoRef.TYPE_AUDIO, map);
            if (videoInfoLLILZ != null) {
                arrayList.add(videoInfoLLILZ);
                String valueStr = videoInfoLLILZ.getValueStr(15);
                if (valueStr != null) {
                    this.Td.put(UGCMonitor.TYPE_VIDEO, valueStr);
                }
            }
            if (videoInfoLLILZ2 != null) {
                arrayList.add(videoInfoLLILZ2);
                String valueStr2 = videoInfoLLILZ2.getValueStr(15);
                if (valueStr2 != null) {
                    this.Td.put("audio", valueStr2);
                }
                this.Lc = videoInfoLLILZ2.getValueInt(3);
                this.Q7 = videoInfoLLILZ2;
            }
            videoEngineInfos.setKey("usingUrlInfos");
            videoEngineInfos.setUrlInfos(arrayList);
            LLJL(videoEngineInfos, true);
            return;
        }
        VideoInfo videoInfo = this.P7;
        if (videoInfo == null) {
            return;
        }
        arrayList.add(videoInfo);
        videoEngineInfos.setKey("usingUrlInfos");
        videoEngineInfos.setUrlInfos(arrayList);
        LLJL(videoEngineInfos, true);
    }

    public final void LLIIIILZ() {
        int i;
        if (this.e == null) {
            return;
        }
        int i2 = this.L4;
        if (i2 == 0) {
            TTVideoEngineLog.i(LJ(), "HardwareBuffer render disable");
            return;
        }
        if (i2 == 1 && Build.VERSION.SDK_INT < 29) {
            TTVideoEngineLog.e(LJ(), "HardwareBuffer render unsupported");
            return;
        }
        if (this.M4 == 0 && (i = this.v9) != 20 && i != 22 && i != 23) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HardwareBuffer render unsupported, algType = ");
            sb.append(this.v9);
            TTVideoEngineLog.e(strLJ, StringBuilderCache.release(sb));
            return;
        }
        if (this.zd != 0 && this.K4 != 0) {
            final int i3 = this.N4;
            RenderTrait renderTrait = new RenderTrait(this, i3) { // from class: X.0IN7
                public final String LIZ;
                public VideoSurface LIZIZ;
                public final WeakReference<TTVideoEngineImpl> LIZJ;
                public final int LIZLLL;

                @Override // com.ss.ttm.player.RenderTrait
                public final void onClose() {
                    String str = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("close, videoSurface = ");
                    sb2.append(this.LIZIZ);
                    TTVideoEngineLog.i(str, StringBuilderCache.release(sb2));
                    if (this.LIZIZ != null) {
                        int i4 = this.LIZLLL;
                        if (i4 == 1 || i4 == 2) {
                            TTVideoEngineLog.i(this.LIZ, "detach gl context");
                            this.LIZIZ.detachGLContext();
                        }
                        this.LIZIZ = null;
                    }
                }

                @Override // com.ss.ttm.player.RenderTrait
                public final int onOpen() {
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZJ.get();
                    if (tTVideoEngineImpl == null) {
                        TTVideoEngineLog.e(this.LIZ, "videoEngine invalid");
                        return -1;
                    }
                    this.LIZIZ = tTVideoEngineImpl.m9;
                    String str = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("open, videoSurface = ");
                    sb2.append(this.LIZIZ);
                    TTVideoEngineLog.i(str, StringBuilderCache.release(sb2));
                    VideoSurface videoSurface = this.LIZIZ;
                    if (videoSurface == null) {
                        return -1;
                    }
                    int i4 = this.LIZLLL;
                    if (i4 != 1 && i4 != 2) {
                        return 0;
                    }
                    int iAttachGLContext = videoSurface.attachGLContext();
                    String str2 = this.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("attach gl context, ret = ");
                    sb3.append(iAttachGLContext);
                    TTVideoEngineLog.i(str2, StringBuilderCache.release(sb3));
                    return iAttachGLContext;
                }

                {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MyRenderTrait@0x");
                    sb2.append(Integer.toHexString(hashCode()));
                    String strRelease = StringBuilderCache.release(sb2);
                    this.LIZ = strRelease;
                    this.LIZJ = new WeakReference<>(this);
                    this.LIZLLL = i3;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("version = ");
                    sb3.append(0);
                    sb3.append(" videoEngine = ");
                    sb3.append(this);
                    sb3.append(" renderDirectly = ");
                    sb3.append(i3);
                    TTVideoEngineLog.i(strRelease, StringBuilderCache.release(sb3));
                }

                @Override // com.ss.ttm.player.RenderTrait
                public final int onDrawFrame(HardwareBuffer hardwareBuffer, int[] iArr, int i4) {
                    int i5;
                    try {
                        try {
                            TTVideoEngineImpl tTVideoEngineImpl = this.LIZJ.get();
                            if (tTVideoEngineImpl != null && !tTVideoEngineImpl.o3.LJIJJLI) {
                                VideoSurface videoSurface = this.LIZIZ;
                                if (videoSurface != null) {
                                    int i6 = i4 + tTVideoEngineImpl.Y4;
                                    if (i6 != 0) {
                                        videoSurface.setIntOption(29, i6);
                                    }
                                    int iDrawFrame = this.LIZIZ.drawFrame(hardwareBuffer, iArr);
                                    int i7 = tTVideoEngineImpl.Y4;
                                    if (i7 != 0) {
                                        this.LIZIZ.setIntOption(29, i7);
                                    }
                                    if ((iDrawFrame != 0 || ((i5 = this.LIZLLL) != 1 && i5 != 2)) && hardwareBuffer != null && !hardwareBuffer.isClosed()) {
                                        hardwareBuffer.close();
                                    }
                                    return iDrawFrame;
                                }
                                TTVideoEngineLog.w(this.LIZ, "HardwareBuffer render failed");
                                if (hardwareBuffer != null && !hardwareBuffer.isClosed()) {
                                    hardwareBuffer.close();
                                }
                                return -1;
                            }
                            TTVideoEngineLog.i(this.LIZ, "ignore HardwareBuffer render");
                            if (hardwareBuffer != null && !hardwareBuffer.isClosed()) {
                                hardwareBuffer.close();
                            }
                            return 0;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.ttv12", "odrafra", "java/lang/Exception", ProfileManager.VERSION);
                            TTVideoEngineLog.e(this.LIZ, "HardwareBuffer render exp = " + e);
                            if (hardwareBuffer != null && !hardwareBuffer.isClosed()) {
                                hardwareBuffer.close();
                            }
                            return -1;
                        }
                    } catch (Throwable th) {
                        if (hardwareBuffer != null && !hardwareBuffer.isClosed()) {
                            hardwareBuffer.close();
                        }
                        throw th;
                    }
                }
            };
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set MyRenderTrait@0x");
            sb2.append(Integer.toHexString(renderTrait.hashCode()));
            TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
            this.e.setTraitObject(6, renderTrait);
            int i4 = this.N4;
            if (i4 != 1 && i4 != 2) {
                this.e.setIntOption(4028, 0);
            } else {
                this.e.setIntOption(4028, Math.max(1, this.P4));
            }
            this.e.setIntOption(56, 8);
            return;
        }
        String strLJ3 = LJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("HardwareBuffer render unavailable, renderType = ");
        sb3.append(this.K4);
        TTVideoEngineLog.e(strLJ3, StringBuilderCache.release(sb3));
    }

    public final void LLILLJJLI() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((HashMap) this.S7).entrySet()) {
            Object key = entry.getKey();
            C0ILN c0iln = (C0ILN) entry.getValue();
            if (key != null && c0iln != null) {
                HashMap map = new HashMap();
                map.put("url", key);
                map.put("ip", c0iln.LIZ);
                map.put("dns", c0iln.LIZIZ);
                map.put("dns_cache_open", Integer.valueOf(c0iln.LIZJ));
                map.put("server_dns_open", Integer.valueOf(c0iln.LIZLLL));
                map.put("url_desc", c0iln.LJ);
                if (this.u && !TextUtils.isEmpty(this.p8)) {
                    map.put("gid", this.p8);
                }
                arrayList.add(map);
            }
        }
        if (!this.u) {
            this.z7.LJIJ = arrayList;
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final int getCurrentPlaybackTime() {
        int iLJLI;
        C0IKE c0ike = this.o3;
        int i = c0ike.LIZIZ;
        int i2 = -1;
        if (i != 3) {
            if (this.X7 || i == 4) {
                i2 = this.V;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("state not correct return:");
                sb.append(this.o3.LIZIZ);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            return i2;
        }
        int i3 = this.n;
        if ((i3 == 1 || i3 == 2 || this.f1605J) && !c0ike.LJIJJLI) {
            if (this.L) {
                int i4 = c0ike.LJII;
                if (i4 <= 0) {
                    return -1;
                }
                return i4;
            }
            if (LIZIZ(663, this.Ie ? 1 : 0) != 1 && this.Sd.LIZ(true)) {
                if (!this.Sd.LJIIJ(151, LIZIZ(950, (int) this.Oe))) {
                    return -1;
                }
                this.Sd.LIZLLL.setDataPosition(0);
                return this.Sd.LIZLLL.readInt();
            }
            if (this.X7 || (this.r6 == 0 && this.o3.LJIILIIL)) {
                iLJLI = this.V;
            } else {
                iLJLI = LJLI();
            }
            LLIL(iLJLI);
            return iLJLI;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("playbackstate not correct return:");
            sb2.append(this.n);
            TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
        }
        return -1;
    }

    @Override // X.InterfaceC2178721A8l
    public final C469020IKr getVideoFormatInfo() {
        C469020IKr c469020IKr = new C469020IKr();
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            String stringOption = mediaPlayer.getStringOption(516);
            if (!TextUtils.isEmpty(stringOption)) {
                if (stringOption.indexOf("mp4") > 0) {
                    c469020IKr.LIZ = "mp4";
                } else {
                    int iIndexOf = stringOption.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (iIndexOf < 0) {
                        c469020IKr.LIZ = stringOption;
                    } else {
                        c469020IKr.LIZ = stringOption.substring(0, iIndexOf);
                    }
                }
            }
            c469020IKr.LIZIZ = this.e.getLongOption(171, 0L);
            c469020IKr.LIZJ = this.e.getIntOption(157, -1);
            c469020IKr.LIZLLL = this.e.getIntOption(403, -1);
            c469020IKr.LJ = this.e.getVideoWidth();
            c469020IKr.LJFF = this.e.getVideoHeight();
            c469020IKr.LJI = this.e.getIntOption(555, -1);
            c469020IKr.LJII = this.e.getFloatOption(151, 0.0f);
            c469020IKr.LJIIIIZZ = this.e.getIntOption(158, -1);
            c469020IKr.LJIIIZ = this.e.getIntOption(402, -1);
            c469020IKr.LJIIJ = this.e.getIntOption(553, -1);
            c469020IKr.LJIIJJI = this.e.getIntOption(554, -1);
        }
        return c469020IKr;
    }

    @Override // X.InterfaceC2178721A8l
    public final void stop() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        Iterator<InterfaceC469220ILl> it = TTVideoEngine.sEngineStateListeners.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        this.Fg.clear();
        this.Gg = null;
        C0IKE c0ike = this.o3;
        c0ike.LJIJJ = false;
        this.V8 = false;
        this.o9 = false;
        c0ike.LJIJI = false;
        c0ike.LJIJJLI = true;
        this.ba = 0;
        this.C2.remove(652);
        this.d8 = 0;
        this.C2.remove(24);
        this.e8 = 0;
        this.C2.remove(25);
        this.I8 = false;
        this.C2.remove(984);
        this.J8 = false;
        this.C2.remove(4022);
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZJ(3);
        } else {
            LJJLIL();
        }
    }

    public final void LJJJJLI() {
        if (PlayerSettingCenter.getEngineInstanceCountReport()) {
            TTVideoEngineMonitor.getInstance(this.d).stopObserve(this.Me);
        } else {
            TTVideoEngineMonitor tTVideoEngineMonitor = this.B7;
            if (tTVideoEngineMonitor != null) {
                tTVideoEngineMonitor.stopObserve(this.Me);
            }
        }
        C468940IKj c468940IKjLIZIZ = C468940IKj.LIZIZ();
        TTVideoEngine tTVideoEngine = this.Ig;
        if (tTVideoEngine == null) {
            c468940IKjLIZIZ.getClass();
        } else {
            ((ConcurrentHashMap) c468940IKjLIZIZ.LIZ).remove(Integer.valueOf(tTVideoEngine.hashCode()));
        }
        C437510Gyw.LIZJ(this.d);
        LLJJL();
        C0IKN c0ikn = this.L0;
        if (c0ikn != null) {
            C0IO8 c0io8 = c0ikn.LIZLLL;
            C0IO8.LJI(c0io8.LIZIZ, new ARunnableS150S0200000_11(c0io8, c0ikn.LJI, 23));
        }
        this.i9.LIZIZ();
        this.g9 = null;
        this.r8 = null;
        this.q8 = false;
        this.Xa = null;
        this.Ya = null;
        this.Za = null;
        this.Yd = null;
        this.C4 = false;
        this.B4 = false;
        this.i6 = false;
        this.Le = 0;
        LJJIJIIJI();
        if (this.P3) {
            int i = this.V3;
            if (this.Sd.LIZIZ()) {
                this.Sd.LJII(427, i, 0, null);
            } else {
                this.k7.onVideoEngineAutoReleased(this.Ig, i);
            }
        }
        C0INU c0inu = this.Ee;
        if (c0inu != null) {
            c0inu.LIZLLL();
            this.Ee = null;
        }
        this.o3.LIZIZ = 5;
        C468830IJy c468830IJy = this.Sd;
        Lock lock = c468830IJy.LIZJ;
        if (lock != null) {
            ((ReentrantLock) lock).lock();
            List<Condition> list = c468830IJy.LJIIIIZZ;
            if (list != null && !((ArrayList) list).isEmpty()) {
                for (int i2 = 0; i2 < ((ArrayList) c468830IJy.LJIIIIZZ).size(); i2++) {
                    ((Condition) ((ArrayList) c468830IJy.LJIIIIZZ).get(i2)).signalAll();
                }
                ((ArrayList) c468830IJy.LJIIIIZZ).clear();
            }
            HandlerC468800IJv handlerC468800IJv = c468830IJy.LIZIZ;
            if (handlerC468800IJv != null) {
                QmiHandler.removeCallbacksAndMessages2(handlerC468800IJv, null);
                Looper looper = c468830IJy.LIZIZ.getLooper();
                if (!c468830IJy.LJIIJ || !c468830IJy.LJIIJJI) {
                    ThreadMethodProxy.quit(looper);
                }
                c468830IJy.LIZIZ = null;
            }
            ((ReentrantLock) c468830IJy.LIZJ).unlock();
        }
        if (PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
            this.y2.LIZLLL();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x008b, code lost:
    
        if (LIZIZ(com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow.ID, r7.W8) > 0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LJJZ():void");
    }

    public final void LJZI() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset, this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.o3.LJIJJ = false;
        this.f1605J = false;
        this.V8 = false;
        this.sc = false;
        C2181731AKa c2181731AKa = this.p4;
        if (c2181731AKa != null) {
            c2181731AKa.LIZ = 0.0f;
            c2181731AKa.LIZIZ = 0.0f;
            c2181731AKa.LIZJ = 0;
        }
        ((ConcurrentHashMap) this.f7).clear();
        LLIIJLIL(6, true);
        if (this.e != null) {
            if (this.o3.LJFF == 1 && LIZIZ(977, this.Gf) == -1) {
                LLLI(null, 0L, false);
            }
            if (this.s9 == 1 && this.O9 && this.m9 != null) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ2 = LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("disable sr while _ShutdownOldSource = ");
                    sb2.append(this.s9);
                    TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
                }
                LLJIJIL(0, -7880);
            }
            if (this.T4 && this.U4 == 1) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i(LJ(), "disable aes boost while _ShutdownOldSource");
                }
                LLJI(0);
            }
            C0IKQ c0ikq = this.t9;
            VideoSurface videoSurface = this.m9;
            boolean z = this.o3.LJIILJJIL;
            Iterator<InterfaceC469050IKu> it = c0ikq.LIZ.values().iterator();
            while (it.hasNext()) {
                it.next().LIZ(videoSurface, z);
            }
            VideoSurface videoSurface2 = this.m9;
            if (videoSurface2 != null) {
                videoSurface2.pause(false);
            }
            this.e.reset();
            LJJIII();
        }
        this.p9 = false;
        this.o3.LJIILJJIL = false;
        this.a8 = false;
        this.b8 = false;
        this.r4 = false;
        this.pa = false;
        this.v7 = null;
        this.w7 = null;
        this.sa = 0;
        this.P = false;
        this.z7.LJJJJZ();
        this.F8 = true;
        this.S = true;
        this.X7 = false;
        this.Fe = 0;
        this.F7 = -1L;
        this.G7 = -1L;
        this.Vb = -1;
        this.Wb = -1;
        this.Xb = -1L;
        this.va = null;
        DefaultABRModule defaultABRModule = this.qc;
        if (defaultABRModule != null) {
            defaultABRModule.release();
            this.qc = null;
        }
        this.yf = null;
        this.Oa = false;
        this.I6 = -1;
        this.C2.remove(675);
        this.x1 = 0L;
        this.O7 = 0L;
        this.zf = 0;
        this.Pa = 0L;
        this.Xd = 0L;
        this.Wg = 0;
        this.Xg = 0;
        this.Hg = new CopyOnWriteArraySet();
    }

    public final void LLJZIJLIL() {
        int i;
        this.e.setIntOption(59, this.o3.LJFF);
        if (this.Q5 == 1) {
            this.e.setFloatOption(303, this.R5);
            this.e.setFloatOption(304, this.S5);
            this.e.setFloatOption(306, this.U5);
            this.e.setFloatOption(305, this.T5);
            this.e.setIntOption(643, this.a6);
            this.e.setFloatOption(644, this.V5);
            this.e.setFloatOption(645, this.X5);
            this.e.setFloatOption(646, this.W5);
            this.e.setFloatOption(1151, this.Y5);
            this.e.setFloatOption(1152, this.Z5);
            this.e.setFloatOption(1153, this.b6);
            this.e.setFloatOption(1154, this.c6);
            this.e.setFloatOption(1155, this.d6);
            this.e.setFloatOption(1156, this.e6);
            this.e.setFloatOption(1157, this.f6);
            this.e.setIntOption(1159, this.g6);
            this.e.setIntOption(1160, this.h6);
            this.e.setStringOption(1158, this.j6);
            this.e.setStringOption(1161, this.k6);
            this.e.setStringOption(1162, this.l6);
        }
        this.e.setStringOption(1170, this.m6);
        this.e.setIntOption(224, this.cf);
        this.e.setIntOption(302, this.Q5);
        this.e.setIntOption(370, this.D6);
        this.e.setIntOption(570, this.df);
        this.e.setIntOption(855, this.F4);
        MediaPlayer mediaPlayer = this.e;
        int i2 = 0;
        if (this.g1 && this.H8) {
            i = 0;
        } else {
            i = 1;
        }
        mediaPlayer.setIntOption(196, i);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pre decode auto pause : ");
            sb.append(this.H8);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("read cache mode : ");
            sb2.append(this.g1);
            sb2.append(" start time skip: ");
            sb2.append(this.f9);
            TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
        }
        MediaPlayer mediaPlayer2 = this.e;
        if (!this.g1) {
            i2 = this.ae;
        }
        mediaPlayer2.setIntOption(289, i2);
        this.e.setIntOption(290, this.be);
        this.e.setIntOption(1013, this.f9);
        if (this.ce > 0) {
            TTVideoEngineLog.i(LJ(), "buffer threshold enable");
            this.e.setIntOption(296, 1);
            this.e.setIntOption(294, this.ce);
            this.e.setIntOption(295, this.de);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    @Override // X.InterfaceC2178721A8l
    public final String getAPIString() {
        int i;
        boolean z;
        String stringOption;
        String strLIZ = "c.s.tt.ttv";
        if (!TextUtils.isEmpty(this.w7)) {
            try {
                strLIZ = C0INJ.LIZ();
                i = strLIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, strLIZ, "gapistr", "java/lang/Exception", ProfileManager.VERSION);
                i = 0;
            }
            StringBuilder sb = new StringBuilder(this.w7);
            sb.append(String.format("&method=%d", Integer.valueOf(i)));
            if (!TextUtils.isEmpty(this.yf)) {
                sb.append(String.format("&%s=%s", "force_codec", this.yf));
            }
            String string = sb.toString();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("api string from fallback api:");
                sb2.append(string);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb2));
            }
            return string;
        }
        if (this.h7 != null) {
            HashMap map = new HashMap();
            boolean zTryLoadPlayerPlugin = MediaPlayerWrapper.tryLoadPlayerPlugin();
            String value = TTPlayerConfiger.getValue(14, "");
            if (this.H2 > 0) {
                if (this.C2.getIntOption(17) == 1) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = this.t4;
            }
            if (zTryLoadPlayerPlugin) {
                if (z) {
                    map.put("format_type", "dash");
                }
                if (this.H2 > 0) {
                    stringOption = this.C2.getStringOption(1000);
                } else {
                    stringOption = this.s4;
                }
                if (stringOption.equals("bytevc2")) {
                    map.put("codec_type", "4");
                } else if (stringOption.equals("bytevc1")) {
                    map.put("codec_type", "3");
                }
            } else {
                this.o3.LJFF = 0;
            }
            if (this.g == 2 && LIZIZ(34, this.i8) == 2) {
                map.put("format_type", "mpd");
            }
            if (LIZIZ(312, this.oa ? 1 : 0) != 1 && !this.pa) {
                this.r4 = false;
            } else {
                this.r4 = true;
                map.put("ssl", ProfileManager.VERSION);
            }
            map.put("player_version", value);
            if (this.ge > 1) {
                map.put("barragemask", ProfileManager.VERSION);
            }
            map.put("cdn_type", String.valueOf(this.c5));
            C0IT3.LIZ().getClass();
            if (!TextUtils.isEmpty(this.yf)) {
                map.put("force_codec", this.yf);
            }
            Map<String, String> playerAbility = TTVideoEngine.getPlayerAbility(this.g);
            if (this.Kg && !playerAbility.isEmpty()) {
                try {
                    map.put("TtPlayerSdkOptions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(playerAbility)));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.tt.ttv", "gapistr", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
            TTVideoEngineLog.i(LJ(), map.toString());
            String strApiForFetcher = this.h7.apiForFetcher(map, this.i5);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ2 = LJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("api string from apiForFetcher:");
                sb3.append(strApiForFetcher);
                TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb3));
            }
            return strApiForFetcher;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL() {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LJJIIJZLJL():void");
    }

    public final void LLII() {
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn == null) {
            return;
        }
        c2378381Hwn.LJJZZI(97, this.Ze ? 1 : 0);
        this.z7.LJJZZI(93, this.ld);
        this.z7.LJJZZI(94, this.md);
        this.z7.LJJZZI(55, this.Yc);
        this.z7.LJJZZI(96, C0IOV.LIZ.LJIILJJIL() ? 1 : 0);
        int i = EngineGlobalConfig.getInstance().LJI;
        int i2 = this.vd;
        if (i2 > 0 || i > 0) {
            C2378381Hwn c2378381Hwn2 = this.z7;
            if (i2 > 0) {
                i = i2;
            }
            c2378381Hwn2.LJIJ("bytevc1_decoder_opt", Integer.valueOf(i));
        }
        int i3 = this.g5;
        if (i3 > 0) {
            this.z7.LJIJ("open_voice_early", Integer.valueOf(i3));
        }
        int i4 = this.Ca;
        if (i4 > 0) {
            this.z7.LJIJ("mask_delay_loading", Integer.valueOf(i4));
        }
        int i5 = this.Ea;
        if (i5 > 0) {
            this.z7.LJIJ("mask_range_req", Integer.valueOf(i5));
        }
        int i6 = this.mf;
        if (i6 > 0) {
            this.z7.LJIJ("preload_gear", Integer.valueOf(i6));
        }
        if (this.I8) {
            this.z7.LJIJ("pre_decode", 1);
        }
        int i7 = this.Jf;
        if (i7 > 0) {
            this.z7.LJIJ("async_res", Integer.valueOf(i7));
        }
        int i8 = this.Kf;
        if (i8 > 0) {
            this.z7.LJIJ("a_directbuf", Integer.valueOf(i8));
        }
        int i9 = this.Yf;
        if (i9 > 0) {
            this.z7.LJIJ("auto_disconnect_cpu", Integer.valueOf(i9));
        }
        int i10 = this.Uf;
        if (i10 > 0) {
            this.z7.LJIJ("v_2nd_frame", Integer.valueOf(i10));
        }
        int i11 = this.Vf;
        if (i11 > 0) {
            this.z7.LJIJ("giveback_codec_early", Integer.valueOf(i11));
        }
        int i12 = this.dg;
        if (i12 > 0) {
            this.z7.LJIJ("query_adapt_playback", Integer.valueOf(i12));
        }
        int i13 = this.ig;
        if (i13 > 0) {
            this.z7.LJIJ("codecpool_extend", Integer.valueOf(i13));
        }
        int i14 = this.kg;
        if (i14 > 0) {
            this.z7.LJIJ("opti_hwdec2swdec", Integer.valueOf(i14));
        }
        int i15 = this.Gf;
        if (i15 > 0) {
            this.z7.LJIJ("codec_surface_reuse", Integer.valueOf(i15));
        }
        if (this.t5 > 0) {
            this.z7.LJIJ("decoder_drop", 2);
        } else if (this.s5 > 0) {
            this.z7.LJIJ("decoder_drop", 1);
        }
        if (1 == this.y5) {
            this.z7.LJIJ("hw_decoder_drop", 3);
        } else if (1 == this.C5) {
            this.z7.LJIJ("hw_decoder_drop", 1);
        } else if (1 == this.D5) {
            this.z7.LJIJ("hw_decoder_drop", 2);
        }
        int i16 = this.I5;
        if (i16 > 0) {
            this.z7.LJIJ("skip_audio_out", Integer.valueOf(i16));
        }
        int i17 = this.he;
        if (i17 > 0) {
            this.z7.LJIJ("ai_barrage", Integer.valueOf(i17));
        }
        if (this.Df > 0) {
            this.z7.LJIJ("precise_pause", 1);
        }
        if (this.yd > 0) {
            this.z7.LJIJ("pre_demux", 1);
        }
        int i18 = this.fd;
        if (i18 > 0) {
            this.z7.LJIJ("demux_nonblock_read", Integer.valueOf(i18));
        }
        int i19 = this.Cf;
        if (i19 > 0) {
            this.z7.LJIJ("av_interlaced_check", Integer.valueOf(i19));
        }
        int i20 = this.Tb;
        if (i20 > 0) {
            this.z7.LJIJ("clear_mdl_cache", Integer.valueOf(i20));
        }
        int i21 = this.Ga;
        if (i21 > 0) {
            this.z7.LJIJ("xHEAAC_audio_support", Integer.valueOf(i21));
        }
        int i22 = this.bd;
        if (i22 > 0) {
            this.z7.LJIJ(" no_buffer_update", Integer.valueOf(i22));
        }
        int i23 = this.Qe;
        if (i23 > 0) {
            this.z7.LJIJ("query_win", Integer.valueOf(i23));
        }
        int i24 = this.Se;
        if (i24 > 0) {
            this.z7.LJIJ("mediacodec_async", Integer.valueOf(i24));
        }
        if (this.Nb && this.Ob) {
            this.z7.LJIJ("force_disable_oes_render", 1);
        }
        if (this.zd > 0) {
            this.z7.LJIJ("bytevc2_opt", 1);
        }
        if (this.Ad > 0) {
            this.z7.LJIJ("audiomem_intergration", 1);
        }
        if (this.Bd > 0) {
            this.z7.LJIJ("lower_buffering_capacity", 1);
        }
        if (this.Cd > 0) {
            this.z7.LJIJ("downgrade_asynccodec", 1);
        }
        if (this.Dd > 0) {
            this.z7.LJIJ("mediacodec_sync_clode", 1);
        }
        if (this.Ed > 0) {
            this.z7.LJIJ("seek_buffering", 1);
        }
        if (this.Xf > 0) {
            this.z7.LJIJ("async_set_surface", 1);
        }
        int i25 = this.q4;
        if (i25 > 0) {
            this.z7.LJIJ("cache", Integer.valueOf(i25));
        }
        if (PlayerSettingCenter.getCcv2()) {
            if (this.y2.LIZIZ(42027, 0) > 0) {
                this.z7.LJIJ("out_thread_optimize", 1);
            }
        } else {
            C435030Guw c435030Guw = this.Lg;
            if (c435030Guw != null && c435030Guw.LIZIZ(42027, 0) > 0) {
                this.z7.LJIJ("out_thread_optimize", 1);
            }
        }
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null && iVideoModel.getVideoRefBool(253)) {
            this.z7.LJIJ("mb_refactor", 1);
        }
    }

    public final void LLILIL() {
        MediaPlayer mediaPlayer = this.e;
        if (this.z7 != null && mediaPlayer != null && !this.o3.LJIILJJIL) {
            if (LIZIZ(1301, this.Da) > 0) {
                this.z7.LJIJ("mask_loader", Integer.valueOf(LIZIZ(1301, this.Da)));
            }
            this.z7.LJIJ("change_rec_buf_speed", Integer.valueOf(LIZIZ(990, this.Tf)));
            this.z7.LJIJ("reuse_codec", Integer.valueOf(mediaPlayer.getIntOption(1042, -1)));
            this.z7.LJIJ("mc_monitor", Integer.valueOf(LIZIZ(1111, this.fg)));
            this.z7.LJIJ("create_audiotrack_early", Integer.valueOf(LIZIZ(1110, this.lg)));
            long longOption = mediaPlayer.getLongOption(68, -1L);
            this.z7.LJJLIIIJILLIZJL(1, longOption);
            C2378381Hwn c2378381Hwn = this.z7;
            long longOption2 = mediaPlayer.getLongOption(69, -1L);
            C2378391Hwo c2378391Hwo = c2378381Hwn.LIZIZ;
            if (c2378391Hwo != null) {
                c2378391Hwo.LJJLIIIJLJLI = longOption2;
            }
            C2378381Hwn c2378381Hwn2 = this.z7;
            long longOption3 = mediaPlayer.getLongOption(70, -1L);
            C2378391Hwo c2378391Hwo2 = c2378381Hwn2.LIZIZ;
            if (c2378391Hwo2 != null) {
                c2378391Hwo2.LJJLIIJ = longOption3;
            }
            C2378381Hwn c2378381Hwn3 = this.z7;
            long longOption4 = mediaPlayer.getLongOption(267, -1L);
            C2378391Hwo c2378391Hwo3 = c2378381Hwn3.LIZIZ;
            if (c2378391Hwo3 != null) {
                c2378391Hwo3.LJJLIL = longOption4;
            }
            C2378381Hwn c2378381Hwn4 = this.z7;
            long longOption5 = mediaPlayer.getLongOption(268, -1L);
            C2378391Hwo c2378391Hwo4 = c2378381Hwn4.LIZIZ;
            if (c2378391Hwo4 != null) {
                c2378391Hwo4.LJJLJ = longOption5;
            }
            C2378381Hwn c2378381Hwn5 = this.z7;
            long longOption6 = mediaPlayer.getLongOption(269, -1L);
            C2378391Hwo c2378391Hwo5 = c2378381Hwn5.LIZIZ;
            if (c2378391Hwo5 != null) {
                c2378391Hwo5.LJJLJLI = longOption6;
            }
            C2378381Hwn c2378381Hwn6 = this.z7;
            long longOption7 = mediaPlayer.getLongOption(75, -1L);
            C2378391Hwo c2378391Hwo6 = c2378381Hwn6.LIZIZ;
            if (c2378391Hwo6 != null) {
                c2378391Hwo6.LJJLL = longOption7;
            }
            C2378381Hwn c2378381Hwn7 = this.z7;
            long longOption8 = mediaPlayer.getLongOption(76, -1L);
            C2378391Hwo c2378391Hwo7 = c2378381Hwn7.LIZIZ;
            if (c2378391Hwo7 != null) {
                c2378391Hwo7.LJJZ = longOption8;
            }
            if (C2378381Hwn.LLL != 1 || !PlayerSettingCenter.getEventDegradeForColdBoot()) {
                C2378381Hwn c2378381Hwn8 = this.z7;
                long longOption9 = mediaPlayer.getLongOption(77, -1L);
                C2378391Hwo c2378391Hwo8 = c2378381Hwn8.LIZIZ;
                if (c2378391Hwo8 != null) {
                    c2378391Hwo8.LJJZZI = longOption9;
                }
            }
            C2378381Hwn c2378381Hwn9 = this.z7;
            long longOption10 = mediaPlayer.getLongOption(78, -1L);
            C2378391Hwo c2378391Hwo9 = c2378381Hwn9.LIZIZ;
            if (c2378391Hwo9 != null) {
                c2378391Hwo9.LJJZZIII = longOption10;
            }
            C2378381Hwn c2378381Hwn10 = this.z7;
            String stringOption = mediaPlayer.getStringOption(71);
            if (c2378381Hwn10.LIZIZ != null && !TextUtils.isEmpty(stringOption)) {
                c2378381Hwn10.LIZIZ.LJLLL = stringOption;
            }
            this.z7.LJJIFFI(1, mediaPlayer.getLongOption(156, -1L));
            this.z7.LJJIFFI(0, mediaPlayer.getLongOption(155, -1L));
            this.z7.LJJII(1, mediaPlayer.getLongOption(163, -1L));
            this.z7.LJJII(0, mediaPlayer.getLongOption(162, -1L));
            long longOption11 = mediaPlayer.getLongOption(210, -1L);
            C2378381Hwn c2378381Hwn11 = this.z7;
            C2378391Hwo c2378391Hwo10 = c2378381Hwn11.LIZIZ;
            if (c2378391Hwo10 != null && c2378391Hwo10.LLLZLZ <= 0) {
                c2378391Hwo10.LLLZLZ = longOption11;
            }
            if (longOption > 0) {
                c2378381Hwn11.LJJLIIIJ(longOption);
            }
            long longOption12 = mediaPlayer.getLongOption(622, -1L);
            if (longOption12 > 0) {
                this.z7.LJJLIIIJJI(1, longOption12);
            }
            long longOption13 = mediaPlayer.getLongOption(623, -1L);
            if (longOption13 > 0) {
                this.z7.LJLIIL(66, longOption13);
            }
            this.z7.LJLIIL(67, mediaPlayer.getLongOption(620, -1L));
            this.z7.LJLIIL(68, mediaPlayer.getLongOption(624, -1L));
            this.z7.LJLIIL(78, mediaPlayer.getLongOption(621, -1L));
            this.z7.LJLIIL(69, mediaPlayer.getLongOption(625, -1L));
            this.z7.LJLIIL(70, mediaPlayer.getLongOption(626, -1L));
            this.z7.LJLIIL(71, mediaPlayer.getLongOption(627, -1L));
            this.z7.LJLIIL(72, mediaPlayer.getLongOption(629, -1L));
            this.z7.LJLIIL(73, mediaPlayer.getLongOption(631, -1L));
            this.z7.LJLIIL(74, mediaPlayer.getLongOption(630, -1L));
            this.z7.LJLIIL(75, mediaPlayer.getLongOption(632, -1L));
            this.z7.LJLIIL(76, longOption11);
            this.z7.LJLIIL(77, mediaPlayer.getLongOption(628, -1L));
            this.z7.LJLIIL(87, mediaPlayer.getLongOption(822, -1L));
            this.z7.LJLIIL(88, mediaPlayer.getLongOption(307, -1L));
            this.z7.LJLIIL(120, mediaPlayer.getLongOption(583, -1L));
            this.z7.LJLIIL(BuildConfig.VERSION_CODE, mediaPlayer.getLongOption(588, -1L));
            this.z7.LJLIIL(122, mediaPlayer.getLongOption(584, -1L));
            this.z7.LJLIIL(123, mediaPlayer.getLongOption(589, -1L));
            this.z7.LJLIIL(124, mediaPlayer.getLongOption(585, -1L));
            this.z7.LJLIIL(125, mediaPlayer.getLongOption(590, -1L));
        }
    }

    /* JADX WARN: Type inference failed for: r0v88, types: [X.0IKw, com.ss.texturerender.TextureRenderLog$OnLogListenerExt] */
    public final void LLLII() {
        int i;
        int i2;
        TTVideoEngineLog.i(LJ(), "[SRLog]setupTextureRender");
        int i3 = 0;
        this.zf = 0;
        this.l9 = TextureRenderManager.getManager();
        TTVideoEngineLog.i(LJ(), "get texture renderer start");
        TextureRenderManager textureRenderManager = this.l9;
        if (textureRenderManager == null) {
            this.j9 = 0;
            TTVideoEngineLog.e(LJ(), "couldn't get rendererManager");
            return;
        }
        textureRenderManager.setContext(this.d);
        if (jh == null) {
            ?? r0 = new TextureRenderLog.OnLogListenerExt() { // from class: X.0IKw
                @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
                public final void d(String str, String str2) {
                    TTVideoEngineLog.d(str, str2);
                }

                @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
                public final void e(String str, String str2) {
                    TTVideoEngineLog.e(str, str2);
                }

                @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
                public final void i(String str, String str2) {
                    TTVideoEngineLog.i(str, str2);
                }

                @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
                public final void k(String str, String str2) {
                    TTVideoEngineLog.k(str, str2);
                }

                @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
                public final void t(String str, String str2) {
                    TTVideoEngineLog.t(str, str2);
                }

                @Override // com.ss.texturerender.TextureRenderLog.OnLogListenerExt
                public final void w(String str, String str2) {
                    TTVideoEngineLog.w(str, str2);
                }
            };
            jh = r0;
            TextureRenderLog.setOnLogListenerExt(0, r0);
        }
        int i4 = this.Ug;
        if (i4 >= 0) {
            this.l9.setVRDeviceType(i4);
        }
        if (EngineGlobalConfig.getInstance().LJIIIIZZ > 0) {
            this.Z6 = 1;
        }
        if (EngineGlobalConfig.getInstance().LJIJJLI > 0) {
            this.Z6 = 1;
            this.R9 = false;
        }
        boolean z = this.P9;
        this.O9 = z;
        EffectConfig effectConfig = new EffectConfig();
        C0IKQ c0ikq = this.t9;
        if (c0ikq != null) {
            this.T9 = c0ikq.LIZ(effectConfig);
        }
        if (this.ca.isEmpty() && this.T9) {
            if (z && this.R9) {
                effectConfig.setEffectOpen(5, 1);
            }
            if (!this.l9.isEffectAvailable(effectConfig, 0)) {
                if (z) {
                    this.P9 = false;
                    return;
                }
                return;
            }
        } else if (this.ca.isEmpty() && z && this.R9 && !this.l9.isSRRenderAvaiable(0)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[SRLog]sr instance not exist, useSR:");
                sb.append(z);
                sb.append(", asyncInitSR:");
                sb.append(this.R9);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            this.P9 = false;
            this.X9.LJII(2, -7877);
            return;
        }
        if (this.S9 == 1 && z && this.R9 && !this.l9.isSRRenderAvaiable(0)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "[SRLog]sr instance not exist, async init");
            }
            this.T9 = false;
            this.P9 = false;
            this.X9.LJII(2, -7877);
            this.O9 = true;
            z = false;
        } else {
            this.R9 = false;
            this.T9 = false;
            if (this.l9.isSRRenderAvaiable(0) && (this.P9 || this.O9)) {
                this.O9 = true;
                z = true;
            }
        }
        VideoSurface videoSurfaceLLJJIII = LLJJIII(z);
        if (videoSurfaceLLJJIII == null) {
            this.j9 = 0;
            this.q9 = this.l9.getTextureError();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ2 = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("genOffscreenSurface failed = ");
                sb2.append(this.q9);
                TTVideoEngineLog.e(strLJ2, StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        videoSurfaceLLJJIII.ignoreSRResolutionCheck(this.Q9);
        this.Af.set(false);
        videoSurfaceLLJJIII.setOnDrawFrameListener(new C0IK8(this, videoSurfaceLLJJIII));
        videoSurfaceLLJJIII.setOnErrorListenerExt(new VideoSurface.OnErrorListenerExt() { // from class: X.0IKg
            @Override // com.ss.texturerender.VideoSurface.OnErrorListenerExt
            public final void onError(int i5, int i6, String str) {
                int i7;
                super.onError(i5, i6, str);
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ;
                tTVideoEngineImpl.zf = i5;
                tTVideoEngineImpl.q9 = str;
                if (tTVideoEngineImpl.LIZIZ(1504, tTVideoEngineImpl.b7) > 0) {
                    Error error = new Error("kTTVideoErrorTextureRender", -8000, i5);
                    if (this.LIZ.Sd.LIZIZ()) {
                        this.LIZ.Sd.LJII(409, 0, 0, error);
                    } else {
                        this.LIZ.k7.onError(error);
                    }
                }
                if (i5 != 1) {
                    if (i5 == 2) {
                        i7 = -7895;
                    } else {
                        return;
                    }
                } else {
                    i7 = -7896;
                }
                this.LIZ.X9.LJII(2, i7);
            }
        });
        videoSurfaceLLJJIII.setIntOption(34, this.K6);
        videoSurfaceLLJJIII.setIntOption(176, this.S4);
        videoSurfaceLLJJIII.setIntOption(179, this.W4);
        videoSurfaceLLJJIII.setIntOption(178, this.X4);
        videoSurfaceLLJJIII.setIntOption(181, this.eh);
        videoSurfaceLLJJIII.setIntOption(182, this.ch);
        videoSurfaceLLJJIII.setIntOption(183, this.bh);
        if (LIZIZ(4009, this.L6) > 0) {
            if (this.o3.LJFF <= 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            videoSurfaceLLJJIII.setIntOption(116, i2);
        }
        if (LIZIZ(4010, this.M6) > 0) {
            if (this.o3.LJFF <= 0) {
                i = 1;
            } else {
                i = 0;
            }
            videoSurfaceLLJJIII.setIntOption(117, i);
        }
        videoSurfaceLLJJIII.setNoRenderListener(new VideoSurface.OnNoRenderListener() { // from class: X.0ILH
            @Override // com.ss.texturerender.VideoSurface.OnNoRenderListener
            public final void onNoRenderEnd(int i5) {
                C2378381Hwn c2378381Hwn = this.LIZ.z7;
                if (c2378381Hwn != null) {
                    c2378381Hwn.LIZ(0);
                }
            }

            @Override // com.ss.texturerender.VideoSurface.OnNoRenderListener
            public final void onNoRenderStart(int i5) {
                int i6;
                C2378381Hwn c2378381Hwn = this.LIZ.z7;
                if (c2378381Hwn != null) {
                    if (i5 != 0) {
                        i6 = 2;
                    } else {
                        i6 = 1;
                    }
                    c2378381Hwn.LIZIZ(0, i6);
                }
            }
        });
        videoSurfaceLLJJIII.setOnSetSurfaceListener(new VideoSurface.OnSetSurfaceListener() { // from class: X.0IL4
            @Override // com.ss.texturerender.VideoSurface.OnSetSurfaceListener
            public final int onSetSurface(VideoSurface videoSurface, Surface surface) {
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ;
                C469420IMf c469420IMf = tTVideoEngineImpl.k7;
                if (c469420IMf != null) {
                    return c469420IMf.onSetSurface(tTVideoEngineImpl.Ig, videoSurface, surface);
                }
                return 0;
            }
        });
        videoSurfaceLLJJIII.setIntOption(3, 1);
        if (LIZIZ(650, this.Z9) == 2) {
            i3 = 1;
        }
        videoSurfaceLLJJIII.setIntOption(2, i3);
        videoSurfaceLLJJIII.setIntOption(150, this.Y6);
        videoSurfaceLLJJIII.setIntOption(149, this.Z6);
        while (!this.ca.isEmpty()) {
            videoSurfaceLLJJIII.setEffect((Bundle) ((LinkedList) this.ca).poll());
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ3 = LJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("get a surface = ");
            sb3.append(videoSurfaceLLJJIII);
            TTVideoEngineLog.i(strLJ3, StringBuilderCache.release(sb3));
        }
        this.m9 = videoSurfaceLLJJIII;
        String stringOption = videoSurfaceLLJJIII.getStringOption(119);
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJLL(161, stringOption);
        }
        if (LLLIIII()) {
            videoSurfaceLLJJIII.setIntOption(33, 1);
        }
        LLLFZ();
        LLL();
    }

    public final void LJZ() {
        int size;
        int i;
        C1281720jLj c1281720jLj;
        String strLIZJ;
        InterfaceC469200ILj interfaceC469200ILj;
        int andIncrement = gh.getAndIncrement();
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start to render,this:");
            sb.append(this);
            sb.append("vvCount:");
            sb.append(andIncrement);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (PlayerSettingCenter.isEnableEngineRenderCallbackOpt().booleanValue()) {
            if (this.o3.LJIJJ) {
                LLLIILIL(1);
            }
            LLLIIIL();
        }
        if (!this.o3.LJIILJJIL && this.z7 != null) {
            this.Fb = System.currentTimeMillis();
            this.G7 = SystemClock.elapsedRealtime();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ2 = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mRenderStartTime:");
                sb2.append(this.G7);
                sb2.append(", curT:");
                sb2.append(this.Fb);
                TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
            }
            this.z7.LJZI();
        }
        if (this.o3.LJIJJ && !PlayerSettingCenter.isEnableEngineRenderCallbackOpt().booleanValue()) {
            LLLIILIL(1);
        }
        LJLJJI();
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null && iVideoModel.getSubInfoList() != null && this.ne > 0) {
            size = this.u7.getSubInfoList().size();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ3 = LJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("subtitle num: ");
                sb3.append(size);
                TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb3));
            }
            if (!TextUtils.isEmpty(LIZJ(546, this.t8))) {
                String[] strArrSplit = LIZJ(546, this.t8).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (TextUtils.isEmpty(this.s8) || TextUtils.isEmpty(this.w8)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (C469740INl c469740INl : this.u7.getSubInfoList()) {
                        if (c469740INl != null) {
                            for (String str : strArrSplit) {
                                if (!TextUtils.isEmpty(str) && str.equals(Integer.toString(c469740INl.LIZIZ(0)))) {
                                    arrayList.add(Integer.toString(c469740INl.LIZIZ(1)));
                                    arrayList2.add(c469740INl.LIZJ);
                                }
                            }
                        }
                    }
                    this.s8 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
                    this.w8 = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList2);
                }
            }
        } else {
            size = 0;
        }
        TTVideoEngineLog.d(LJ(), "_setup subtitle info in");
        VideoSurface videoSurface = null;
        if (this.ne > 0) {
            InterfaceC469200ILj interfaceC469200ILj2 = this.i7;
            if (interfaceC469200ILj2 != null) {
                String string = interfaceC469200ILj2.toString();
                if (string != null && string.length() > 0 && (interfaceC469200ILj = this.i7) != null && interfaceC469200ILj.LIZ() > 0) {
                    C2378381Hwn c2378381Hwn = this.z7;
                    if (c2378381Hwn != null) {
                        c2378381Hwn.LLIIIILZ = size;
                    }
                    TTVideoEngineLog.d(LJ(), "using subtitle description info for setup subtitle");
                    LLIIIJ(string);
                }
            } else if (!this.a8 && size > 0) {
                C2378381Hwn c2378381Hwn2 = this.z7;
                if (c2378381Hwn2 != null) {
                    c2378381Hwn2.LLIIIILZ = size;
                }
                TTVideoEngineLog.d(LJ(), "start fetch subtitle info");
                if (this.u7 != null && this.P7 != null) {
                    StringBuilder sb4 = new StringBuilder();
                    String valueStr = this.P7.getValueStr(28);
                    if (valueStr == null) {
                        valueStr = "";
                    }
                    String strLIZJ2 = LIZJ(531, this.v8);
                    String strLIZJ3 = LIZJ(546, this.t8);
                    String strLIZJ4 = LIZJ(547, this.u8);
                    if (!TextUtils.isEmpty(strLIZJ2)) {
                        if (!strLIZJ2.startsWith("http://") && !strLIZJ2.startsWith("https://")) {
                            sb4.append(String.format("https://%s/video/subtitle/v1/%s/%s?", strLIZJ2, this.e7, valueStr));
                        } else {
                            sb4.append(String.format("%s/video/subtitle/v1/%s/%s?", strLIZJ2, this.e7, valueStr));
                        }
                        if (!TextUtils.isEmpty(strLIZJ3)) {
                            sb4.append(String.format("sub_ids=%s&language_ids=%s&versions=%s", strLIZJ3, this.s8, this.w8));
                        }
                        if (!TextUtils.isEmpty(strLIZJ4)) {
                            if (!TextUtils.isEmpty(strLIZJ3)) {
                                sb4.append("&");
                            }
                            sb4.append(String.format("format=%s", strLIZJ4));
                        }
                    }
                    strLIZJ = sb4.toString();
                } else {
                    strLIZJ = null;
                }
                if (LIZIZ(400, this.Y8 ? 1 : 0) == 1) {
                    strLIZJ = TTHelper.LIZJ(strLIZJ);
                }
                String strLIZ = C0HKT.LIZ(strLIZJ);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ4 = LJ();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("start to fetch sub info:");
                    sb5.append(strLIZ);
                    TTVideoEngineLog.i(strLJ4, StringBuilderCache.release(sb5));
                }
                C2378381Hwn c2378381Hwn3 = this.z7;
                if (c2378381Hwn3 != null) {
                    c2378381Hwn3.LLIIL = strLIZ;
                }
                C469500IMn c469500IMn = new C469500IMn(getNetClientSetByUser());
                this.E7 = c469500IMn;
                c469500IMn.LIZJ = new InterfaceC469150ILe(this) { // from class: X.0IKS
                    public final WeakReference<TTVideoEngineImpl> LIZ;

                    {
                        this.LIZ = new WeakReference<>(this);
                    }

                    @Override // X.InterfaceC469150ILe
                    public final void LIZ(Error error, String str2) {
                        TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                        if (tTVideoEngineImpl == null) {
                            return;
                        }
                        C469410IMe c469410IMe = tTVideoEngineImpl.m7;
                        if (c469410IMe != null && tTVideoEngineImpl.f14123me > 0) {
                            c469410IMe.LIZJ(error, str2);
                        } else {
                            TTVideoEngineLog.e(AbstractC468780IJt.LJFF(tTVideoEngineImpl), "mSubInfoListener is null");
                        }
                        if (str2 != null && error == null) {
                            if (tTVideoEngineImpl.e != null && tTVideoEngineImpl.z7 != null) {
                                tTVideoEngineImpl.LLIIIJ(str2);
                                return;
                            }
                            return;
                        }
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            String strLJFF = AbstractC468780IJt.LJFF(tTVideoEngineImpl);
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("sub fetch info failed:");
                            sb6.append(error.toString());
                            TTVideoEngineLog.e(strLJFF, StringBuilderCache.release(sb6));
                        } else if (error == null) {
                            return;
                        }
                        C2378381Hwn c2378381Hwn4 = tTVideoEngineImpl.z7;
                        if (c2378381Hwn4 != null) {
                            c2378381Hwn4.LLIILZL = error.toString();
                        }
                    }
                };
                this.E7.LIZIZ(strLIZ);
                this.a8 = true;
            }
        }
        this.o3.LJIJI = true;
        boolean zLIZJ = this.t9.LIZJ();
        boolean z = this.R9;
        boolean z2 = this.O9;
        if (z2 || zLIZJ || this.T4) {
            int i2 = -7898;
            if ((z2 && z) || (zLIZJ && this.T9 && this.m9 == null)) {
                this.Le = -7898;
                if (this.S9 == 1) {
                    videoSurface = this.m9;
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String strLJ5 = LJ();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("[SRLog]async init sr, textureSurface = ");
                        sb6.append(videoSurface);
                        TTVideoEngineLog.i(strLJ5, StringBuilderCache.release(sb6));
                    }
                }
                C1C7B.LIZ(new ARunnableS7S0210000_11(this, videoSurface, zLIZJ, 1), false);
            }
            if (this.m9 != null && this.e != null) {
                float f = this.we;
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ6 = LJ();
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("[SRLog]open sr = ");
                    sb7.append(this.s9);
                    sb7.append(",open sr check fps: = ");
                    sb7.append(f);
                    TTVideoEngineLog.d(strLJ6, StringBuilderCache.release(sb7));
                }
                if (f > 0.0f && f < this.V9) {
                    i = 0;
                } else {
                    this.s9 = 0;
                    i = -7892;
                }
                if ((EngineGlobalConfig.getInstance().LJIIIIZZ > 0 || EngineGlobalConfig.getInstance().LJIJJLI > 0) && this.I9) {
                    this.s9 = 0;
                    i = -7873;
                }
                if (this.S9 == 1 && z) {
                    this.o3.LJ = 0;
                } else {
                    i2 = i;
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ7 = LJ();
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("[SRLog]open sr after first frame render open = ");
                    sb8.append(this.s9);
                    sb8.append(" reason = ");
                    sb8.append(i2);
                    TTVideoEngineLog.d(strLJ7, StringBuilderCache.release(sb8));
                }
                LLJIJIL(this.s9, i2);
                C0IKQ c0ikq = this.t9;
                VideoSurface videoSurface2 = this.m9;
                boolean z3 = this.o3.LJIILJJIL;
                boolean z4 = this.I9;
                Iterator<InterfaceC469050IKu> it = c0ikq.LIZ.values().iterator();
                while (it.hasNext()) {
                    it.next().LJI(f, videoSurface2, z3, z4);
                }
                if (this.U4 == 1) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d(LJ(), "open aes boost after first frame render");
                    }
                    LLJI(1);
                }
                if (LIZIZ(4005, this.Nd) > 0 && LIZIZ(588, this.Ob ? 1 : 0) != 1) {
                    TTVideoEngineLog.i(LJ(), "general latency");
                    this.e.setIntOption(4006, LIZIZ(4007, this.Od));
                }
            }
        }
        int i3 = this.o3.LIZJ;
        LLLIIL(1, -1);
        C0IKN c0ikn = this.L0;
        if (c0ikn != null) {
            c0ikn.LIZLLL();
        }
        int i4 = this.l4;
        if (this.m4 >= 0 && this.e != null && i4 > 0) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "TTVideoEngineImpl__renderStart_mTestNetSpeedHandler");
            TransmitHandler transmitHandler2 = transmitHandler;
            this.n4 = transmitHandler2;
            ARunnableS36S0101000_11 aRunnableS36S0101000_11 = new ARunnableS36S0101000_11(this, i4, 3);
            this.o4 = aRunnableS36S0101000_11;
            transmitHandler2.postDelayed(aRunnableS36S0101000_11, i4 + (i4 / 2));
        }
        if (this.P) {
            if (this.V != 0 && !isInHousePlayer()) {
                LLFFF(this.V, this.P);
            }
            this.P = false;
            this.z7.LJJJJZI();
        }
        if (this.c8 != 0 && !isInHousePlayer()) {
            LLFFF(this.c8, this.X7);
        }
        this.c8 = 0;
        if (this.X7) {
            if (this.V != 0 && !isInHousePlayer()) {
                LLFFF(this.V, this.X7);
            } else {
                this.X7 = false;
                LLIZ(false);
                C2378381Hwn c2378381Hwn4 = this.z7;
                if (c2378381Hwn4 != null) {
                    c2378381Hwn4.LLD(true);
                }
            }
        }
        this.v2 = 0;
        this.kb = 0;
        this.C2.setIntOption(419, 0);
        if (LLLIIII() && i3 != 2) {
            this.m9.setIntOption(33, 1);
        }
        if (!PlayerSettingCenter.isEnableEngineRenderCallbackOpt().booleanValue()) {
            LLLIIIL();
        }
        if (this.X6 > 0 && this.wf != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) nh;
            if (concurrentHashMap.size() >= 15) {
                concurrentHashMap.clear();
            }
            if (LJJIJIL(1071) == 1) {
                concurrentHashMap.put(this.wf, Boolean.TRUE);
            } else {
                concurrentHashMap.put(this.wf, Boolean.FALSE);
            }
        }
        LLLFFI(0, this.o3.LJII);
        if ((TTVideoEngine.sColdStartOptimize && this.F == 1) || LIZIZ(1218, this.pf) <= 0) {
            return;
        }
        C1281740jLl c1281740jLl = C469180ILh.LIZ;
        c1281740jLl.LIZJ = LIZIZ(1218, this.pf);
        int iLIZIZ = LIZIZ(1219, this.qf);
        if (iLIZIZ == 0) {
            c1281740jLl.LIZIZ = 60;
        } else {
            c1281740jLl.LIZIZ = iLIZIZ;
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return;
        }
        c1281740jLl.LIZ(mediaPlayer.getStringOption(1804));
        if ((c1281740jLl.LIZJ & 1024) <= 0 || (c1281720jLj = c1281740jLl.LJIIJ) == null) {
            return;
        }
        c1281720jLj.LJ();
    }

    public final void LLILL() {
        ModelDownloadInfo modelDownloadInfo;
        VideoSurface videoSurface;
        int index;
        int index2;
        JSONObject jSONObjectOptJSONObject;
        float f;
        float f2;
        C2378241HwZ c2378241HwZ;
        MediaPlayer mediaPlayer = this.e;
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            String str = "";
            if (mediaPlayer != null) {
                float floatOption = mediaPlayer.getFloatOption(150, -1.0f);
                C2378391Hwo c2378391Hwo = c2378381Hwn.LIZIZ;
                if (c2378391Hwo != null) {
                    c2378391Hwo.LJLIIL = floatOption;
                }
                C2378381Hwn c2378381Hwn2 = this.z7;
                float floatOption2 = mediaPlayer.getFloatOption(151, -1.0f);
                C2378391Hwo c2378391Hwo2 = c2378381Hwn2.LIZIZ;
                if (c2378391Hwo2 != null) {
                    c2378391Hwo2.LJLIL = floatOption2;
                }
                C2378381Hwn c2378381Hwn3 = this.z7;
                int intOption = mediaPlayer.getIntOption(186, -1);
                C2378391Hwo c2378391Hwo3 = c2378381Hwn3.LIZIZ;
                if (c2378391Hwo3 != null) {
                    c2378391Hwo3.LLIZ = intOption;
                }
                C2378381Hwn c2378381Hwn4 = this.z7;
                long longOption = mediaPlayer.getLongOption(152, -1L);
                C2378391Hwo c2378391Hwo4 = c2378381Hwn4.LIZIZ;
                if (c2378391Hwo4 != null) {
                    c2378391Hwo4.LJLILLLLZI = longOption;
                }
                C2378381Hwn c2378381Hwn5 = this.z7;
                int intOption2 = mediaPlayer.getIntOption(153, -1);
                C2378391Hwo c2378391Hwo5 = c2378381Hwn5.LIZIZ;
                if (c2378391Hwo5 != null) {
                    c2378391Hwo5.LJLJI = intOption2;
                }
                C2378381Hwn c2378381Hwn6 = this.z7;
                int intOption3 = mediaPlayer.getIntOption(189, -1);
                C2378391Hwo c2378391Hwo6 = c2378381Hwn6.LIZIZ;
                if (c2378391Hwo6 != null) {
                    c2378391Hwo6.LLILIL = intOption3;
                }
                C2378381Hwn c2378381Hwn7 = this.z7;
                int intOption4 = mediaPlayer.getIntOption(221, -1);
                C2378391Hwo c2378391Hwo7 = c2378381Hwn7.LIZIZ;
                if (c2378391Hwo7 != null && intOption4 > 0) {
                    c2378391Hwo7.LLLII = intOption4;
                }
                C2378381Hwn c2378381Hwn8 = this.z7;
                int intOption5 = mediaPlayer.getIntOption(222, -1);
                C2378391Hwo c2378391Hwo8 = c2378381Hwn8.LIZIZ;
                if (c2378391Hwo8 != null && intOption5 > 0) {
                    c2378391Hwo8.LLLIIII = intOption5;
                }
                C2378381Hwn c2378381Hwn9 = this.z7;
                int intOption6 = mediaPlayer.getIntOption(245, -1);
                C2378391Hwo c2378391Hwo9 = c2378381Hwn9.LIZIZ;
                if (c2378391Hwo9 != null && intOption6 >= 0) {
                    c2378391Hwo9.LLLIIIIL = intOption6;
                }
                C2378381Hwn c2378381Hwn10 = this.z7;
                int intOption7 = mediaPlayer.getIntOption(4021, -1);
                C2378391Hwo c2378391Hwo10 = c2378381Hwn10.LIZIZ;
                if (c2378391Hwo10 != null) {
                    c2378391Hwo10.S1 = intOption7;
                }
                C2378381Hwn c2378381Hwn11 = this.z7;
                float floatOption3 = mediaPlayer.getFloatOption(4022, -1.0f);
                C2378391Hwo c2378391Hwo11 = c2378381Hwn11.LIZIZ;
                if (c2378391Hwo11 != null) {
                    c2378391Hwo11.T1 = floatOption3;
                }
                C2378381Hwn c2378381Hwn12 = this.z7;
                float floatOption4 = mediaPlayer.getFloatOption(4023, -1.0f);
                C2378391Hwo c2378391Hwo12 = c2378381Hwn12.LIZIZ;
                if (c2378391Hwo12 != null) {
                    c2378391Hwo12.U1 = floatOption4;
                }
                C2378381Hwn c2378381Hwn13 = this.z7;
                int intOption8 = mediaPlayer.getIntOption(1165, -1);
                C2378391Hwo c2378391Hwo13 = c2378381Hwn13.LIZIZ;
                if (c2378391Hwo13 != null) {
                    c2378391Hwo13.LLLZ = intOption8;
                }
                C2378381Hwn c2378381Hwn14 = this.z7;
                float floatOption5 = mediaPlayer.getFloatOption(1166, -1.0f);
                C2378391Hwo c2378391Hwo14 = c2378381Hwn14.LIZIZ;
                if (c2378391Hwo14 != null) {
                    c2378391Hwo14.LLLZIL = floatOption5;
                }
                C2378381Hwn c2378381Hwn15 = this.z7;
                int intOption9 = mediaPlayer.getIntOption(1167, -1);
                C2378391Hwo c2378391Hwo15 = c2378381Hwn15.LIZIZ;
                if (c2378391Hwo15 != null) {
                    c2378391Hwo15.LLLZI = intOption9;
                }
                C2378381Hwn c2378381Hwn16 = this.z7;
                int intOption10 = mediaPlayer.getIntOption(1164, -1);
                C2378391Hwo c2378391Hwo16 = c2378381Hwn16.LIZIZ;
                if (c2378391Hwo16 != null) {
                    c2378391Hwo16.LLLZIIL = intOption10;
                }
                C2378381Hwn c2378381Hwn17 = this.z7;
                int intOption11 = mediaPlayer.getIntOption(1168, -1);
                C2378391Hwo c2378391Hwo17 = c2378381Hwn17.LIZIZ;
                if (c2378391Hwo17 != null) {
                    c2378391Hwo17.LLLZL = intOption11;
                }
                C2378381Hwn c2378381Hwn18 = this.z7;
                float floatOption6 = mediaPlayer.getFloatOption(1169, -1.0f);
                C2378391Hwo c2378391Hwo18 = c2378381Hwn18.LIZIZ;
                if (c2378391Hwo18 != null) {
                    c2378391Hwo18.LLLZLL = floatOption6;
                }
                if (this.o3.LJFF > 0) {
                    C2378381Hwn c2378381Hwn19 = this.z7;
                    String stringOption = mediaPlayer.getStringOption(187);
                    C2378391Hwo c2378391Hwo19 = c2378381Hwn19.LIZIZ;
                    if (c2378391Hwo19 != null) {
                        c2378391Hwo19.LLIZLLLIL = stringOption;
                    }
                    C2378381Hwn c2378381Hwn20 = this.z7;
                    int intOption12 = mediaPlayer.getIntOption(188, -1);
                    C2378391Hwo c2378391Hwo20 = c2378381Hwn20.LIZIZ;
                    if (c2378391Hwo20 != null) {
                        c2378391Hwo20.LLJ = intOption12;
                    }
                }
                if (this.n != 0) {
                    C2378381Hwn c2378381Hwn21 = this.z7;
                    long longOption2 = mediaPlayer.getLongOption(73, -1L);
                    C2378391Hwo c2378391Hwo21 = c2378381Hwn21.LIZIZ;
                    if (c2378391Hwo21 != null) {
                        c2378391Hwo21.LLIIII = (int) longOption2;
                    }
                    C2378381Hwn c2378381Hwn22 = this.z7;
                    long longOption3 = mediaPlayer.getLongOption(72, -1L);
                    C2378391Hwo c2378391Hwo22 = c2378381Hwn22.LIZIZ;
                    if (c2378391Hwo22 != null) {
                        c2378391Hwo22.LLII = (int) longOption3;
                    }
                }
                C2378381Hwn c2378381Hwn23 = this.z7;
                String str2 = this.q9;
                if (c2378381Hwn23.LIZIZ != null && !TextUtils.isEmpty(str2)) {
                    c2378381Hwn23.LIZIZ.LLLLIIIILLL = str2;
                }
                this.z7.LJLIIL(21, mediaPlayer.getLongOption(171, -1L));
                this.z7.LJLIIL(56, mediaPlayer.getLongOption(468, -1L));
                this.z7.LJLIIL(82, mediaPlayer.getLongOption(850, -1L));
                this.z7.LJLIIL(84, mediaPlayer.getLongOption(851, -1L));
                this.z7.LJLIIL(85, mediaPlayer.getLongOption(852, -1L));
                int intOption13 = mediaPlayer.getIntOption(62, -1);
                int intOption14 = mediaPlayer.getIntOption(61, -1);
                if (intOption13 == 0) {
                    this.z7.LJJZZI(12, 1);
                } else {
                    this.z7.LJJZZI(12, 0);
                }
                if (intOption14 == 0) {
                    this.z7.LJJZZI(13, 1);
                } else {
                    this.z7.LJJZZI(13, 0);
                }
                this.z7.LJJZZI(89, mediaPlayer.getIntOption(912, -1));
                LLILIL();
                HashMap map = new HashMap();
                map.put("abrv", this.ic);
                DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
                if (defaultSpeedPredictor != null) {
                    this.jc = defaultSpeedPredictor.getVersion();
                }
                map.put("netv", this.jc);
                map.put("used", Integer.valueOf(this.sc ? 1 : 0));
                map.put("pcnt", Integer.valueOf(mediaPlayer.getIntOption(179, 0)));
                map.put("scnt", Integer.valueOf(mediaPlayer.getIntOption(173, 0)));
                map.put("apbr", Integer.valueOf(mediaPlayer.getIntOption(174, 0)));
                map.put("apsp", Float.valueOf(mediaPlayer.getFloatOption(175, 0.0f)));
                map.put("adbr", Integer.valueOf(mediaPlayer.getIntOption(610, 0)));
                C2181731AKa c2181731AKa = this.p4;
                if (c2181731AKa == null) {
                    f = 0.0f;
                } else {
                    f = c2181731AKa.LIZ;
                }
                map.put("npad", Float.valueOf(f));
                C2181731AKa c2181731AKa2 = this.p4;
                if (c2181731AKa2 == null) {
                    f2 = 0.0f;
                } else {
                    f2 = c2181731AKa2.LIZIZ;
                }
                map.put("npap", Float.valueOf(f2));
                map.put("adob", Integer.valueOf(mediaPlayer.getIntOption(615, 0)));
                map.put("aplb", Integer.valueOf(mediaPlayer.getIntOption(614, 0)));
                map.put("avbl", Float.valueOf(mediaPlayer.getFloatOption(616, 0.0f)));
                map.put("iast", Integer.valueOf(this.tc));
                map.put("acsm", Integer.valueOf(this.Vb));
                map.put("stbr", Long.valueOf(this.Xb));
                map.put("uebr", Long.valueOf(this.Zb));
                map.put("stre", this.kc);
                map.put("dgbt", Long.valueOf(this.ac));
                if (TTVideoEngine.sBuryDataOptimizeV2 == 0) {
                    C2378241HwZ c2378241HwZ2 = this.z7.LJI;
                    if (c2378241HwZ2 != null) {
                        c2378241HwZ2.LJJLIIIJLLLLLLLZ = map;
                    }
                } else if ((this.sc || this.tc > 0) && (c2378241HwZ = this.z7.LJI) != null) {
                    c2378241HwZ.LJJLIIIJLLLLLLLZ = map;
                }
                if (this.sc || this.tc > 0 || LIZIZ(583, this.nc) > 0) {
                    HashMap map2 = new HashMap();
                    map2.put("adtp", Integer.valueOf(TTVideoEngine.sABRAlgorithmType));
                    map2.put("sptp", Integer.valueOf(TTVideoEngine.sNetSpeedAbrPredictType));
                    map2.put("astp", Integer.valueOf(this.Wb));
                    map2.put("mcbr", Long.valueOf(this.bc));
                    map2.put("stsp", Float.valueOf(this.dc));
                    map2.put("spsp", Float.valueOf(this.ec));
                    map2.put("sasp", Float.valueOf(this.fc));
                    map2.put("stfs", Long.valueOf(this.cc));
                    map2.put("suqs", Float.valueOf(this.gc));
                    map2.put("suef", Integer.valueOf(this.hc));
                    map2.put("srif", this.lc);
                    map2.put("stif", this.mc);
                    DefaultABRModule defaultABRModule = this.qc;
                    if (defaultABRModule != null) {
                        map2.put("abif", defaultABRModule.getStringOption(81, ""));
                    }
                    ArrayList arrayList = new ArrayList();
                    IVideoModel iVideoModel = this.u7;
                    if (iVideoModel != null) {
                        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
                        if (videoInfoList == null) {
                            videoInfoList = Collections.emptyList();
                        }
                        for (VideoInfo videoInfo : videoInfoList) {
                            if (videoInfo != null) {
                                HashMap map3 = new HashMap();
                                map3.put("br", Integer.valueOf(videoInfo.getValueInt(3)));
                                String valueStr = videoInfo.getValueStr(32);
                                if (!TextUtils.isEmpty(valueStr)) {
                                    map3.put("def", valueStr);
                                } else {
                                    map3.put("def", LLD(videoInfo.getResolution()));
                                }
                                arrayList.add(map3);
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        map2.put("brs", arrayList.toArray());
                    }
                    C2378241HwZ c2378241HwZ3 = this.z7.LJI;
                    if (c2378241HwZ3 != null) {
                        c2378241HwZ3.LJJZ = map2;
                    }
                }
            }
            this.z7.LJJZZI(11, this.v1);
            this.z7.LJJZZI(79, isplaybackUsedSR() ? 1 : 0);
            this.z7.LJJZZI(195, LLJJIJIIJIL() ? 1 : 0);
            this.z7.LJJZZI(80, this.ae);
            this.z7.LJJZZI(81, this.be);
            this.z7.LJJZZI(133, this.W9 ? 1 : 0);
            C0IK0 c0ik0 = this.X9;
            c0ik0.LJIIIIZZ();
            c0ik0.LJIIJ(Integer.valueOf(c0ik0.LJFF), "ss");
            this.X9.LJIIJ(Integer.valueOf(this.W9 ? 1 : 0), "ess");
            this.X9.LJIIJ(Integer.valueOf(LIZIZ(571, this.Dc)), "eas");
            C0IK0 c0ik02 = this.X9;
            Resolution resolution = this.I7;
            if (resolution != null) {
                index = resolution.getIndex();
            } else {
                index = -1;
            }
            c0ik02.LJIIJ(Integer.valueOf(index), "cr");
            C0IK0 c0ik03 = this.X9;
            String str3 = this.ha;
            if (str3 == null) {
                str3 = "";
            }
            c0ik03.LJIIJ(str3, "cqd");
            C0IK0 c0ik04 = this.X9;
            Resolution resolution2 = this.M7;
            if (resolution2 != null) {
                index2 = resolution2.getIndex();
            } else {
                index2 = -1;
            }
            c0ik04.LJIIJ(Integer.valueOf(index2), "or");
            C0IK0 c0ik05 = this.X9;
            String str4 = this.N7;
            if (str4 != null) {
                str = str4;
            }
            c0ik05.LJIIJ(str, "oqd");
            if (TTVideoEngine.sBuryDataOptimizeV2 == 0) {
                ((ConcurrentHashMap) this.z7.LIZIZ.N).putAll(this.X9.LJII);
                ((HashMap) this.z7.LIZIZ.M).putAll(this.pc);
            } else {
                if (this.W9) {
                    ((ConcurrentHashMap) this.z7.LIZIZ.N).putAll(this.X9.LJII);
                }
                int iLIZIZ = LIZIZ(583, this.nc);
                if (this.rc != 0 || iLIZIZ != 0 ? iLIZIZ > 0 : this.tc > 0) {
                    ((HashMap) this.z7.LIZIZ.M).putAll(this.pc);
                }
            }
            if (this.y4) {
                Iterator it = ((ArrayList) this.Zd).iterator();
                long j = 0;
                long jMax = 0;
                long jMax2 = 0;
                while (it.hasNext()) {
                    String str5 = (String) it.next();
                    int i = DataLoaderHelper.LJJLIL;
                    String strLJJJJI = C0IQ1.LIZ.LJJJJI(str5);
                    if (!TextUtils.isEmpty(strLJJJJI)) {
                        try {
                            jSONObjectOptJSONObject = new JSONObject(strLJJJJI).optJSONObject("diskEmptyInfo");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "gmdliodis3i", "org/json/JSONException", ProfileManager.VERSION);
                            TTVideoEngineLog.e(LJ(), e.toString());
                        }
                        if (jSONObjectOptJSONObject != null) {
                            jMax += Math.max(j, jSONObjectOptJSONObject.optLong("emptyHoleSize"));
                            jMax2 += Math.max(j, jSONObjectOptJSONObject.optLong("fileDiskSize"));
                        }
                    }
                    j = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" empty hole size:");
                sb.append(jMax);
                sb.append(" used disk size:");
                sb.append(jMax2);
                sb.append("\n");
                String strRelease = StringBuilderCache.release(sb);
                if (!TextUtils.isEmpty(strRelease)) {
                    this.z7.LJJIJIIJI(strRelease);
                }
            }
        }
        if (this.m9 != null) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = ((CopyOnWriteArraySet) this.Hg).iterator();
            while (it2.hasNext()) {
                Integer num = (Integer) it2.next();
                float floatOption7 = this.m9.getFloatOption(124, num.intValue());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("type", num);
                linkedHashMap.put("avrtime", Float.valueOf(floatOption7));
                arrayList2.add(linkedHashMap.toString());
                int intOption15 = this.m9.getIntOption(126, num.intValue());
                if (intOption15 > 0) {
                    String stringOption2 = this.m9.getStringOption(NitaOptAB.OPEN_ALL, num.intValue());
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("type", num);
                    linkedHashMap2.put("errc", Integer.valueOf(intOption15));
                    linkedHashMap2.put("errmsg", stringOption2);
                    arrayList3.add(linkedHashMap2.toString());
                }
            }
            C2378381Hwn c2378381Hwn24 = this.z7;
            if (c2378381Hwn24 != null) {
                c2378381Hwn24.LJJLJ(162, this.m9.getFloatOption(120));
                this.z7.LJLL(163, arrayList2.toString());
                this.z7.LJJLJ(164, this.m9.getFloatOption(125));
                if (!arrayList3.isEmpty()) {
                    this.z7.LJLL(165, arrayList3.toString());
                }
                float floatOption8 = this.m9.getFloatOption(131);
                float floatOption9 = this.m9.getFloatOption(132);
                this.z7.LJJLJ(167, floatOption8);
                this.z7.LJJLJ(166, floatOption9);
                float floatOption10 = this.m9.getFloatOption(172);
                float floatOption11 = this.m9.getFloatOption(173);
                this.z7.LJJLJ(192, floatOption10);
                this.z7.LJJLJ(193, floatOption11);
                if (this.Zg > 0 && (videoSurface = this.m9) != null) {
                    Map<String, Object> allEvents = videoSurface.getAllEvents();
                    if (this.P9) {
                        if (this.s9 == 1) {
                            allEvents.put("sr_usr_cropen", 1);
                        } else if (this.s9 == 0) {
                            allEvents.put("sr_usr_cropen", 2);
                        }
                    } else {
                        allEvents.put("sr_usr_cropen", 0);
                    }
                    C2378391Hwo c2378391Hwo23 = this.z7.LIZIZ;
                    if (c2378391Hwo23 != null) {
                        c2378391Hwo23.W1 = allEvents;
                    }
                }
            }
        }
        TextureRenderManager textureRenderManager = this.l9;
        if (textureRenderManager != null && this.z7 != null && (modelDownloadInfo = textureRenderManager.getModelDownloadInfo(ModelDownloadTaskEnum.OCL_SR_BMF)) != null) {
            this.z7.LJJLJ(189, modelDownloadInfo.successRate);
            this.z7.LJJLJ(com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE, modelDownloadInfo.costTime);
            this.z7.LJJZZI(191, modelDownloadInfo.errorCode);
        }
    }

    public final MediaPlayer LLIZLLLIL() {
        MediaPlayer mediaPlayerCreate;
        LJJI(this.h);
        if (PlayerSettingCenter.getCcv2()) {
            this.y2.LJ(49004, PlayerSettingCenter.getIgnoreThreadKill());
            this.y2.LJ(49012, PlayerSettingCenter.getWaitMsgId());
            this.y2.LJ(49039, PlayerSettingCenter.getEnableNotifyPreparedInAllCase());
            mediaPlayerCreate = MediaPlayerWrapper.create(this.d, 0, this.h, (C469290ILs) this.y2.LIZ);
        } else {
            if (this.j7 == null) {
                this.j7 = new C469290ILs(null);
                this.j7.LIZIZ(49004, PlayerSettingCenter.getIgnoreThreadKill());
                this.j7.LIZIZ(49012, PlayerSettingCenter.getWaitMsgId());
                this.j7.LIZIZ(49039, PlayerSettingCenter.getEnableNotifyPreparedInAllCase());
            }
            mediaPlayerCreate = MediaPlayerWrapper.create(this.d, 0, this.h, this.j7);
            this.j7.LIZ();
            this.j7 = null;
        }
        if (mediaPlayerCreate == null) {
            return null;
        }
        MediaPlayerWrapper mediaPlayerWrapper = (MediaPlayerWrapper) mediaPlayerCreate;
        if (mediaPlayerWrapper.hasException() && this.z7 != null) {
            String exceptionStr = mediaPlayerWrapper.getExceptionStr();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(exceptionStr);
            sb.append(",customState:");
            sb.append(this.Hc);
            String strRelease = StringBuilderCache.release(sb);
            C2378381Hwn c2378381Hwn = this.z7;
            C2378391Hwo c2378391Hwo = c2378381Hwn.LIZIZ;
            if (c2378391Hwo != null) {
                c2378391Hwo.LJJLIIIJ = 1;
                if (!TextUtils.isEmpty(strRelease)) {
                    c2378381Hwn.LIZIZ.LJJLIIIJILLIZJL = strRelease;
                }
            }
        }
        if (mediaPlayerWrapper.getPlayerClient() == null) {
            return null;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.i(LJ(), "start to setup mediacodec");
        }
        if (!this.Cg) {
            TTVideoEngineLog.d(LJ(), "disable setup mediacodec");
        } else if (this.o3.LJFF <= 0) {
            TTVideoEngineLog.d(LJ(), "not be hardware decoder");
        } else if (LIZIZ(332, this.Rb) <= 0) {
            TTVideoEngineLog.d(LJ(), "codec pool is not used");
        } else if (LIZIZ(1125, this.ug) != 2) {
            TTVideoEngineLog.d(LJ(), "codec pool version is not 2.0");
        } else {
            mediaPlayerCreate.setIntOption(59, 1);
            mediaPlayerCreate.setIntOption(400, 1);
            mediaPlayerCreate.setIntOption(1344, 2);
            mediaPlayerCreate.setIntOption(181, 1);
            mediaPlayerCreate.setIntOption(182, this.P0);
            mediaPlayerCreate.setIntOption(88, LIZIZ(215, this.J5));
            mediaPlayerCreate.setIntOption(285, LIZIZ(490, this.bb));
            mediaPlayerCreate.setIntOption(574, LIZIZ(578, this.sd));
            mediaPlayerCreate.setIntOption(575, LIZIZ(579, this.td));
            mediaPlayerCreate.setIntOption(576, LIZIZ(580, this.ud));
            mediaPlayerCreate.setIntOption(164, LIZIZ(572, this.od));
            mediaPlayerCreate.setIntOption(254, LIZIZ(333, this.Sb));
            mediaPlayerCreate.setIntOption(1055, LIZIZ(854, this.C5));
            mediaPlayerCreate.setIntOption(1056, LIZIZ(855, this.D5));
            mediaPlayerCreate.setIntOption(1072, LIZIZ(1210, this.hf));
            if (LIZIZ(979, this.If) <= 0 || LIZIZ(978, this.Hf) <= 0) {
                this.C2.setIntOption(979, 1080);
                this.C2.setIntOption(978, 1920);
            }
            mediaPlayerCreate.setIntOption(1009, LIZIZ(979, this.If));
            mediaPlayerCreate.setIntOption(1008, LIZIZ(978, this.Hf));
            if (this.Nf != -1 || this.C2.LIZJ(986)) {
                mediaPlayerCreate.setIntOption(1041, LIZIZ(986, this.Nf));
            }
            if (this.vg != -1 || this.C2.LIZJ(1126)) {
                mediaPlayerCreate.setIntOption(1345, LIZIZ(1126, this.vg));
            }
            if (this.wg != -1 || this.C2.LIZJ(1127)) {
                mediaPlayerCreate.setIntOption(1346, LIZIZ(1127, this.wg));
            }
            if (this.xg != -1 || this.C2.LIZJ(1128)) {
                mediaPlayerCreate.setIntOption(1347, LIZIZ(1128, this.xg));
            }
            if (this.yg != -1 || this.C2.LIZJ(1129)) {
                mediaPlayerCreate.setIntOption(1348, LIZIZ(1129, this.yg));
            }
            if (this.Of != -1 || this.C2.LIZJ(976)) {
                mediaPlayerCreate.setIntOption(1034, LIZIZ(976, this.Of));
            }
            if (this.Te != -1 || this.C2.LIZJ(956)) {
                mediaPlayerCreate.setIntOption(1003, LIZIZ(956, this.Te));
                for (int i = 0; i < this.Ue.size(); i++) {
                    try {
                        mediaPlayerCreate.setStringOption(1002, this.Ue.get(i));
                    } catch (IndexOutOfBoundsException e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "set14", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                        TTVideoEngineLog.w(LJ(), "failed to set codec name");
                        mediaPlayerCreate.setIntOption(1003, 0);
                    }
                }
            }
            if (this.Se != -1 || this.C2.LIZJ(955)) {
                mediaPlayerCreate.setIntOption(1000, LIZIZ(955, this.Se));
            }
            if (this.E5 != -1 || this.C2.LIZJ(856)) {
                mediaPlayerCreate.setIntOption(1057, LIZIZ(856, this.E5));
            }
            if (this.fg != -1 || this.C2.LIZJ(1111)) {
                mediaPlayerCreate.setIntOption(1326, LIZIZ(1111, this.fg));
            }
            if (this.gg != -1 || this.C2.LIZJ(1112)) {
                mediaPlayerCreate.setIntOption(1327, LIZIZ(1112, this.gg));
            }
            if (this.hg != -1 || this.C2.LIZJ(1113)) {
                mediaPlayerCreate.setIntOption(1328, LIZIZ(1113, this.hg));
            }
            if (this.mg != -1 || this.C2.LIZJ(1118)) {
                mediaPlayerCreate.setIntOption(1333, LIZIZ(1118, this.mg));
            }
            if (this.ng != -1 || this.C2.LIZJ(1119)) {
                mediaPlayerCreate.setIntOption(1334, LIZIZ(1119, this.ng));
            }
            if (this.dg != -1 || this.C2.LIZJ(998)) {
                mediaPlayerCreate.setIntOption(1313, LIZIZ(998, this.dg));
            }
            int i2 = this.O5;
            if (i2 == 1) {
                mediaPlayerCreate.setIntOption(212, i2);
                mediaPlayerCreate.setIntOption(213, this.P5);
            }
            if (this.Va == 1 || this.C2.LIZJ(339)) {
                mediaPlayerCreate.setIntOption(280, LIZIZ(339, this.Va));
            }
            if (PlayerSettingCenter.getCcv2()) {
                mediaPlayerCreate.setIntOption(42039, this.y2.LIZIZ(42039, 0));
            } else {
                C435030Guw c435030Guw = this.Lg;
                if (c435030Guw != null) {
                    mediaPlayerCreate.setIntOption(42039, LIZIZ(42039, c435030Guw.LIZIZ(42039, 0)));
                }
            }
            mediaPlayerWrapper.setupMediaCodec();
            this.Cg = false;
            TTVideoEngineLog.i(LJ(), "success to setup mediacodec");
        }
        LLIIZ(mediaPlayerCreate);
        int i3 = DataLoaderHelper.LJJLIL;
        if (C0IQ1.LIZ.LJJJJ(9016) == 1) {
            C468950IKk.LIZ(mediaPlayerCreate);
        }
        C2378381Hwn c2378381Hwn2 = this.z7;
        if (c2378381Hwn2 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2378391Hwo c2378391Hwo2 = c2378381Hwn2.LIZIZ;
            if (c2378391Hwo2 != null && c2378391Hwo2.LLJJIJIL <= 0) {
                c2378391Hwo2.LLJJIJIL = jCurrentTimeMillis;
            }
        }
        this.G2.LIZ = mediaPlayerCreate;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("_playInternal MediaPlayerWrapper.create done videoId = ");
            sb2.append(this.e7);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb2));
        }
        return mediaPlayerCreate;
    }

    public final void LLIIII(boolean z) {
        super.setIsMute(z);
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean getLooping(boolean z) {
        return this.W;
    }

    @Override // X.InterfaceC2178721A8l
    public final void putMediaExtraInfo(JSONObject jSONObject) {
        this.Gg = jSONObject;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCacheControlEnabled(boolean z) {
        this.G8 = z;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCacheFilePathListener(C0IMI c0imi) {
        this.p7 = c0imi;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDataSource(DataSource dataSource) {
        this.h7 = dataSource;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setGroupID(String str) {
        this.p8 = str;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setLensParams(Bundle bundle) {
        this.N9 = bundle;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setLoadControl(LoadControl loadControl) {
        this.Wa = loadControl;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setNetworkClient(TTVNetClient tTVNetClient) {
        this.g7 = tTVNetClient;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayerEventListener(C0IM6 c0im6) {
        this.q7 = c0im6;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setTTHlsDrmToken(String str) {
        this.Jb = str;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoEngineGetInfoListener(C0IM4 c0im4) {
        this.r7 = c0im4;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoEngineInfoListener(VideoEngineInfoListener videoEngineInfoListener) {
        this.o7 = videoEngineInfoListener;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoEngineSimpleCallback(C2351041Gtn c2351041Gtn) {
        setVideoEngineCallback(c2351041Gtn);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoModel(VideoModel videoModel) {
        setVideoModel((IVideoModel) videoModel);
    }

    public final void LJJL(boolean z) {
        super.setLooping(z);
        this.z7.LJJIIZI = z;
    }

    public final String LJJZZI(String str) {
        return LJJZZIII(str, null, null);
    }

    @Override // X.InterfaceC2178721A8l
    public final void addVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        this.k7.e.addIfAbsent(videoEngineCallback);
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final int getIntOption(int i) {
        return LJJIJIL(i);
    }

    @Override // X.InterfaceC2178721A8l
    public final long getLongOption(int i) {
        return LJJIJL(i);
    }

    @Override // X.InterfaceC2178721A8l
    public final String getStringOption(int i) {
        return LJJIL(i);
    }

    @Override // X.InterfaceC2178721A8l
    public final void removeVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        this.k7.e.remove(videoEngineCallback);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setABRListener(C0IMD c0imd) {
        this.k7.getClass();
    }

    @Override // X.InterfaceC2178721A8l
    public final void setGearStrategyEngineConfig(C0IKX c0ikx) {
        if (c0ikx == null) {
            return;
        }
        this.oc = c0ikx;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setRadioMode(boolean z) {
        setIntOption(480, z ? 1 : 0);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSARChangeListener(C0IMF c0imf) {
        this.k7.getClass();
    }

    @Override // X.InterfaceC2178721A8l
    public final void setStreamInfoListener(InterfaceC469440IMh interfaceC469440IMh) {
        this.k7.d = interfaceC469440IMh;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        setSurfaceHolder(surfaceHolder, false);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoBufferDetailListener(C0IMK c0imk) {
        this.k7.getClass();
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoURLRouteListener(C0IMN c0imn) {
        this.k7.getClass();
    }

    @Override // X.InterfaceC2178721A8l
    public final void updateDaspSignal(DaspSignal daspSignal) {
        this.Fg.add(daspSignal);
    }

    public final void LJLJJLL(int i) {
        if (this.E8) {
            this.E8 = false;
            this.z7.LJJII = i;
        }
    }

    public final void LLILLIZIL(int i) {
        VideoSurface videoSurface = this.m9;
        if (videoSurface != null) {
            videoSurface.setIntOption(1, i);
        }
    }

    public final boolean LLJJJ(int i) {
        if (((LIZIZ(489, this.ub) >> i) & 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2178721A8l
    public final C0IMS getMetrics(int i) {
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn == null) {
            return null;
        }
        return c2378381Hwn.LJIJJLI(i);
    }

    @Override // X.InterfaceC2178721A8l
    public final Map<String, Object> getStrategyLogData(String str) {
        return C0IOV.LIZ.LJIIJJI(this.e7, str);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDecryptionKey(String str) {
        TTVideoEngineLog.i(LJ(), "setDecryptionKey");
        this.m8 = str;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0ILA] */
    @Override // X.InterfaceC2178721A8l
    public final void setMaskInfoListener(C0IM8 c0im8) {
        this.l7 = c0im8;
        if (this.Xa == null) {
            this.Xa = new MaskInfo() { // from class: X.0ILA
                @Override // com.ss.ttm.player.MaskInfo
                public final void onMaskInfoCallback(int i, int i2, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ;
                    if (tTVideoEngineImpl.l7 != null && tTVideoEngineImpl.LIZIZ(499, tTVideoEngineImpl.fe) > 0) {
                        this.LIZ.l7.LIZIZ(i, i2, str);
                    }
                }
            };
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setResolutionMap(HashMap<String, Resolution> map) {
        if (map != null && map.size() > 0) {
            this.X8 = map;
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSpeedShiftConfig(C0IMB c0imb) {
        this.kb = 3;
        this.C2.setIntOption(419, 3);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setTokenUrlTemplate(String str) {
        this.o8 = str;
        C0INU c0inu = this.Ee;
        if (c0inu != null) {
            c0inu.LJ(str);
        }
    }

    public static String LLJILJILJ(Map map) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "gecro3str2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final boolean LJLIL(VideoInfo videoInfo) {
        String valueStr = videoInfo.getValueStr(6);
        if (!TextUtils.isEmpty(valueStr)) {
            if (valueStr.equals("dash") || valueStr.equals("mpd")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJLJJL(String str) {
        if (this.D8) {
            this.D8 = false;
            this.z7.LJJIFFI = str;
        }
        C2378241HwZ c2378241HwZ = this.z7.LJI;
        if (c2378241HwZ != null) {
            c2378241HwZ.LJIL = str;
        }
    }

    public final void LJLJL(Resolution resolution) {
        boolean z;
        String strLLD = LLD(resolution);
        if (this.F8) {
            if (resolution == Resolution.Auto) {
                z = true;
            } else {
                z = false;
            }
            this.F8 = z;
            this.z7.LJJZ(strLLD);
        }
        C2378241HwZ c2378241HwZ = this.z7.LJI;
        if (c2378241HwZ != null) {
            c2378241HwZ.LJIJJLI = strLLD;
        }
    }

    public final void LJLLILLLL(IVideoModel iVideoModel) throws Throwable {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(301, 0, 0, iVideoModel);
        } else {
            LJJJIL(iVideoModel);
        }
    }

    public final String LLD(Resolution resolution) {
        if (resolution == null) {
            return "nil";
        }
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null) {
            return iVideoModel.resolutionToString(resolution);
        }
        return resolution.toString(VideoRef.TYPE_VIDEO);
    }

    public final boolean LLILLL(boolean z) {
        C2378381Hwn c2378381Hwn;
        int iLIZIZ = LIZIZ(110, this.U8);
        if ((iLIZIZ == 1 || z) && (c2378381Hwn = this.z7) != null) {
            c2378381Hwn.LJLL(86, "localDNS");
        }
        if (iLIZIZ == 1) {
            return true;
        }
        if (iLIZIZ == 0) {
            return false;
        }
        return z;
    }

    public final synchronized void LLILZLL(SurfaceHolder surfaceHolder) {
        if (this.t7 == null) {
            C0IMT c0imt = new C0IMT(this.Ig);
            this.t7 = c0imt;
            CallbackContextCarrier.captureAndSet(c0imt);
            surfaceHolder.addCallback(c0imt);
        }
    }

    public final void LLIZ(boolean z) {
        if (z) {
            this.Y7 = true;
            this.Z7 = SystemClock.currentThreadTimeMillis();
        } else {
            this.Y7 = false;
            this.Z7 = 0L;
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void asyncInitSR(boolean z) {
        this.R9 = z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]asyncInitSR = ");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void dynamicControlSR(boolean z) {
        this.U9 = z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]dynamicControlSR = ");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final float getFloatOption(int i) {
        if (i != 474) {
            return LJJIJIIJIL(i);
        }
        C2181731AKa c2181731AKa = this.p4;
        if (c2181731AKa == null) {
            return 0.0f;
        }
        return c2181731AKa.LIZ;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getSubtitleContentInfo(int i) {
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null || !(mediaPlayer instanceof MediaPlayerWrapper)) {
            return null;
        }
        return ((MediaPlayerWrapper) mediaPlayer).getSubtitleContent(i);
    }

    @Override // X.InterfaceC2178721A8l
    public final void ignoreSRResolutionLimit(boolean z) {
        this.Q9 = z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]ignoreSRResolutionLimit ignore=");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setAIBarrageUrl(String str) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AIBarrage: setUrl ");
            sb.append(str);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.Vd = str;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setBarrageMaskHeadLen(int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBarrageMaskHeadLen ");
            sb.append(i);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.Fa = i;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setBarrageMaskUrl(String str) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBarrageMaskUrl ");
            sb.append(str);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.Ud = str;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDataSource(IMediaDataSource iMediaDataSource) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(13, 0, 0, iMediaDataSource);
            return;
        }
        LJJIFFI();
        this.P8 = iMediaDataSource;
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn == null) {
            return;
        }
        c2378381Hwn.LJLJLJ(7, null);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setEncodedKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TTVideoEngineLog.i(LJ(), "setEncodedKey");
        this.n8 = str;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setLocalURL(String str) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(18, 0, 0, str);
        } else {
            LJJJLZIJ(str);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setMirrorHorizontal(boolean z) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZLLL(29, z ? 1 : 0);
            return;
        }
        VideoSurface videoSurface = this.m9;
        if (videoSurface == null) {
            return;
        }
        this.Z4 = z;
        videoSurface.setIntOption(30, z ? 1 : 0);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setMirrorVertical(boolean z) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZLLL(30, z ? 1 : 0);
            return;
        }
        VideoSurface videoSurface = this.m9;
        if (videoSurface == null) {
            return;
        }
        this.a5 = z;
        videoSurface.setIntOption(31, z ? 1 : 0);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayAuthToken(String str) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(31, 0, 0, str);
        } else {
            LLJILJIL(str);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayItem(TTVideoEnginePlayItem tTVideoEnginePlayItem) {
        if (tTVideoEnginePlayItem == null) {
            return;
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(17, 0, 0, tTVideoEnginePlayItem);
        } else {
            LJJLI(tTVideoEnginePlayItem);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setUnSupportSampleRates(int[] iArr) {
        if (!isInHousePlayer()) {
            return;
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(51, 0, 0, iArr);
        } else {
            LLIIIZ(iArr);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoID(String str) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(14, 0, 0, str);
        } else {
            LJJLIIIJLJLI(str);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoInfoListener(VideoInfoListener videoInfoListener) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoInfoListener ");
            sb.append(videoInfoListener);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        this.n7 = videoInfoListener;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoModel(IVideoModel iVideoModel) {
        if (iVideoModel == null) {
            return;
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(16, 0, 0, iVideoModel);
        } else {
            LJJLIIIJLLLLLLLZ(iVideoModel);
        }
    }

    public static boolean LLJJJJJIL(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (!lowerCase.startsWith("mem://bash") && !lowerCase.startsWith("mem://hls") && !C434510Gu6.LIZ(str) && !C434510Gu6.LIZIZ(str)) {
            return false;
        }
        return true;
    }

    public final void LJJLIIJ(final InterfaceC469190ILi interfaceC469190ILi) {
        if (interfaceC469190ILi == null) {
            TTVideoEngineLog.e(LJ(), "_doSnapshot listener is null");
            return;
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.setIntOption(4032, 1);
            this.e.takeScreenshot(new MediaPlayer.OnScreenshotListener() { // from class: X.0IKn
                @Override // com.ss.ttm.player.MediaPlayer.OnScreenshotListener
                public final void onTakeScreenShotCompletion(Bitmap bitmap) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String strLJ = this.LIZIZ.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("_doSnapshot = ");
                        sb.append(bitmap);
                        TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
                    }
                    interfaceC469190ILi.LIZ(0, 0, bitmap);
                }
            });
            this.e.setIntOption(4032, 0);
        } else {
            TTVideoEngineLog.e(LJ(), "_doSnapshot player is null");
            interfaceC469190ILi.LIZ(0, 0, null);
        }
    }

    public final void LJLJI(String str) {
        if (this.z7 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f1606O = jCurrentTimeMillis;
            this.z7.LJJLIIIJL(LIZIZ(110, this.U8));
            if (PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
                this.z7.LLF(this.Qd);
            }
            this.z7.LJIJJ(jCurrentTimeMillis, str, C21717719sK.LJ);
            if (!PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
                this.Qd = this.z7.LJJIIZI();
            }
        }
    }

    public final void LLIIIZ(int[] iArr) {
        int length = iArr.length;
        if (length <= 0) {
            return;
        }
        int length2 = MediaPlayer.MEDIA_PLAYER_SUPPORT_SAMPLERATES.length;
        this.K8 = 0;
        int i = 0;
        do {
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                if (MediaPlayer.MEDIA_PLAYER_SUPPORT_SAMPLERATES[i2] == iArr[i]) {
                    this.K8 = (1 << i2) | this.K8;
                    break;
                }
                i2++;
            }
            i++;
        } while (i < length);
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.setIntOption(111, this.K8);
        }
    }

    public final void LLIL(int i) {
        if (!PlayerSettingCenter.isDisableUpdateCurrentPosToMDL().booleanValue()) {
            LLLFFI(1, i);
        }
        if (PlayerSettingCenter.getSyncPlayInfoToMdlAsync() && ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1C7B.LIZ(new ARunnableS347S0100000_11(this, 46), false);
        } else {
            LLJLL();
        }
    }

    public final String[] LLILZIL(String[] strArr) {
        if (LIZIZ(302, this.d5) == 0) {
            return strArr;
        }
        for (int i = 0; i < strArr.length; i++) {
            if (!TextUtils.isEmpty(strArr[i])) {
                strArr[i] = TTHelper.LIZ(strArr[i]);
            }
        }
        return strArr;
    }

    public final boolean LLJJJIL(IVideoModel iVideoModel) {
        if (iVideoModel == null) {
            return false;
        }
        if ((!iVideoModel.hasFormat(IVideoModel.Format.DASH) || !LLJJJ(1)) && (!iVideoModel.hasFormat(IVideoModel.Format.MP4) || !LLJJJ(2))) {
            return false;
        }
        return iVideoModel.isSupportBash();
    }

    public final void LLLIIIIL(String str) {
        if (this.Ff != 1) {
            return;
        }
        if (str != null) {
            int iMin = 3900;
            if (str.length() > 3900) {
                int length = str.length();
                int i = 0;
                while (iMin < length) {
                    TTVideoEngineLog.d(LJ(), str.substring(i, iMin));
                    i += 3900;
                    iMin = Math.min(iMin + 3900, length);
                }
                TTVideoEngineLog.i(LJ(), str.substring(i, iMin));
                return;
            }
        }
        TTVideoEngineLog.i(LJ(), str);
    }

    @Override // X.InterfaceC2178721A8l
    public final void configResolution(Resolution resolution) throws Throwable {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("configResolution ");
            sb.append(resolution);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (resolution == null) {
            return;
        }
        LJJIJ(resolution, null);
    }

    @Override // X.InterfaceC2178721A8l
    public final void initSRStrategyConfig(C0IK5 c0ik5) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]initSRStrategyConfig mSRStrategy=");
            sb.append(this.X9);
            sb.append(" config=");
            sb.append(c0ik5);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (c0ik5 == null) {
            return;
        }
        this.W9 = true;
        c0ik5.LJJI = 1;
        C0IK0 c0ik0 = this.X9;
        c0ik0.LIZJ = 0;
        c0ik0.LJIIJJI(c0ik5);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ILC] */
    @Override // X.InterfaceC2178721A8l
    public final void setAIBarrageInfoListener(C0IME c0ime) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AIBarrage: set listen exist: ");
            sb.append(0);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Ya == null) {
            this.Ya = new MaskInfo() { // from class: X.0ILC
                @Override // com.ss.ttm.player.MaskInfo
                public final void onMaskInfoCallback(int i, int i2, String str) {
                    this.LIZ.getClass();
                    TTVideoEngineLog.e(this.LIZ.LJ(), "AIBarrage listener is null or switcher is off");
                }
            };
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setAdditionSubModel(InterfaceC469210ILk interfaceC469210ILk) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subtitle: set addition sub model: ");
            sb.append(interfaceC469210ILk.toString());
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.setStringOption(1600, interfaceC469210ILk.toString());
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setAudioProcessor(AudioProcessor audioProcessor) {
        if (this.h9 == 1 && this.Sd.LIZ(false)) {
            this.Sd.LJ(109, 441, 0, audioProcessor);
            return;
        }
        this.g9 = audioProcessor;
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return;
        }
        ((MediaPlayerWrapper) mediaPlayer).setAudioProcessor(audioProcessor);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCustomStr(String str) {
        if (this.z7 != null && !TextUtils.isEmpty(str)) {
            if (str.length() > 512) {
                str = str.substring(0, 512);
                TTVideoEngineLog.i(LJ(), "customStr too long to be truncated!");
            }
            this.z7.LJIJI = str;
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setGroupIdUseDataLoader(String str) {
        this.Mg = str;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set groupID: ");
            sb.append(this.Mg);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final void setIsMute(boolean z) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setIsMute:");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZLLL(10, z ? 1 : 0);
        } else {
            super.setIsMute(z);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setListener(VideoEngineListener videoEngineListener) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setListener ");
            sb.append(videoEngineListener);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        this.k7.b = videoEngineListener;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPreloaderItem(TTAVPreloaderItem tTAVPreloaderItem) {
        if (tTAVPreloaderItem == null) {
            this.q8 = false;
            return;
        }
        if (TextUtils.isEmpty(null)) {
            setVideoID(null);
        } else if (this.Sd.LIZ(false)) {
            this.Sd.LJ(15, 0, 0, tTAVPreloaderItem);
        } else {
            LJJLIIIJILLIZJL(tTAVPreloaderItem);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setReportLogEnable(boolean z) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setReportLogEnable ");
            sb.append(z);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        C2378381Hwn c2378381Hwn = this.z7;
        c2378381Hwn.LJLJJI = z;
        c2378381Hwn.LJI.LJJZZIII = z;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setRotation(int i) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZLLL(28, i);
            return;
        }
        VideoSurface videoSurface = this.m9;
        if (videoSurface == null) {
            return;
        }
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            i = 0;
        }
        this.Y4 = i;
        videoSurface.setIntOption(29, i);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setStartTime(int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setStartTime:");
            sb.append(i);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.c8 = i;
        this.z7.LJJIJIL = i;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSubAuthToken(String str) {
        String strLIZIZ = TTHelper.LIZIZ(str, null);
        if (!TextUtils.isEmpty(strLIZIZ)) {
            try {
                TextUtils.isEmpty(new JSONObject(strLIZIZ).optString("GetSubtitleAuthToken"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "sesubaut1tok", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d(LJ(), O.C("setSubAuthToken ", str));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSubDesInfoModel(InterfaceC469200ILj interfaceC469200ILj) {
        if (TTVideoEngineLog.disableStringBuilderOptimize() && interfaceC469200ILj != null) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subtitle: set subtitle description info: ");
            sb.append(interfaceC469200ILj.toString());
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        this.Sd.LJIIIZ(new ARunnableS150S0200000_11(this, interfaceC469200ILj, 17));
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSubInfoCallBack(C469410IMe c469410IMe) {
        int i;
        this.m7 = c469410IMe;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subtitle: set callback, null: %d");
            if (c469410IMe == null) {
                i = 1;
            } else {
                i = 0;
            }
            sb.append(i);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Za == null) {
            this.Za = new SubInfo() { // from class: X.0IMd
                @Override // com.ss.ttm.player.SubInfo
                public final void onSubLoadFinished(int i2) {
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ;
                    if (tTVideoEngineImpl.m7 != null && tTVideoEngineImpl.f14123me > 0) {
                        TTVideoEngineLog.d(tTVideoEngineImpl.LJ(), "subtitle call back: finished old did call back");
                        this.LIZ.m7.LIZIZ();
                    } else {
                        TTVideoEngineLog.e(tTVideoEngineImpl.LJ(), "mSubInfoCallBack is null or mEnableSub == 0");
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubSwitchCompleted(int i2, int i3) {
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ;
                    C469410IMe c469410IMe2 = tTVideoEngineImpl.m7;
                    if (c469410IMe2 != null && tTVideoEngineImpl.f14123me > 0) {
                        c469410IMe2.LIZLLL(i2, i3);
                    } else {
                        TTVideoEngineLog.e(tTVideoEngineImpl.LJ(), "mSubInfoCallBack is null");
                    }
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubInfoCallback2(int i2, String str) {
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ;
                    C469410IMe c469410IMe2 = tTVideoEngineImpl.m7;
                    if (c469410IMe2 != null && tTVideoEngineImpl.f14123me > 0) {
                        c469410IMe2.LIZ(i2, str);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            String strLJ2 = this.LIZ.LJ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("subtitle: callback2: ");
                            sb2.append(str);
                            TTVideoEngineLog.d(strLJ2, StringBuilderCache.release(sb2));
                            return;
                        }
                        return;
                    }
                    TTVideoEngineLog.e(tTVideoEngineImpl.LJ(), "mSubInfoCallBack is null or mEnableSub == 0");
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubLoadFinished2(int i2, String str) throws JSONException {
                    boolean z;
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ;
                    if (tTVideoEngineImpl.m7 != null && tTVideoEngineImpl.f14123me > 0) {
                        TTVideoEngineLog.d(tTVideoEngineImpl.LJ(), "subtitle: call back: finished did call back");
                        if (i2 >= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            if (z) {
                                i2 = 0;
                            }
                            jSONObject.put("code", i2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.TTVideoEngineImpl$8", "onSubLoadFinished2", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        this.LIZ.m7.getClass();
                        return;
                    }
                    TTVideoEngineLog.e(tTVideoEngineImpl.LJ(), "mSubInfoCallBack is null or mEnableSub == 0");
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubInfoCallback(int i2, int i3, String str) throws JSONException {
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ;
                    if (tTVideoEngineImpl.m7 != null && tTVideoEngineImpl.f14123me > 0) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("info", str);
                            jSONObject.put("pts", i3);
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                TTVideoEngineLog.d(this.LIZ.LJ(), O.C("subtitle: callback: ", str));
                            }
                            this.LIZ.m7.LIZ(i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            return;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.tt.TTVideoEngineImpl$8", "onSubInfoCallback", "org/json/JSONException", ProfileManager.VERSION);
                            TTVideoEngineLog.e(this.LIZ.LJ(), "put content field failed");
                            return;
                        }
                    }
                    TTVideoEngineLog.e(tTVideoEngineImpl.LJ(), "mSubInfoCallBack is null");
                }
            };
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSubInfoListener(C0IMJ c0imj) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subtitle: set info listener, null: %d");
            sb.append(1);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Za == null) {
            this.Za = new SubInfo() { // from class: X.0IL8
                @Override // com.ss.ttm.player.SubInfo
                public final void onSubLoadFinished(int i) {
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubLoadFinished2(int i, String str) {
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubSwitchCompleted(int i, int i2) {
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubInfoCallback2(int i, String str) {
                    this.LIZ.getClass();
                    TTVideoEngineLog.e(this.LIZ.LJ(), "mSubInfoListener is null");
                }

                @Override // com.ss.ttm.player.SubInfo
                public final void onSubInfoCallback(int i, int i2, String str) {
                    this.LIZ.getClass();
                    TTVideoEngineLog.e(this.LIZ.LJ(), "mSubInfoListener is null");
                }
            };
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurfaceSync(Surface surface) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceSync = ");
            sb.append(C13Y0.LJ(surface));
            sb.append(",this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        LLIIIL(surface, LIZIZ(950, (int) this.Oe), false, false);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoBufferListener(C0IML c0iml) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoBufferListener ");
            sb.append(c0iml);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        this.k7.c = c0iml;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVideoEngineSimpleCallback ");
            sb.append(videoEngineCallback);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        this.k7.a = videoEngineCallback;
    }

    @Override // X.InterfaceC2178721A8l
    public final void snapshot(InterfaceC469190ILi interfaceC469190ILi) {
        if (interfaceC469190ILi == null) {
            TTVideoEngineLog.d(LJ(), "snapshotListener is null");
            return;
        }
        if (this.m9 == null) {
            TTVideoEngineLog.d(LJ(), "TextureSurface is null");
            interfaceC469190ILi.LIZ(0, 0, null);
        } else {
            Bundle bundle = new Bundle();
            bundle.putBoolean("origin_video", true);
            this.m9.saveFrame(bundle, new C473890IbQ(interfaceC469190ILi));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void updateSRStrategyConfig(C0IK5 c0ik5) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]updateSRStrategyConfig mSRStrategy=");
            sb.append(this.X9);
            sb.append(" config=");
            sb.append(c0ik5);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.X9.LJIIJJI(c0ik5);
    }

    @Override // X.AbstractC468780IJt
    public final void LJII(int i) {
        int iLIZIZ;
        if (this.z) {
            i = 100;
        }
        this.H0 = i;
        LLLFFI(2, i);
        if (this.Sd.LIZIZ()) {
            this.Sd.LJII(403, i, 0, null);
        } else {
            this.k7.onBufferingUpdate(this.Ig, i);
        }
        if ((TTVideoEngine.sColdStartOptimize && this.F == 1) || (iLIZIZ = LIZIZ(1218, this.pf)) <= 0) {
            return;
        }
        C1281740jLl c1281740jLl = C469180ILh.LIZ;
        c1281740jLl.LIZJ = iLIZIZ;
        int iLIZIZ2 = LIZIZ(1219, this.qf);
        if (iLIZIZ2 == 0) {
            c1281740jLl.LIZIZ = 60;
        } else {
            c1281740jLl.LIZIZ = iLIZIZ2;
        }
        c1281740jLl.LJI(this.d);
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn == null) {
            return;
        }
        c2378381Hwn.LJIJ("metrics", 1);
    }

    public final float LJJIJIIJIL(int i) {
        C2181731AKa c2181731AKa;
        MediaPlayer mediaPlayer = this.e;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv", "dog6", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
        }
        if (i != 70) {
            if (i != 71) {
                if (i != 344) {
                    if (i == 474 && (c2181731AKa = this.p4) != null) {
                        return c2181731AKa.LIZ;
                    }
                } else {
                    return this.X5;
                }
            } else if (mediaPlayer != null) {
                return mediaPlayer.getFloatOption(150, 0.0f);
            }
            return 0.0f;
        }
        if (this.we <= 0.0f && mediaPlayer != null) {
            this.we = mediaPlayer.getFloatOption(151, 0.0f);
        }
        return this.we;
    }

    public final void LJJJLZIJ(String str) {
        if ((str != null && !str.equals(this.A) && (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 1L) || this.M)) || this.Vg == 1) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set local url:");
                sb.append(str);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            LJJIFFI();
            this.o3.LIZIZ = 0;
            this.G = false;
            this.V = 0;
            this.A8 = true;
            this.W7 = null;
        }
        this.M = true;
        this.o3.LJIIJJI = false;
        this.z = true;
        this.A = str;
        this.L8 = 0L;
        this.z7.LJLJLJ(0, "");
        Resolution resolution = Resolution.Undefine;
        this.I7 = resolution;
        this.z7.LJJ(LLD(resolution), "");
    }

    public final void LJJLI(TTVideoEnginePlayItem tTVideoEnginePlayItem) {
        boolean zIsExpired = tTVideoEnginePlayItem.isExpired();
        if (!TextUtils.isEmpty(tTVideoEnginePlayItem.playURL) && !zIsExpired) {
            LJJIFFI();
            if (!tTVideoEnginePlayItem.equals(this.z8)) {
                if (this.z8 != null) {
                    LJZI();
                }
                this.y8 = true;
                this.A8 = true;
                this.C8 = true;
                this.B8 = true;
                this.o3.LIZIZ = 0;
                this.G = false;
                this.V = 0;
                this.W7 = null;
            }
            this.o3.LJIIJJI = false;
            this.z8 = tTVideoEnginePlayItem;
            this.L8 = 0L;
            Resolution resolution = tTVideoEnginePlayItem.resolution;
            if (resolution != null) {
                this.I7 = resolution;
            }
            String str = tTVideoEnginePlayItem.vid;
            this.e7 = str;
            this.z7.LJLJLJ(2, str);
            return;
        }
        setVideoID(tTVideoEnginePlayItem.vid);
    }

    public final void LJJLIIIIJ(PlaybackParams playbackParams) {
        boolean z;
        super.setPlaybackParams(playbackParams);
        if (playbackParams != null && playbackParams.getSpeed() != -1.0f) {
            C0IK0 c0ik0 = this.X9;
            C0IK5 c0ik5 = new C0IK5();
            if (((int) (playbackParams.getSpeed() * 100.0f)) != 100) {
                z = true;
            } else {
                z = false;
            }
            c0ik5.LJIIZILJ = Boolean.valueOf(z);
            c0ik0.LJIIJJI(c0ik5);
        }
        if (this.e != null) {
            C0IK0 c0ik02 = this.X9;
            if (c0ik02.LIZJ == 0 && this.o3.LJIILJJIL) {
                boolean z2 = c0ik02.LIZLLL;
                this.s9 = z2 ? 1 : 0;
                int i = c0ik02.LJ;
                this.Le = i;
                LLJIJIL(z2 ? 1 : 0, i);
            }
        }
        if (playbackParams != null) {
            this.z7.LJLJJI(playbackParams);
        }
    }

    public final void LJJLIIIJILLIZJL(TTAVPreloaderItem tTAVPreloaderItem) {
        tTAVPreloaderItem.getClass();
        this.I7 = Resolution.Standard;
        LJJIFFI();
        TTAVPreloaderItem tTAVPreloaderItem2 = this.r8;
        if (tTAVPreloaderItem2 != null && !tTAVPreloaderItem2.equals(tTAVPreloaderItem)) {
            LJZI();
            this.z = false;
            this.A8 = true;
            this.C8 = true;
            this.B8 = true;
            this.o3.LIZIZ = 0;
            this.G = false;
            this.V = 0;
            this.C7 = null;
            this.W7 = null;
        }
        this.o3.LJIIJJI = false;
        this.q8 = true;
        this.r8 = tTAVPreloaderItem;
        this.L8 = 0L;
        this.e7 = null;
        this.z7.LJLJLJ(3, null);
        TTVideoEngineLog.i(LJ(), "set preloaderitem");
    }

    public final void LJJLIIIJLJLI(String str) {
        if ((str != null && !str.equals(this.e7) && (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 1L) || this.M)) || this.Vg == 1) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set video id:");
                sb.append(str);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            LJJIFFI();
            this.z = false;
            this.A8 = true;
            this.C8 = true;
            this.B8 = true;
            this.o3.LIZIZ = 0;
            this.G = false;
            this.V = 0;
            this.W7 = null;
        }
        this.M = true;
        this.o3.LJIIJJI = false;
        this.e7 = str;
        this.L8 = 0L;
        this.z7.LJLJLJ(5, str);
    }

    public final void LJJLL(String str) {
        if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
            return;
        }
        Surface surface = this.i;
        SurfaceHolder surfaceHolderLLJILLL = LLJILLL();
        StringBuilder sb = new StringBuilder();
        sb.append(this);
        sb.append(" -> ");
        sb.append(str);
        sb.append(" dumpSurface: mSurface = ");
        sb.append(C13Y0.LJ(surface));
        if (surface != null) {
            sb.append(" isValid = ");
            sb.append(surface.isValid());
        }
        sb.append(", getRealSurfaceHolder() = ");
        sb.append(surfaceHolderLLJILLL);
        if (surfaceHolderLLJILLL != null) {
            Surface surface2 = surfaceHolderLLJILLL.getSurface();
            sb.append(" surface = ");
            sb.append(C13Y0.LJ(surface2));
            if (surface2 != null) {
                sb.append(" isValid = ");
                sb.append(surface2.isValid());
            }
        }
        VideoSurface videoSurface = this.m9;
        sb.append(", mTextureSurface = ");
        sb.append(videoSurface);
        if (videoSurface != null) {
            sb.append(" isValid = ");
            sb.append(videoSurface.isValid());
        }
        TTVideoEngineLog.d(LJ(), sb.toString());
    }

    public final void LLIIIJ(String str) {
        this.Yd = str;
        if (!TextUtils.isEmpty(str) && this.ne > 0) {
            this.e.setIntOption(618, this.f14123me);
            this.e.setStringOption(617, this.Yd);
            this.z7.LJLIIL(83, System.currentTimeMillis());
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sub option: ");
            sb.append(this.f14123me);
            sb.append("sub thread: ");
            sb.append(this.ne);
            sb.append(" url:");
            sb.append(this.Yd);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LLJI(int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.i(LJ(), "doOpenAesBoost open=" + i + " mHasFirstFrameShown=" + this.o3.LJIILJJIL);
        }
        if (this.m9 != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putInt("action", 19);
                bundle.putInt("effect_type", 28);
                bundle.putInt("int_value", 1);
                this.m9.setEffect(bundle);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "doOpenAesBoost", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.i(LJ(), "doOpenAesBoost exp = " + e);
            }
        }
    }

    public final void LLJILJIL(String str) {
        String strOptString;
        String strLIZIZ = TTHelper.LIZIZ(str, null);
        if (!TextUtils.isEmpty(strLIZIZ)) {
            try {
                JSONObject jSONObject = new JSONObject(strLIZIZ);
                String strOptString2 = jSONObject.optString("GetPlayInfoToken");
                this.j5 = strOptString2;
                if (TextUtils.isEmpty(strOptString2)) {
                    this.j5 = strLIZIZ;
                }
                strOptString = jSONObject.optString("TokenVersion");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "doseplaut1tok", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.j5 = strLIZIZ;
            }
        } else {
            strOptString = "";
        }
        if (!TextUtils.isEmpty(strOptString) && strOptString.equals("V2")) {
            this.i5 = 4;
        } else {
            this.i5 = 2;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d(LJ(), "setPlayAuthToken " + str + " version = " + this.i5);
        }
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJJJLI = this.i5;
            c2378381Hwn.LJJJJLL = str;
        }
    }

    public final boolean LLJJJJ(IVideoModel iVideoModel) {
        boolean z;
        boolean z2;
        if (iVideoModel == null) {
            return false;
        }
        if (this.H2 > 0) {
            if (this.C2.getIntOption(33) == 1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = this.u4;
        }
        if (this.H2 > 0) {
            if (this.C2.getIntOption(671) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = this.v4;
        }
        if (iVideoModel.hasFormat(IVideoModel.Format.DASH)) {
            return true;
        }
        if (iVideoModel.hasFormat(IVideoModel.Format.MP4)) {
            if (!z || !LLJJJIL(iVideoModel)) {
                return false;
            }
            return true;
        }
        IVideoModel.Format format = IVideoModel.Format.HLS;
        if (!iVideoModel.hasFormat(format) || !z2 || !iVideoModel.hasFormat(format) || !iVideoModel.isSupportHLSSeamlessSwitch()) {
            return false;
        }
        return true;
    }

    public final void LLLIILIL(int i) {
        if (this.n != i) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playback state changed, prev:");
                sb.append(this.n);
                sb.append(", current:");
                sb.append(i);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            this.n = i;
            if (this.Sd.LIZIZ()) {
                this.Sd.LJII(400, this.n, 0, null);
            } else {
                this.k7.onPlaybackStateChanged(this.Ig, this.n);
            }
            if (PlayerSettingCenter.getEngineInstanceCountReport()) {
                TTVideoEngineMonitor.getInstance(this.d).engineStateChange(this.Me, i);
                return;
            }
            TTVideoEngineMonitor tTVideoEngineMonitor = this.B7;
            if (tTVideoEngineMonitor == null) {
                return;
            }
            tTVideoEngineMonitor.engineStateChange(this.Me, i);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoader(C0ILW c0ilw) throws Throwable {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(32, 0, 0, c0ilw);
            return;
        }
        String[] strArr = c0ilw.LIZIZ;
        LJJJLIIL(c0ilw.LIZLLL, c0ilw.LIZJ, strArr, c0ilw.LIZ);
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final void setLooping(boolean z) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setLooping:");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZLLL(6, z ? 1 : 0);
        } else {
            LJJL(z);
        }
        String strLJ2 = LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("set looping value:");
        sb2.append(z ? 1 : 0);
        TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final void setPlaybackParams(PlaybackParams playbackParams) {
        if (playbackParams != null && TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPlaybackParams:");
            sb.append(playbackParams);
            sb.append(", speed:");
            sb.append(playbackParams.getSpeed());
            sb.append(", pitch:");
            sb.append(playbackParams.getPitch());
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        this.o = playbackParams;
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(53, 0, 0, playbackParams);
        } else {
            LJJLIIIIJ(playbackParams);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurface(Surface surface) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setsurface = ");
            sb.append(C13Y0.LJ(surface));
            sb.append(", pre-surface:");
            sb.append(C13Y0.LJ(this.i));
            sb.append(",this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (surface == null) {
            this.Pa = System.currentTimeMillis();
        }
        if (PlayerSettingCenter.getOptimizeSetSurfaceApi()) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "Optimize Set Surface Api");
            }
            if (this.Sd.LIZ(false)) {
                LJJLIIIJL(surface, -1L, false);
                return;
            } else {
                LJJLIIIJL(surface, 0L, false);
                return;
            }
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(54, 0, 0, surface);
        } else {
            LJJLIIIJL(surface, 0L, false);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurfaceHolderSync(SurfaceHolder surfaceHolder) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceHolderSync = ");
            sb.append(surfaceHolder);
            sb.append(", this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (surfaceHolder == null) {
            this.Pa = System.currentTimeMillis();
        }
        if (PlayerSettingCenter.getOptimizeSetSurfaceApi()) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "Optimize Set Surface Api");
            }
            if (this.Sd.LIZ(false)) {
                LJJLIIIJJIZ(surfaceHolder, false, this.Oe);
                return;
            } else {
                LJJLIIIJJIZ(surfaceHolder, false, 0L);
                return;
            }
        }
        if (this.Sd.LIZ(false)) {
            if (this.Sd.LJIIJJI(LIZIZ(950, (int) this.Oe), surfaceHolder, 55, 0, 0) || surfaceHolder == null) {
                return;
            }
            this.Qa = 1;
            return;
        }
        LJJLIIIJJIZ(surfaceHolder, false, 0L);
    }

    @Override // X.InterfaceC2178721A8l
    public final void snapshot2(InterfaceC469190ILi interfaceC469190ILi) {
        if (this.m9 != null) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't use player snapshot, textureSurface = ");
            sb.append(this.m9);
            TTVideoEngineLog.w(strLJ, StringBuilderCache.release(sb));
            interfaceC469190ILi.LIZ(0, 0, null);
            return;
        }
        if (this.Sd.LIZ(false)) {
            if (!this.Sd.LJIIJJI(this.Oe, interfaceC469190ILi, 58, 0, 0)) {
                String strLJ2 = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("snapshot timeout = ");
                sb2.append(this.Oe);
                TTVideoEngineLog.e(strLJ2, StringBuilderCache.release(sb2));
                interfaceC469190ILi.LIZ(0, 0, null);
                return;
            }
            return;
        }
        LJJLIIJ(interfaceC469190ILi);
    }

    @Override // X.AbstractC468780IJt
    public final void LJIIIIZZ(MediaPlayer mediaPlayer) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive onCompletion,this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        C2378381Hwn c2378381Hwn = this.z7;
        C2378391Hwo c2378391Hwo = c2378381Hwn.LIZIZ;
        if (c2378391Hwo != null) {
            c2378391Hwo.LJLLJ = 1;
        }
        if (!this.W) {
            this.o3.LJIILL = true;
            LLLIILIL(0);
            C0IKN c0ikn = this.L0;
            if (c0ikn != null) {
                c0ikn.LJ();
                this.z7.LIZIZ.LLD = this.L0.LIZJ();
                this.z7.LJJJJIZL(this.Sg, this.L0.LIZIZ());
            }
            LLILII(this.o3.LJII, true);
            C2378381Hwn c2378381Hwn2 = this.z7;
            int i = this.o3.LJII;
            C2378391Hwo c2378391Hwo2 = c2378381Hwn2.LIZIZ;
            if (c2378391Hwo2 != null) {
                c2378391Hwo2.LJLIIIL = i;
            }
            LLILL();
            this.z7.LJJIJIL(3);
            LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
            C469520IMp.LIZJ(45, this.p8, !this.g1);
            this.o3.LJIILJJIL = false;
            this.a8 = false;
            this.F7 = -1L;
            this.G7 = -1L;
            this.b8 = false;
            this.X7 = false;
            LLIZ(false);
            this.V = 0;
            this.P = false;
            C0IKE c0ike = this.o3;
            c0ike.LJIIJJI = false;
            this.L = true;
            c0ike.LJIILIIL = false;
            LLILLIZIL(3);
            VideoSurface videoSurface = this.m9;
            if (videoSurface != null) {
                videoSurface.setIntOption(33, 0);
            }
            if (PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
                LJL();
            }
        } else {
            c2378381Hwn.LJJIIZ++;
            C0HKT.LIZJ(String.valueOf(System.currentTimeMillis()), c2378381Hwn.LLIZLLLIL);
        }
        if (this.Sd.LIZIZ()) {
            this.Sd.LJII(408, 0, 0, null);
        } else {
            this.k7.onCompletion(this.Ig);
        }
        if (mediaPlayer.isOSPlayer()) {
            this.f1605J = false;
        }
        this.c8 = 0;
    }

    public final long LJJIJL(int i) {
        MediaPlayer mediaPlayer = this.e;
        long longOption = -1;
        try {
            if (i != 81) {
                if (i != 315) {
                    if (i != 461) {
                        if (i != 614) {
                            if (i != 615) {
                                switch (i) {
                                    case 60:
                                        if (this.ve < 0 && mediaPlayer != null) {
                                            this.ve = mediaPlayer.getLongOption(171, 0L);
                                        }
                                        return this.ve;
                                    case 61:
                                        if (mediaPlayer != null) {
                                            return mediaPlayer.getLongOption(73, 0L);
                                        }
                                        break;
                                    case BaseNotice.CREATOR /* 62 */:
                                        if (mediaPlayer != null) {
                                            return mediaPlayer.getLongOption(72, 0L);
                                        }
                                        break;
                                    case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                                        if (mediaPlayer != null) {
                                            return mediaPlayer.getLongOption(63, -1L);
                                        }
                                        break;
                                    case 64:
                                        if (mediaPlayer != null) {
                                            return mediaPlayer.getLongOption(468, -1L);
                                        }
                                        break;
                                    default:
                                        if (this.H2 > 0) {
                                            return this.C2.getLongOption(i);
                                        }
                                        break;
                                }
                            } else {
                                longOption = this.G7;
                                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                    String strLJ = LJ();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("get mRenderStartTime:");
                                    sb.append(longOption);
                                    TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
                                    return longOption;
                                }
                            }
                        } else {
                            longOption = this.F7;
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                String strLJ2 = LJ();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("get mPlayStartTime:");
                                sb2.append(longOption);
                                TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
                                return longOption;
                            }
                        }
                    } else {
                        return this.Gb;
                    }
                } else if (mediaPlayer != null) {
                    return mediaPlayer.getLongOption(46, 0L);
                }
            } else if (mediaPlayer != null) {
                longOption = mediaPlayer.getLongOption(ReportExperiment.MASK_REPORT, 0L);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ3 = LJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("get value of KeyIsLastBufferSizeU64: ");
                    sb3.append(longOption);
                    TTVideoEngineLog.i(strLJ3, StringBuilderCache.release(sb3));
                    return longOption;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv", "dog5", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
        }
        return longOption;
    }

    public final String LJJIL(int i) {
        MediaPlayer mediaPlayer = this.e;
        String string = "";
        try {
            if (i != 80) {
                if (i != 82) {
                    if (i != 462) {
                        if (i != 477) {
                            if (i != 716) {
                                if (i != 957) {
                                    if (i == 1001 && mediaPlayer != null) {
                                        return mediaPlayer.getStringOption(482);
                                    }
                                } else if (mediaPlayer != null) {
                                    return mediaPlayer.getStringOption(1002);
                                }
                            } else if (mediaPlayer != null) {
                                return mediaPlayer.getStringOption(473);
                            }
                        } else {
                            C2378381Hwn c2378381Hwn = this.z7;
                            if (c2378381Hwn != null) {
                                return c2378381Hwn.LJJIIZ(47);
                            }
                        }
                    } else {
                        Map<String, C0ILN> map = this.S7;
                        if (map != null) {
                            for (Map.Entry entry : ((HashMap) map).entrySet()) {
                                String str = (String) entry.getKey();
                                C0ILN c0iln = (C0ILN) entry.getValue();
                                if (str != null && c0iln != null) {
                                    HashMap map2 = new HashMap();
                                    map2.put("ip", c0iln.LIZ);
                                    map2.put("dns", c0iln.LIZIZ);
                                    map2.put("dns_cache_open", Integer.valueOf(c0iln.LIZJ));
                                    map2.put("server_dns_open", Integer.valueOf(c0iln.LIZLLL));
                                    map2.put("url_desc", c0iln.LJ);
                                    string = map2.toString();
                                }
                            }
                        }
                    }
                } else {
                    if (TTVideoEngine.isForceUsePluginPlayer()) {
                        return MediaPlayerWrapper.getPluginVersion();
                    }
                    return TTPlayerConfiger.getValue(14, "");
                }
            } else if (mediaPlayer != null) {
                return mediaPlayer.getStringOption(142);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv", "dog7", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
        }
        return string;
    }

    public final void LJLLI(String str) {
        int i;
        boolean z;
        int i2;
        IVideoModel iVideoModel;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hostnameURL:");
            sb.append(str);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        C0IKE c0ike = this.o3;
        if (c0ike.LJIJJLI) {
            TTVideoEngineLog.w(LJ(), "_parseDNS should stop");
            return;
        }
        c0ike.LIZIZ = 2;
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJLIIIJJI(0, System.currentTimeMillis());
        }
        try {
            C0H45 c0h45 = new C0H45(this.d, getNetClientSetByUser(), new URL(str).getHost());
            this.D7 = c0h45;
            c0h45.LIZLLL = new C0H4D(this) { // from class: X.0IKA
                public final WeakReference<TTVideoEngineImpl> LIZ;

                @Override // X.C0H4D
                public final void onCancelled() {
                    TTVideoEngineLog.i(AbstractC468780IJt.LJFF(this.LIZ.get()), "dns cancelled");
                }

                {
                    this.LIZ = new WeakReference<>(this);
                }

                @Override // X.C0H4D
                public final void onRetry(Error error) {
                    if (error != null) {
                        return;
                    }
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        AbstractC468780IJt.LJFF(tTVideoEngineImpl);
                        StringBuilderCache.get().append("fetcher should retry, error:");
                        throw new NullPointerException("toString");
                    }
                    if (tTVideoEngineImpl == null) {
                        return;
                    }
                    tTVideoEngineImpl.z7.LJIILLIIL.add(error);
                }

                @Override // X.C0H4D
                public final void onCompletion(JSONObject jSONObject, Error error) throws Throwable {
                    String strOptString;
                    TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                    if (tTVideoEngineImpl == null) {
                        return;
                    }
                    if (tTVideoEngineImpl.o3.LJIJJLI) {
                        TTVideoEngineLog.w(AbstractC468780IJt.LJFF(tTVideoEngineImpl), "MyDNSCompletionListener should stop");
                        return;
                    }
                    if (error != null) {
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            String strLJFF = AbstractC468780IJt.LJFF(tTVideoEngineImpl);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("dns failed:");
                            sb2.append(error.toString());
                            TTVideoEngineLog.e(strLJFF, StringBuilderCache.release(sb2));
                        }
                        tTVideoEngineImpl.LLJLLL(error);
                        return;
                    }
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("ip");
                        long jOptLong = jSONObject.optLong("time");
                        String strOptString2 = jSONObject.optString("dns_type");
                        C2378381Hwn c2378381Hwn2 = tTVideoEngineImpl.z7;
                        if (c2378381Hwn2 != null) {
                            c2378381Hwn2.LJJLIIIJ(jOptLong);
                            tTVideoEngineImpl.z7.LJLL(86, strOptString2);
                        }
                    } else {
                        strOptString = null;
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        tTVideoEngineImpl.LLJLLL(new Error("", -9997, "DNS result empty"));
                        TTVideoEngineLog.e(AbstractC468780IJt.LJFF(tTVideoEngineImpl), "dns parse empty");
                    } else if (tTVideoEngineImpl.Sd.LIZ(false)) {
                        tTVideoEngineImpl.Sd.LJ(300, 0, 0, strOptString);
                    } else {
                        tTVideoEngineImpl.LJJJI(strOptString);
                    }
                }
            };
            if (this.v2 != 0) {
                this.D7.LJIIL = true;
            }
            C0H45 c0h452 = this.D7;
            if (this.Q8) {
                i = 1;
            } else {
                i = 0;
            }
            if (LIZIZ(18, i) == 1) {
                z = true;
            } else {
                z = false;
            }
            c0h452.LJIILIIL = z;
            int iLIZIZ = LIZIZ(19, this.R8);
            if (iLIZIZ > 0) {
                this.D7.LJIILL = iLIZIZ;
            }
            if (this.ma) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (LIZIZ(403, i2) == 1 && (iVideoModel = this.u7) != null) {
                C0H45 c0h453 = this.D7;
                c0h453.LJIILJJIL = true;
                JSONObject dnsInfo = iVideoModel.getDnsInfo();
                Long lValueOf = Long.valueOf(this.u7.getVideoRefLong(216));
                c0h453.LJIJ = dnsInfo;
                c0h453.LJIJI = lValueOf.longValue();
            }
            this.D7.LIZLLL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "par19", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.d(e);
        }
    }

    public final void LLFF(boolean z) {
        long jMax;
        C2378381Hwn c2378381Hwn;
        TTVideoEngineLog.i(LJ(), "seek complete");
        if (z && (c2378381Hwn = this.z7) != null) {
            c2378381Hwn.LJLIIIL(169);
        }
        if (!isInHousePlayer()) {
            this.o3.LJIILIIL = false;
            this.T = 0L;
            C2378381Hwn c2378381Hwn2 = this.z7;
            if (c2378381Hwn2 != null) {
                c2378381Hwn2.LJJJLL();
                this.z7.LJZI();
            }
        }
        if (this.X7) {
            this.X7 = false;
            LLIZ(false);
            C2378381Hwn c2378381Hwn3 = this.z7;
            if (c2378381Hwn3 != null) {
                c2378381Hwn3.LLD(true);
            }
        }
        if (LLLIIII()) {
            this.m9.setIntOption(33, 1);
        }
        if (this.U != null) {
            if (this.Sd.LIZIZ()) {
                this.Sd.LJII(414, z ? 1 : 0, 0, null);
            } else {
                this.U.onCompletion(z);
            }
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null && LLJJIJI()) {
            long longOption = mediaPlayer.getLongOption(73, -1L);
            long longOption2 = mediaPlayer.getLongOption(72, -1L);
            int intOption = mediaPlayer.getIntOption(62, 0);
            int intOption2 = mediaPlayer.getIntOption(61, 0);
            if (intOption == 1 && intOption2 == 1) {
                jMax = Math.max(0L, Math.min(longOption, longOption2));
            } else if (intOption2 == 1) {
                jMax = Math.max(0L, longOption);
            } else if (intOption != 1) {
                return;
            } else {
                jMax = Math.max(0L, longOption2);
            }
            LLLFFI(5, jMax);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIL(int r8) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LLIIL(int):void");
    }

    public final void LLIIZ(MediaPlayer mediaPlayer) {
        boolean z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_tryRegisterMdlHandle, player type:");
            sb.append(mediaPlayer.getPlayerType());
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        boolean z2 = true;
        if ((!kh && mediaPlayer.getPlayerType() == 1) || (LIZIZ(5010, this.u2 ? 1 : 0) != 0 && !lh && mediaPlayer.getPlayerType() == 5)) {
            int i = DataLoaderHelper.LJJLIL;
            DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
            long jLJJJJIZL = dataLoaderHelper.LJJJJIZL(1003);
            if (jLJJJJIZL != -1) {
                dataLoaderHelper.LJJLIIIJLJLI(1004, (int) mediaPlayer.setLongOption(LivePhotoEditExperiments.DEFAULT, jLJJJJIZL));
                if (mediaPlayer.getPlayerType() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                kh = z;
                if (mediaPlayer.getPlayerType() != 5) {
                    z2 = false;
                }
                lh = z2;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ2 = LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("get handle: ");
                sb2.append(jLJJJJIZL);
                TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
            }
        }
    }

    public final void LLJJI(VideoSurface videoSurface) {
        Bundle bundle;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initSr,mTextureAlgType:");
            sb.append(this.v9);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.v9 != -1 && videoSurface != null) {
            if (this.N9 != null) {
                bundle = new Bundle(this.N9);
            } else {
                bundle = new Bundle();
            }
            bundle.putInt("effect_type", 5);
            bundle.putInt("action", 21);
            bundle.putInt("srAlgType", this.v9);
            bundle.putInt("srMaxSizeWidth", this.K9);
            bundle.putInt("srMaxSizeHeight", this.L9);
            bundle.putInt("enable_bmf", EngineGlobalConfig.getInstance().getEnableBmf());
            bundle.putInt("sr_backend", this.z9);
            bundle.putInt("scale_type", this.A9);
            bundle.putInt("pool_size", this.B9);
            bundle.putString("kernelBinPath", this.w9);
            bundle.putString("oclModleName", this.x9);
            bundle.putString("dspModleName", this.y9);
            bundle.putString("moduleName", "");
            bundle.putString("programCacheDir", this.C9);
            bundle.putInt("use_bmf_component", this.D9);
            bundle.putString("lib_path", this.M9);
            bundle.putInt("bmf_direct_invoke", this.E9);
            bundle.putBundle("init_config_bundle", this.F9);
            bundle.putBundle("pro_config_bun", this.G9);
            bundle.putInt("disable_reinit_effect_when_textarget_change", this.H9);
            videoSurface.setEffect(bundle);
        }
    }

    public final VideoSurface LLJJIII(boolean z) {
        int i;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use sr tex = ");
            sb.append(z);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        TextureRenderManager textureRenderManager = this.l9;
        if (textureRenderManager == null) {
            return null;
        }
        boolean z2 = false;
        if (LIZIZ(650, this.Z9) != 0) {
            i = 4;
        } else {
            i = 0;
        }
        EffectConfig effectConfig = new EffectConfig();
        effectConfig.setEffectOpen(5, z ? 1 : 0);
        if (this.t9.LIZIZ()) {
            effectConfig.setEffectOpen(1, 1);
        }
        if (this.I9) {
            effectConfig.setEffectOpen(8, 1);
        }
        effectConfig.setEGLBitDepth(C0ILX.LIZLLL);
        effectConfig.setOpenRenderDirectly(this.N4);
        if (this.L4 == 1 || this.S4 == 1 || this.T4) {
            z2 = true;
        }
        VideoSurface videoSurfaceGenAvaiableSurface = textureRenderManager.genAvaiableSurface(effectConfig, i, z2);
        if (videoSurfaceGenAvaiableSurface != null) {
            if (z) {
                LLJJI(videoSurfaceGenAvaiableSurface);
            }
            Iterator<InterfaceC469050IKu> it = this.t9.LIZ.values().iterator();
            while (it.hasNext()) {
                it.next().LIZLLL(videoSurfaceGenAvaiableSurface);
            }
            videoSurfaceGenAvaiableSurface.setIntOption(26, this.J4);
        }
        return videoSurfaceGenAvaiableSurface;
    }

    @Override // X.InterfaceC2178721A8l
    public final String getDubbedMemUrl(List<C0INY> list) throws Throwable {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArray2 = new JSONArray();
                    for (C0INY c0iny : list) {
                        if (c0iny != null) {
                            if (!TextUtils.isEmpty(c0iny.LJIIIZ)) {
                                String strLJLJLLL = LJLJLLL(c0iny.LJIIIZ, null, LIZIZ(161, this.Z8), c0iny.LIZ(), Resolution.Undefine, null, null, null, null, 0L);
                                if (!TextUtils.isEmpty(strLJLJLLL)) {
                                    c0iny.LIZIZ = strLJLJLLL;
                                    c0iny.LIZJ = strLJLJLLL;
                                }
                            }
                            JSONObject jSONObjectLIZIZ = c0iny.LIZIZ();
                            if (jSONObjectLIZIZ != null) {
                                int i = c0iny.LIZ;
                                if (i == 0) {
                                    jSONArray.put(jSONObjectLIZIZ);
                                } else if (i == 1) {
                                    jSONArray2.put(jSONObjectLIZIZ);
                                }
                            }
                        }
                    }
                    jSONObject.put("dynamic_video_list", jSONArray);
                    jSONObject.put("dynamic_audio_list", jSONArray2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mem://bash/url_index:0/segment_format:1/");
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    return StringBuilderCache.release(sb);
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "gdubmem3ur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectURL(String str) throws Throwable {
        if (PlayerSettingCenter.getForceMdlInEngine()) {
            int i = DataLoaderHelper.LJJLIL;
            if (C0IQ1.LIZ.LJJJJZ()) {
                String strLJIJ = TTHelper.LJIJ(str);
                setDirectUrlUseDataLoader(str, strLJIJ);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ = LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("engine hook to mdl in setDirectURL. url:");
                    sb.append(str);
                    sb.append(", key:");
                    sb.append(strLJIJ);
                    TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(19, 0, 0, str);
        } else {
            LJJJJZI(str, new String[]{str});
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJI(java.lang.String r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LJJJI(java.lang.String):void");
    }

    public final void LJJLIIIJLLLLLLLZ(IVideoModel iVideoModel) {
        String videoRefStr = iVideoModel.getVideoRefStr(2);
        if (TextUtils.isEmpty(videoRefStr)) {
            TTVideoEngineLog.i(LJ(), "_doSetVideoModel vid is empty");
            return;
        }
        if ((!iVideoModel.equals(this.u7) && (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 1L) || this.M)) || this.Vg == 1) {
            TTVideoEngineLog.i(LJ(), "_doSetVideoModel VideoModel is new");
            LJJIFFI();
            this.z = false;
            this.A8 = true;
            this.C8 = true;
            this.B8 = true;
            this.o3.LIZIZ = 0;
            this.G = false;
            this.V = 0;
            this.C7 = null;
            this.W7 = null;
        }
        this.M = true;
        this.o3.LJIIJJI = false;
        this.u7 = iVideoModel;
        this.v7 = iVideoModel.getVideoRefStr(218);
        String videoRefStr2 = this.u7.getVideoRefStr(217);
        this.w7 = videoRefStr2;
        if (!TextUtils.isEmpty(videoRefStr2)) {
            this.z7.LJJZZI(172, 1);
        }
        this.y7 = this.u7.getVideoRefInt(9);
        this.u7.setUpResolution(this.X8);
        this.e7 = videoRefStr;
        boolean zHasFormat = this.u7.hasFormat(IVideoModel.Format.DASH);
        this.x4 = zHasFormat;
        this.t4 = zHasFormat;
        this.C2.setIntOption(17, zHasFormat ? 1 : 0);
        C469600IMx.LIZ(this.y7, this.e7, this.v7, this.w7);
        if (this.Ne == null) {
            this.Ne = new C0IKP(this.Ig);
        }
        try {
            C469470IMk.LIZJ(this.Ne);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv", "mdlfet1sto1", "java/lang/Throwable", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "fetcherMakerNew exception " + th);
            }
        }
        this.x8 = true;
        this.L8 = 0L;
        this.z7.LJLJLJ(4, this.e7);
        this.z7.LLFZ(iVideoModel);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set video model, fallback api:");
            sb.append(this.w7);
            sb.append(",keyseed:");
            sb.append(this.v7);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Ff == 1) {
            LLLIIIIL(this.u7.toMediaInfoJsonString());
        }
    }

    public final DefaultABRModule LJLIIIL(IVideoModel iVideoModel) throws NumberFormatException {
        boolean z;
        float averageDownloadSpeed;
        float averageDownloadSpeed2;
        float predictSpeed;
        float lastPredictConfidence;
        if (iVideoModel == null || (this.rc == 0 && this.tc == 0)) {
            return null;
        }
        if (!LLJJJJ(iVideoModel) && this.tc <= 0) {
            return null;
        }
        if (this.rc != 1 && !this.sc) {
            z = false;
        } else {
            z = true;
        }
        this.sc = z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ABR] init ABR, algorithm type:");
            sb.append(TTVideoEngine.sABRAlgorithmType);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        ABRConfig.setSwitchSensitivity(LIZIZ(501, this.xc));
        ABRConfig.setStallPenaltyParameter(LIZ(this.Nc, 527));
        ABRConfig.setSwitchPenaltyParameter(LIZ(this.Oc, 528));
        ABRConfig.setBandwidthParameter(LIZ(this.Pc, 529));
        DefaultABRModule defaultABRModule = new DefaultABRModule();
        defaultABRModule.init(new IPlayStateSupplier(this) { // from class: X.0IM1
            public final WeakReference<TTVideoEngineImpl> LIZ;
            public int LIZIZ = -1;
            public int LIZJ = -1;

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final Queue<IABRModuleSpeedRecord> getTimelineNetworkSpeed() {
                return null;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getNetworkState() {
                return C445690HSy.LJFF().LIZ;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getCurrentDownloadAudioBitrate() {
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl == null) {
                    return -1;
                }
                return tTVideoEngineImpl.Lc;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getCurrentDownloadAudioSegmentIndex() {
                MediaPlayer mediaPlayer;
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.e) == null) {
                    return -1;
                }
                return mediaPlayer.getIntOption(519, -1);
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getCurrentDownloadVideoBitrate() {
                MediaPlayer mediaPlayer;
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.e) == null) {
                    return -1;
                }
                return mediaPlayer.getIntOption(601, -1);
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getCurrentDownloadVideoSegmentIndex() {
                MediaPlayer mediaPlayer;
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.e) == null) {
                    return -1;
                }
                return mediaPlayer.getIntOption(520, -1);
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getCurrentPlaybackTime() {
                MediaPlayer mediaPlayer;
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.e) == null) {
                    return -1;
                }
                return mediaPlayer.getCurrentPosition();
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getMaxCacheAudioTime() {
                MediaPlayer mediaPlayer;
                int intOption;
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.e) == null || (intOption = mediaPlayer.getIntOption(24, -1)) <= 0) {
                    return 30000;
                }
                return intOption * 1000;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getMaxCacheVideoTime() {
                MediaPlayer mediaPlayer;
                int intOption;
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.e) == null || (intOption = mediaPlayer.getIntOption(24, -1)) <= 0) {
                    return 30000;
                }
                return intOption * 1000;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final float getPlaySpeed() {
                PlaybackParams playbackParams;
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl == null || (playbackParams = tTVideoEngineImpl.o) == null) {
                    return 1.0f;
                }
                return playbackParams.getSpeed();
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getPlayerAudioCacheTime() {
                MediaPlayer mediaPlayer;
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.e) == null) {
                    return -1;
                }
                return (int) mediaPlayer.getLongOption(73, -1L);
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getPlayerVideoCacheTime() {
                MediaPlayer mediaPlayer;
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.e) == null) {
                    return -1;
                }
                return (int) mediaPlayer.getLongOption(72, -1L);
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final float getDownloadSpeed() {
                Map<String, String> downloadSpeed;
                DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
                if (defaultSpeedPredictor != null && (downloadSpeed = defaultSpeedPredictor.getDownloadSpeed(VideoRef.TYPE_VIDEO)) != null && downloadSpeed.get("download_speed") != null) {
                    return Float.parseFloat(downloadSpeed.get("download_speed"));
                }
                return -1.0f;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final int getLoaderType() {
                MediaPlayer mediaPlayer;
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.e) == null) {
                    return -1;
                }
                try {
                    return Integer.parseInt(mediaPlayer.getStringOption(CameraPositionSearchWaitTime.DEFAULT));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.ttv20", "gloa1ty", "java/lang/Exception", ProfileManager.VERSION);
                    TTVideoEngineLog.d(e);
                    return -1;
                }
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final float getNetworkSpeed() {
                DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
                if (defaultSpeedPredictor != null) {
                    float predictSpeed2 = defaultSpeedPredictor.getPredictSpeed(0);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String strLJFF = AbstractC468780IJt.LJFF(this.LIZ.get());
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[ABR] get network speed:");
                        sb2.append(predictSpeed2);
                        TTVideoEngineLog.d(strLJFF, StringBuilderCache.release(sb2));
                    }
                    return predictSpeed2;
                }
                return -1.0f;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final float getSpeedConfidence() {
                DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
                if (defaultSpeedPredictor != null) {
                    float lastPredictConfidence2 = defaultSpeedPredictor.getLastPredictConfidence();
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String strLJFF = AbstractC468780IJt.LJFF(this.LIZ.get());
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[ABR] get network confidence:");
                        sb2.append(lastPredictConfidence2);
                        TTVideoEngineLog.d(strLJFF, StringBuilderCache.release(sb2));
                    }
                    return lastPredictConfidence2;
                }
                return -1.0f;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final Map<String, IBufferInfo> getAudioBufferInfo() {
                IVideoModel iVideoModel2;
                List<VideoInfo> videoInfoList;
                HashMap map = new HashMap();
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl != null && (iVideoModel2 = tTVideoEngineImpl.u7) != null && (videoInfoList = iVideoModel2.getVideoInfoList()) != null && videoInfoList.size() != 0) {
                    for (VideoInfo videoInfo : videoInfoList) {
                        if (videoInfo != null && videoInfo.getMediatype() == VideoRef.TYPE_AUDIO) {
                            ABRBufferInfo aBRBufferInfo = new ABRBufferInfo();
                            String valueStr = videoInfo.getValueStr(15);
                            aBRBufferInfo.setStreamId(valueStr);
                            aBRBufferInfo.setFileAvailSize(TTVideoEngine.getCacheFileSize(valueStr));
                            if (videoInfo.getBitrateFitterInfo() != null) {
                                aBRBufferInfo.setHeadSize(r0.LIZIZ);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("");
                            sb2.append(videoInfo.getValueInt(3));
                            map.put(StringBuilderCache.release(sb2), aBRBufferInfo);
                        }
                    }
                }
                return map;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final Map<String, IBufferInfo> getVideoBufferInfo() {
                IVideoModel iVideoModel2;
                List<VideoInfo> videoInfoList;
                HashMap map = new HashMap();
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl != null && (iVideoModel2 = tTVideoEngineImpl.u7) != null && (videoInfoList = iVideoModel2.getVideoInfoList()) != null && videoInfoList.size() != 0) {
                    for (VideoInfo videoInfo : videoInfoList) {
                        if (videoInfo != null && videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                            ABRBufferInfo aBRBufferInfo = new ABRBufferInfo();
                            String valueStr = videoInfo.getValueStr(15);
                            aBRBufferInfo.setStreamId(valueStr);
                            aBRBufferInfo.setFileAvailSize(TTVideoEngine.getCacheFileSize(valueStr));
                            if (videoInfo.getBitrateFitterInfo() != null) {
                                aBRBufferInfo.setHeadSize(r0.LIZIZ);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("");
                            sb2.append(videoInfo.getValueInt(3));
                            map.put(StringBuilderCache.release(sb2), aBRBufferInfo);
                        }
                    }
                }
                return map;
            }

            {
                this.LIZ = new WeakReference<>(this);
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final List<? extends ISegmentInfo> getSegmentInfoList(int i, int i2) {
                MediaPlayer mediaPlayer;
                Object objectOption;
                TTVideoEngineImpl tTVideoEngineImpl = this.LIZ.get();
                if (tTVideoEngineImpl == null || (mediaPlayer = tTVideoEngineImpl.e) == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                if (i != this.LIZIZ) {
                    this.LIZIZ = i;
                    mediaPlayer.setIntOption(522, i);
                }
                if (i2 != this.LIZJ) {
                    this.LIZJ = i2;
                    mediaPlayer.setIntOption(523, i2);
                }
                if ((mediaPlayer instanceof MediaPlayerWrapper) && (objectOption = ((MediaPlayerWrapper) mediaPlayer).getObjectOption(521)) != null) {
                    for (Object obj : (Object[]) objectOption) {
                        arrayList.add(new C0H4K(obj));
                    }
                }
                return arrayList;
            }

            @Override // com.bytedance.vcloud.abrmodule.IPlayStateSupplier
            public final float getAverageDownloadSpeed(int i, int i2, boolean z2) {
                DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
                if (defaultSpeedPredictor != null) {
                    return defaultSpeedPredictor.getAverageDownloadSpeed(i, i2, z2);
                }
                return -1.0f;
            }
        });
        defaultABRModule.setIntOptionForKey(34, LIZIZ(334, this.Rc));
        defaultABRModule.setIntOptionForKey(35, LIZIZ(335, this.Sc));
        defaultABRModule.setIntOptionForKey(6, this.Tc);
        defaultABRModule.setIntOptionForKey(7, this.Uc);
        defaultABRModule.setLongOptionForKey(26, this.uc);
        DefaultSpeedPredictor defaultSpeedPredictor = C2178741A8n.LJ;
        float f = 0.0f;
        if (defaultSpeedPredictor != null) {
            Map<String, String> downloadSpeed = defaultSpeedPredictor.getDownloadSpeed(VideoRef.TYPE_VIDEO);
            if (downloadSpeed != null && downloadSpeed.get("download_speed") != null) {
                f = Float.parseFloat(downloadSpeed.get("download_speed"));
            }
            predictSpeed = C2178741A8n.LJ.getPredictSpeed(0);
            lastPredictConfidence = C2178741A8n.LJ.getLastPredictConfidence();
            averageDownloadSpeed2 = C2178741A8n.LJ.getAverageDownloadSpeed(VideoRef.TYPE_VIDEO, 1, true);
            averageDownloadSpeed = C2178741A8n.LJ.getAverageDownloadSpeed(VideoRef.TYPE_VIDEO, this.zc, false);
        } else {
            averageDownloadSpeed = 0.0f;
            averageDownloadSpeed2 = 0.0f;
            predictSpeed = 0.0f;
            lastPredictConfidence = 0.0f;
        }
        defaultABRModule.setFloatOptionForKey(25, f);
        defaultABRModule.setFloatOptionForKey(23, predictSpeed);
        defaultABRModule.setFloatOptionForKey(24, lastPredictConfidence);
        defaultABRModule.setFloatOptionForKey(27, averageDownloadSpeed2);
        defaultABRModule.setFloatOptionForKey(28, averageDownloadSpeed);
        defaultABRModule.setIntOptionForKey(21, C445690HSy.LJFF().LIZ);
        LLLFF(defaultABRModule, iVideoModel);
        return defaultABRModule;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLL(com.ss.ttvideoengine.utils.Error r9) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LJLL(com.ss.ttvideoengine.utils.Error):void");
    }

    @Override // X.AbstractC468780IJt
    public final void LJIIJJI(MediaPlayer mediaPlayer) {
        MediaPlayer mediaPlayer2;
        boolean z;
        VideoSurface videoSurface;
        if (this.o3.LJIJJLI || (mediaPlayer2 = this.e) == null) {
            return;
        }
        TTVideoEngineLog.i(LJ(), "receive onPrepared");
        int intOption = mediaPlayer2.getIntOption(141, -1);
        int intOption2 = mediaPlayer2.getIntOption(44, -1);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPrepared mediaFormat ");
            sb.append(intOption2);
            sb.append(", videoCodecID ");
            sb.append(intOption);
            TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
        }
        int iLIZIZ = 0;
        if (!PlayerSettingCenter.getErrorCntResetOpt()) {
            this.v2 = 0;
        }
        this.x2 = null;
        this.o3.LJII = mediaPlayer.getDuration();
        this.f1605J = true;
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJJJL();
            C2378381Hwn c2378381Hwn2 = this.z7;
            int i = this.o3.LJII;
            c2378381Hwn2.LJJIJIIJIL = i;
            c2378381Hwn2.LJI.LJJIIZ = i;
        }
        getVideoWidth();
        getVideoHeight();
        if (this.Sd.LIZIZ()) {
            this.Sd.LJII(405, 0, 0, null);
        } else {
            this.k7.onPrepared(this.Ig);
        }
        LJJLL("onPrepared");
        if (LIZIZ(681, this.Bf ? 1 : 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        int intOption3 = mediaPlayer2.getIntOption(1746, 0);
        int intOption4 = mediaPlayer2.getIntOption(49039, 0);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mPausedBeforePrepared:");
            sb2.append(this.H);
            sb2.append(", mShouldPlay:");
            sb2.append(this.o3.LJIJJ);
            sb2.append(", mIsStartPlayAutomatically:");
            sb2.append(this.g1);
            sb2.append(", mIsPreDecodeAutoPause:");
            sb2.append(this.H8);
            sb2.append(", skip start:");
            sb2.append(z);
            sb2.append(", isOsPlayer:");
            sb2.append(isPlayerType(2));
            sb2.append(", enablePlayInterfaceRefactor:");
            sb2.append(intOption3);
            sb2.append(", smartFlowKeyValue:");
            sb2.append(intOption4);
            TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
        }
        if (intOption3 != 0) {
            if (this.o3.LJIJJ && !this.H && this.g1) {
                mediaPlayer.start();
            } else if (this.I) {
                mediaPlayer.pause();
            }
        } else if (!z && ((!this.H && this.o3.LJIJJ) || (!isPlayerType(2) && !this.g1 && this.H8))) {
            mediaPlayer.start();
        } else if (this.I && intOption4 == 3) {
            mediaPlayer.pause();
        }
        if (this.X7 && !this.o3.LJIJJ) {
            mediaPlayer.start();
            mediaPlayer.pause();
            LLILLIZIL(2);
        }
        if (!TextUtils.isEmpty(this.Yd) && this.X7 && this.ne > 0) {
            mediaPlayer2.setIntOption(618, this.f14123me);
            mediaPlayer2.setStringOption(617, this.Yd);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ3 = LJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sub option: ");
                sb3.append(this.f14123me);
                sb3.append(" url:");
                sb3.append(this.Yd);
                TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb3));
            }
        }
        if (this.o != null && isPlayerType(2)) {
            mediaPlayer.setPlaybackParams(this.o);
            this.z7.LJLJJI(this.o);
        }
        int intOption5 = mediaPlayer.getIntOption(62, -100);
        int intOption6 = mediaPlayer.getIntOption(61, -100);
        if (intOption5 == 0) {
            this.z7.LJJZZI(12, 1);
        } else {
            this.z7.LJJZZI(12, 0);
        }
        if (intOption6 == 0) {
            this.z7.LJJZZI(13, 1);
        } else {
            this.z7.LJJZZI(13, 0);
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ4 = LJ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("videoEnabled:");
            sb4.append(intOption5);
            sb4.append(",audioEnabled:");
            sb4.append(intOption6);
            TTVideoEngineLog.i(strLJ4, StringBuilderCache.release(sb4));
        }
        if (intOption5 == 0 && this.K6 == 1 && (videoSurface = this.m9) != null) {
            this.K6 = 0;
            videoSurface.setIntOption(34, 0);
        }
        long longOption = mediaPlayer2.getLongOption(524, -1L);
        long longOption2 = mediaPlayer2.getLongOption(525, -1L);
        this.z7.LJLIIL(98, longOption);
        this.z7.LJLIIL(99, longOption2);
        if (LIZIZ(656, this.He ? 1 : 0) == 1 && !this.Ge) {
            this.Sd.LIZJ(24);
            this.Ge = true;
        }
        if (mediaPlayer.isOSPlayer() && this.v1 == 1 && !this.o3.LJIILJJIL) {
            TTVideoEngineLog.i(LJ(), "OSPlayer in radioMode enter renderStart");
            LJZ();
        }
        if (PlayerSettingCenter.getCcv2()) {
            iLIZIZ = this.y2.LIZIZ(42082, 0);
        } else {
            C435030Guw c435030Guw = this.Lg;
            if (c435030Guw != null) {
                iLIZIZ = c435030Guw.LIZIZ(42082, 0);
            }
        }
        if (this.A7 != null && !this.dh && iLIZIZ > 0 && gh.get() > 0) {
            this.dh = true;
            this.A7.LJII();
            C0IO8 c0io8 = this.A7;
            C0IO8.LJI(c0io8.LIZIZ, new ARunnableS150S0200000_11(c0io8, this.fh, 24));
            TTVideoEngineLog.i(LJ(), "HeadsetMonitor addStateChangedListener");
        }
    }

    public final int LJJIJIL(int i) {
        int iLIZIZ;
        long j;
        VideoInfo videoInfo;
        C2378241HwZ c2378241HwZ;
        MediaPlayer mediaPlayer = this.e;
        try {
            if (i != 0) {
                if (i != 4) {
                    if (i != 58) {
                        if (i != 59) {
                            if (i != 83) {
                                if (i != 84) {
                                    if (i != 301) {
                                        if (i != 302) {
                                            if (i != 424) {
                                                if (i != 425) {
                                                    if (i != 700) {
                                                        if (i != 701) {
                                                            if (i != 1417) {
                                                                if (i != 1418) {
                                                                    switch (i) {
                                                                        case 4:
                                                                            break;
                                                                        case 26:
                                                                            return this.h8;
                                                                        case 29:
                                                                        case 494:
                                                                            return this.rc;
                                                                        case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                                                            return this.u4 ? 1 : 0;
                                                                        case 52:
                                                                            if (this.X7) {
                                                                                return this.V;
                                                                            }
                                                                            return LJLI();
                                                                        case 88:
                                                                            C2378381Hwn c2378381Hwn = this.z7;
                                                                            if (c2378381Hwn != null) {
                                                                                return c2378381Hwn.LJJIIJZLJL();
                                                                            }
                                                                            break;
                                                                        case BalanceExecutionNormalLow.ID /* 160 */:
                                                                            return this.W8;
                                                                        case 199:
                                                                            return this.j9;
                                                                        case 313:
                                                                            return this.qa ? 1 : 0;
                                                                        case 343:
                                                                            if (mediaPlayer != null) {
                                                                                return mediaPlayer.getIntOption(643, 0);
                                                                            }
                                                                            break;
                                                                        case 371:
                                                                            if (mediaPlayer != null) {
                                                                                return mediaPlayer.getIntOption(540, -1);
                                                                            }
                                                                            break;
                                                                        case 499:
                                                                            return this.fe;
                                                                        case 512:
                                                                            return this.ie;
                                                                        case 525:
                                                                            return this.Mc;
                                                                        case 530:
                                                                            return this.ya;
                                                                        case 533:
                                                                            return this.f14123me;
                                                                        case 596:
                                                                            return this.r6;
                                                                        case 650:
                                                                            return this.Z9;
                                                                        case 655:
                                                                            if (mediaPlayer != null) {
                                                                                return mediaPlayer.getIntOption(541, 0);
                                                                            }
                                                                            break;
                                                                        case 660:
                                                                            int i2 = this.Le;
                                                                            if (i2 >= 0) {
                                                                                VideoSurface videoSurface = this.m9;
                                                                                if (videoSurface == null) {
                                                                                    if (this.o3.LJIIJJI) {
                                                                                        return -7893;
                                                                                    }
                                                                                    return -7897;
                                                                                }
                                                                                if (videoSurface.getIntOption(10) != 1) {
                                                                                    TextureRenderManager textureRenderManager = this.l9;
                                                                                    if (textureRenderManager != null && textureRenderManager.isSRRenderAvaiable(0)) {
                                                                                        return -7894;
                                                                                    }
                                                                                    return -7889;
                                                                                }
                                                                                if (this.m9.getIntOption(6) != 1) {
                                                                                    return -7899;
                                                                                }
                                                                                return 0;
                                                                            }
                                                                            return i2;
                                                                        case 667:
                                                                            IVideoModel iVideoModel = this.u7;
                                                                            if (iVideoModel != null && (videoInfo = iVideoModel.getVideoInfo(this.I7, 0, (Map<Integer, String>) null)) != null) {
                                                                                return videoInfo.getValueInt(41);
                                                                            }
                                                                            return 0;
                                                                        case 950:
                                                                            j = this.Oe;
                                                                            break;
                                                                        case 1071:
                                                                            if (this.m9 == null) {
                                                                                if (mediaPlayer != null) {
                                                                                    return mediaPlayer.getIntOption(139, -1);
                                                                                }
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                            break;
                                                                        case 1403:
                                                                            C2378381Hwn c2378381Hwn2 = this.z7;
                                                                            if (c2378381Hwn2 != null && (c2378241HwZ = c2378381Hwn2.LJI) != null) {
                                                                                return c2378241HwZ.LJJIJL;
                                                                            }
                                                                            break;
                                                                        case 1405:
                                                                            return this.q;
                                                                        default:
                                                                            switch (i) {
                                                                                case 40:
                                                                                    C2378381Hwn c2378381Hwn3 = this.z7;
                                                                                    if (c2378381Hwn3 != null) {
                                                                                        return c2378381Hwn3.LJJJJI;
                                                                                    }
                                                                                    break;
                                                                                case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                                                                                    C2378381Hwn c2378381Hwn4 = this.z7;
                                                                                    if (c2378381Hwn4 != null) {
                                                                                        j = c2378381Hwn4.LJJJJIZL;
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                                                                    if (mediaPlayer != null) {
                                                                                        return mediaPlayer.getIntOption(153, -1);
                                                                                    }
                                                                                    break;
                                                                                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                                                                                    C0IKE c0ike = this.o3;
                                                                                    if (c0ike.LJI < 0 && mediaPlayer != null) {
                                                                                        c0ike.LJI = mediaPlayer.getIntOption(157, -1);
                                                                                    }
                                                                                    return this.o3.LJI;
                                                                                case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                                                                                    if (this.C1 < 0 && mediaPlayer != null) {
                                                                                        this.C1 = mediaPlayer.getIntOption(158, -1);
                                                                                    }
                                                                                    return this.C1;
                                                                                case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                                                                                    if (this.H1 < 0 && mediaPlayer != null) {
                                                                                        this.H1 = mediaPlayer.getIntOption(141, -1);
                                                                                    }
                                                                                    return this.H1;
                                                                                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                                                                                    if (this.L1 < 0 && mediaPlayer != null) {
                                                                                        this.L1 = mediaPlayer.getIntOption(140, -1);
                                                                                    }
                                                                                    return this.L1;
                                                                                default:
                                                                                    switch (i) {
                                                                                        case 256:
                                                                                            if (mediaPlayer != null) {
                                                                                                return mediaPlayer.getIntOption(989, 0);
                                                                                            }
                                                                                            break;
                                                                                        case 257:
                                                                                            return this.p;
                                                                                        case 258:
                                                                                            return this.r;
                                                                                        default:
                                                                                            return super.getIntOption(i);
                                                                                    }
                                                                            }
                                                                    }
                                                                } else {
                                                                    return this.le;
                                                                }
                                                            } else {
                                                                return this.ee;
                                                            }
                                                        } else if (mediaPlayer != null) {
                                                            return mediaPlayer.getIntOption(569, -1);
                                                        }
                                                    } else if (mediaPlayer != null) {
                                                        return mediaPlayer.getIntOption(961, -1);
                                                    }
                                                } else {
                                                    return this.ua;
                                                }
                                            } else {
                                                return this.ta;
                                            }
                                        } else {
                                            return this.d5;
                                        }
                                    } else {
                                        return this.c5;
                                    }
                                } else {
                                    C0IKN c0ikn = this.L0;
                                    if (c0ikn != null) {
                                        iLIZIZ = c0ikn.LIZJ.LIZIZ();
                                        j = iLIZIZ;
                                    }
                                }
                            } else {
                                C0IKN c0ikn2 = this.L0;
                                if (c0ikn2 != null) {
                                    iLIZIZ = c0ikn2.LIZIZ.LIZIZ();
                                    j = iLIZIZ;
                                }
                            }
                            return (int) j;
                        }
                        if (this.te == -1 && mediaPlayer != null) {
                            this.te = mediaPlayer.getIntOption(402, -1);
                        }
                        return this.te;
                    }
                    if (this.ue == -1 && mediaPlayer != null) {
                        this.ue = mediaPlayer.getIntOption(403, -1);
                    }
                    return this.ue;
                }
                return this.J4;
            }
            if (mediaPlayer != null) {
                return mediaPlayer.getIntOption(24, -1);
            }
            return -1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv", "dog3", "java/lang/Throwable", ProfileManager.VERSION);
            TTVideoEngineLog.d(th);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJLJ(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LJLJLJ(java.lang.String):void");
    }

    public final void LJLLL(boolean z) throws Throwable {
        String str;
        String str2;
        String str3;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_play, mState:");
            sb.append(this.o3.LIZIZ);
            sb.append(", byPlay:");
            sb.append(z);
            sb.append(", this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.o3.LJIIJJI = true;
        this.H = false;
        if (z && !this.d7) {
            C2181731AKa c2181731AKa = new C2181731AKa(this.Ig, C2178741A8n.LIZLLL, C2178741A8n.LJ);
            this.p4 = c2181731AKa;
            int i = DataLoaderHelper.LJJLIL;
            DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
            dataLoaderHelper.LJJIFFI.LIZJ(0);
            try {
                dataLoaderHelper.LIZIZ = c2181731AKa;
                dataLoaderHelper.LJJIFFI.LJFF(0);
                this.d7 = true;
                this.z7.LJJZZI(17, TTVideoEngine.sTestSpeedSampleInterval);
                this.z7.LJJZZI(18, TTVideoEngine.sIsReportTestSpeedInfo);
                this.z7.LJJZZI(19, TTVideoEngine.sReportSpeedInfoMaxWindowSize);
                this.z7.LJI.LJJLIIJ = TTVideoEngine.sNetSpeedAbrPredictType;
            } catch (Throwable th) {
                dataLoaderHelper.LJJIFFI.LJFF(0);
                throw th;
            }
        }
        if (this.na == null) {
            C0IK4 c0ik4 = new C0IK4(this, TTHelper.LJIIJJI());
            QmiHandler.setName2(c0ik4, "TTVideoEngineImpl__initUsingHandle_mHandler");
            this.na = c0ik4;
        }
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            if (z) {
                c2378381Hwn.LJLIIIL(64);
                if (this.F7 < 0) {
                    this.F7 = SystemClock.elapsedRealtime();
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String strLJ2 = LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("mPlayStartTime:");
                        sb2.append(this.F7);
                        sb2.append(", curT:");
                        sb2.append(System.currentTimeMillis());
                        TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
                    }
                }
                LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
                C469520IMp.LIZJ(-4, this.p8, !this.g1);
            } else {
                c2378381Hwn.LJJZZI(31, 1);
                this.z7.LJLIIIL(65);
                LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache2 = C469520IMp.LIZ;
                C469520IMp.LIZJ(-3, this.p8, !this.g1);
            }
            C2378381Hwn c2378381Hwn2 = this.z7;
            C469520IMp.LIZ(this.p8);
            c2378381Hwn2.getClass();
            this.z7.LJJJJJL(z);
        }
        int i2 = this.o3.LIZIZ;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 6) {
                            C0ILR c0ilr = this.Hb;
                            if (c0ilr.LIZJ) {
                                str3 = c0ilr.LIZIZ;
                            } else {
                                str3 = c0ilr.LIZ;
                            }
                            LJLLLL(str3, this.f7);
                            return;
                        }
                        return;
                    }
                } else {
                    if (LJIJJLI()) {
                        if (!this.z && !this.u && this.M8 == null && this.P8 == null) {
                            if (this.q8) {
                                System.currentTimeMillis();
                                this.r8.getClass();
                                this.r8.getClass();
                                LJLJI(null);
                                this.r8.getClass();
                                LLIIJI(null, this.f7);
                                return;
                            }
                            if (this.y8) {
                                LJLJI(this.e7);
                                LLIIJI(this.z8.playURL, this.f7);
                                return;
                            }
                            LJLJI(this.e7);
                            Map<String, C0ILN> map = this.S7;
                            if (map != null) {
                                C0ILN c0iln = (C0ILN) ((HashMap) map).get(this.Hb.LIZ);
                                if (c0iln != null) {
                                    c0iln.LIZIZ = "FromCache";
                                    ((HashMap) this.S7).put(this.Hb.LIZ, c0iln);
                                    LLILLJJLI();
                                }
                            }
                            C0ILR c0ilr2 = this.Hb;
                            if (c0ilr2.LIZJ) {
                                str2 = c0ilr2.LIZIZ;
                            } else {
                                str2 = c0ilr2.LIZ;
                            }
                            LJLLLL(str2, this.f7);
                            return;
                        }
                        LJLJI(this.e7);
                        if (this.z) {
                            str = this.A;
                        } else {
                            str = this.v;
                        }
                        LLIIJI(str, this.f7);
                        return;
                    }
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        String strLJ3 = LJ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("_replayOrResume state:");
                        sb3.append(this.n);
                        sb3.append(", playtime:");
                        sb3.append(this.f1606O);
                        TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb3));
                    }
                    if (this.o3.LJIILL || (this.n == 0 && this.f1606O == 0)) {
                        LLFZ();
                        LLFII();
                        LJLJI(this.e7);
                        Map<String, String> map2 = this.f7;
                        MediaPlayer mediaPlayer = this.e;
                        if (map2 != null && mediaPlayer != null) {
                            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map2;
                            concurrentHashMap.put("X-Tt-Traceid", this.Qd);
                            StringBuilder sb4 = new StringBuilder();
                            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                                sb4.append((String) entry.getKey());
                                sb4.append(": ");
                                sb4.append((String) entry.getValue());
                                sb4.append("\r\n");
                            }
                            this.e.setStringOption(20, sb4.toString());
                        }
                        C0IKN c0ikn = this.L0;
                        if (c0ikn != null) {
                            c0ikn.LIZ();
                        }
                    }
                    LLF();
                    return;
                }
            } else if (this.u7 == null) {
                if (!this.V8) {
                    LJLLLLLL();
                    return;
                }
                return;
            } else {
                if (this.q8 && this.r8 != null) {
                    LJLJI(null);
                } else {
                    LJLJI(this.e7);
                }
                LJLLILLLL(this.u7);
                return;
            }
        }
        LJLLLLLL();
    }

    @Override // X.InterfaceC2178721A8l
    public final void setEffect(Bundle bundle) {
        int i;
        TTVideoEngineLog.d(LJ(), "setEffect:" + bundle.toString() + " TextureSurface:" + this.m9);
        if (bundle.getInt("action") == 21 && bundle.getInt("effect_type") == 5) {
            int i2 = bundle.getInt("srAlgType");
            String string = bundle.getString("kernelBinPath");
            String string2 = bundle.getString("oclModleName");
            String string3 = bundle.getString("dspModleName");
            int i3 = bundle.getInt("sr_backend");
            int i4 = bundle.getInt("scale_type");
            int i5 = bundle.getInt("pool_size");
            String string4 = bundle.getString("programCacheDir");
            int i6 = bundle.getInt("use_bmf_component");
            String string5 = bundle.getString("lib_path");
            int i7 = bundle.getInt("bmf_direct_invoke");
            Bundle bundle2 = bundle.getBundle("init_config_bundle");
            Bundle bundle3 = bundle.getBundle("pro_config_bun");
            int i8 = bundle.getInt("disable_reinit_effect_when_textarget_change");
            this.u9 = this.v9;
            this.v9 = i2;
            this.w9 = string;
            this.x9 = string2;
            this.y9 = string3;
            this.z9 = i3;
            this.A9 = i4;
            this.B9 = i5;
            this.C9 = string4;
            this.D9 = i6;
            this.M9 = string5;
            this.E9 = i7;
            this.F9 = bundle2;
            this.G9 = bundle3;
            this.H9 = i8;
            C2378381Hwn c2378381Hwn = this.z7;
            if (c2378381Hwn != null) {
                C0IMW c0imw = c2378381Hwn.LJLLLLLL;
                c0imw.LIZ = i2;
                c0imw.LJ = i4;
                c2378381Hwn.LJLLLLLL.LIZIZ = EngineGlobalConfig.getInstance().getEnableBmf();
                C2378381Hwn c2378381Hwn2 = this.z7;
                Bundle bundle4 = this.F9;
                Bundle bundle5 = this.G9;
                C0IMW c0imw2 = c2378381Hwn2.LJLLLLLL;
                c0imw2.getClass();
                if (bundle4 != null) {
                    i = 0;
                    c0imw2.LJI = bundle4.getInt("bmf_sr_init_model_source", 0);
                } else {
                    i = 0;
                }
                if (bundle5 != null) {
                    c0imw2.LJFF = bundle5.getInt("sharp_level", i);
                }
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[SRLog]sr init config = ");
                sb.append(this.v9);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(this.w9);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(this.x9);
                sb.append(", ");
                sb.append(this.y9);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
        } else if (bundle.getInt("effect_type") == 1) {
            bundle.putBoolean("HasFirstFrameShown", this.o3.LJIILJJIL);
            this.t9.LIZLLL(bundle, this.m9);
            C2378381Hwn c2378381Hwn3 = this.z7;
            if (c2378381Hwn3 != null) {
                c2378381Hwn3.LJZL.LIZLLL = EngineGlobalConfig.getInstance().getEnableBmf();
                C469170ILg c469170ILg = this.z7.LJZL;
                c469170ILg.getClass();
                c469170ILg.LIZJ = bundle.getInt("alg_type", Integer.MIN_VALUE);
            }
        } else if (bundle.getInt("effect_type") == 8) {
            this.I9 = true;
            VideoSurface videoSurface = this.m9;
            if (videoSurface != null) {
                videoSurface.setEffect(bundle);
            } else {
                ((LinkedList) this.ca).offer(bundle);
            }
        } else if (bundle.getInt("effect_type") == 47201) {
            String strLIZ = C469800INr.LIZ(bundle);
            if (!TextUtils.isEmpty(strLIZ)) {
                this.da.put(47201, strLIZ);
            } else {
                TTVideoEngineLog.e(LJ(), "setEffect failed:" + bundle);
            }
        } else {
            if (bundle.getInt("effect_type") == 22) {
                this.J9 = true;
            }
            if (bundle.getInt("effect_type") == 28) {
                if (bundle.getInt("action") == 21) {
                    if (this.U4 == 1) {
                        bundle.putInt("use_effect", 0);
                    } else {
                        bundle.putInt("use_effect", 1);
                    }
                    int i9 = this.V4;
                    if (i9 > 0) {
                        bundle.putInt("aes_boost_fade_in_threshold", i9);
                    }
                }
                this.T4 = true;
            }
            VideoSurface videoSurface2 = this.m9;
            if (videoSurface2 != null) {
                videoSurface2.setEffect(bundle);
            } else {
                ((LinkedList) this.ca).offer(bundle);
            }
        }
        this.z7.LJJLIIJ(bundle);
        try {
            if (bundle.containsKey("effect_type")) {
                ((CopyOnWriteArraySet) this.Hg).add(Integer.valueOf(bundle.getInt("effect_type")));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "seef", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LLJLLL(Error error) throws Throwable {
        boolean z;
        String str;
        String stringOption;
        boolean z2;
        boolean z3;
        IVideoModel iVideoModel;
        String str2;
        Integer num;
        String str3;
        String str4;
        IVideoModel iVideoModel2;
        C0INU c0inu;
        this.d9 = false;
        LLILIL();
        if (this.G) {
            this.o3.LIZIZ = 0;
            return;
        }
        int i = this.i5;
        int iLJLI = LJLI();
        if (!this.P) {
            int i2 = this.c8;
            if (i2 != 0) {
                this.V = i2;
                this.c8 = 0;
            } else if (isInHousePlayer() || (!isInHousePlayer() && this.f1605J && !this.X7)) {
                int i3 = this.o3.LJII;
                if (i3 > 0 && iLJLI - i3 > -1000) {
                    this.V = 0;
                } else {
                    this.V = iLJLI;
                }
            }
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null && (mediaPlayer.isOSPlayer() || this.e.getPlayerType() == 3 || this.e.getPlayerType() == 4 || this.e.getPlayerType() == 5)) {
            z = true;
        } else {
            z = false;
        }
        if (!isInHousePlayer() && LIZIZ(34, this.i8) == 2) {
            z = false;
        }
        MediaPlayer mediaPlayer2 = this.e;
        if (mediaPlayer2 != null && (mediaPlayer2.getPlayerType() == 0 || this.e.getPlayerType() == 2)) {
            this.e.release();
            if (!PlayerSettingCenter.getCcv2OnceConfigOnlyReleaseWhenEngineRelease()) {
                this.y2.LIZLLL();
            }
            this.e = null;
            this.g1 = true;
        }
        this.v2++;
        this.R++;
        this.o3.LIZIZ = 4;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoEngine failed:");
            sb.append(error.toString());
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (error.domain.equals("kTTVideoErrorDomainIntertrustDRM") && (c0inu = this.Ee) != null) {
            c0inu.LJI();
        }
        int i4 = error.code;
        if (i4 == -9939) {
            LJLL(error);
            return;
        }
        if (i4 == -9987) {
            TTVideoEngineLog.e(LJ(), "can't decrypt video");
            LJLL(error);
            return;
        }
        if (i4 == -9988) {
            TTVideoEngineLog.e(LJ(), "decode encryptionkey error, not need to retry");
            LJLL(error);
            return;
        }
        if (i4 == -499973 && PlayerSettingCenter.getNullKeyRetryOpt()) {
            TTVideoEngineLog.e(LJ(), "encryptionkey is null error, not need to retry");
            LJLL(error);
            return;
        }
        if (error.code == -9990) {
            TTVideoEngineLog.e(LJ(), "invalid request, no need to retry");
            LJLL(error);
            return;
        }
        if (this.v2 >= 3) {
            TTVideoEngineLog.e(LJ(), "videoEngine retry failed");
            LJLL(error);
            return;
        }
        if (this.R >= LIZIZ(28, this.u1)) {
            TTVideoEngineLog.e(LJ(), "videoEngine retry failed:reach maxAccumulatedErrorCount");
            LJLL(error);
            return;
        }
        int i5 = error.code;
        if (i5 == -9966) {
            TTVideoEngineLog.e(LJ(), "invalid url");
            LJLL(error);
            return;
        }
        if (i5 == -499897) {
            if (this.u) {
                TTVideoEngineLog.e(LJ(), "directUrl 403");
                this.z7.LJJZZI(142, 1);
                LJLL(error);
                return;
            } else {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ2 = LJ();
                    Locale locale = Locale.getDefault();
                    int i6 = DataLoaderHelper.LJJLIL;
                    TTVideoEngineLog.e(strLJ2, String.format(locale, "-499897 happen, enable MDL:%d, MDL running:%d, mdlFallbackApiRetry option:%d", Integer.valueOf(LIZIZ(BalanceExecutionNormalLow.ID, this.W8)), Integer.valueOf(C0IQ1.LIZ.LJJJJZ() ? 1 : 0), Integer.valueOf(this.Mb)));
                }
                this.z7.LJJZZI(142, 2);
            }
        }
        C0ILR c0ilr = this.Hb;
        if (c0ilr.LIZJ) {
            str = c0ilr.LIZIZ;
        } else {
            str = c0ilr.LIZ;
        }
        if ((error.domain.equals("kTTVideoErrorDomainVideoOSPlayer") || error.equals("kTTVideoErrorDomainVideoExoPlayer") || error.code == -499975) && !TextUtils.isEmpty(str) && str.startsWith("mdl")) {
            if (this.u && this.v.startsWith("mdl")) {
                int i7 = DataLoaderHelper.LJJLIL;
                DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
                dataLoaderHelper.LJJLIIIJLJLI(1004, -1);
                this.v = dataLoaderHelper.LJIIIZ(this.v);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ3 = LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mdl failed: mIsDirectURL: ");
                    sb2.append(this.u);
                    sb2.append(", mDirectUrlSrc: ");
                    sb2.append(this.w);
                    TTVideoEngineLog.i(strLJ3, StringBuilderCache.release(sb2));
                }
            } else if (!TextUtils.isEmpty(str) && str.startsWith("mdl")) {
                int i8 = DataLoaderHelper.LJJLIL;
                DataLoaderHelper dataLoaderHelper2 = C0IQ1.LIZ;
                dataLoaderHelper2.LJJLIIIJLJLI(1004, -1);
                String strLJIIIZ = dataLoaderHelper2.LJIIIZ(str);
                C0ILR c0ilr2 = this.Hb;
                c0ilr2.LIZ = strLJIIIZ;
                c0ilr2.LIZJ = false;
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ4 = LJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("mdl failed: urlInfo: ");
                    sb3.append(str);
                    TTVideoEngineLog.i(strLJ4, StringBuilderCache.release(sb3));
                }
            } else if (error.domain.equals("kTTVideoErrorDomainVideoOSPlayer") || error.domain.equals("kTTVideoErrorDomainVideoExoPlayer")) {
                int i9 = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJLIIIJLJLI(1004, -1);
            }
        }
        this.P = true;
        if (error.domain.equals("kTTVideoErrorDomainVideoOwnPlayer")) {
            this.Q = true;
        }
        int retryStrategy = error.getRetryStrategy();
        if (this.H2 > 0) {
            stringOption = this.C2.getStringOption(1000);
        } else {
            stringOption = this.s4;
        }
        if (this.H2 > 0) {
            if (this.C2.getIntOption(17) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = this.t4;
        }
        if (this.H2 > 0) {
            if (this.C2.getIntOption(33) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = this.u4;
        }
        if ((stringOption.equals("bytevc1") || stringOption.equals("bytevc2") || z2 || z3 || this.r4) && z) {
            if (this.H2 > 0) {
                this.C2.setStringOption(1000, "h264");
            } else {
                this.s4 = "h264";
            }
            this.t4 = false;
            this.C2.setIntOption(17, 0);
            this.u4 = false;
            this.C2.setIntOption(33, 0);
            this.oa = false;
            this.C2.setIntOption(312, 0);
            this.pa = false;
            this.yf = "h264";
            retryStrategy = 1;
        }
        switch (error.code) {
            case -1094995529:
            case -499985:
            case -499978:
            case -499977:
                if (LIZIZ(603, this.Tb) > 0) {
                    Iterator it = ((ArrayList) this.Zd).iterator();
                    while (it.hasNext()) {
                        String str5 = (String) it.next();
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            String strLJ5 = LJ();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("clear mdl cache by filekey: ");
                            sb4.append(str5);
                            TTVideoEngineLog.i(strLJ5, StringBuilderCache.release(sb4));
                        }
                        TTVideoEngine.forceRemoveCacheFile(str5);
                    }
                    break;
                }
                break;
            case -499972:
            case -499970:
                if (LIZIZ(427, this.ra ? 1 : 0) != 1) {
                    LJLL(error);
                    return;
                }
                this.z7.LJJLJLI(error.code);
                int iLIZIZ = LIZIZ(424, this.ta);
                int iLIZIZ2 = LIZIZ(425, this.ua);
                TTVideoEngine.setDNSType(iLIZIZ, iLIZIZ2);
                TTVideoEngine.removeCacheFile(this.u7);
                int i10 = DataLoaderHelper.LJJLIL;
                DataLoaderHelper dataLoaderHelper3 = C0IQ1.LIZ;
                dataLoaderHelper3.LJJIJL();
                dataLoaderHelper3.LJJLIIIJLJLI(90, iLIZIZ);
                dataLoaderHelper3.LJJLIIIJLJLI(91, iLIZIZ2);
                if (this.sa == 0 && !z && (iVideoModel = this.u7) != null && iVideoModel.getVideoRefBool(106)) {
                    this.sa++;
                    this.pa = true;
                    retryStrategy = 2;
                    break;
                } else {
                    this.sa = 0;
                    LJLL(error);
                    return;
                }
        }
        int i11 = error.code;
        if (i11 == -499699 || i11 == -499698) {
            if (LIZIZ(37, this.l8 ? 1 : 0) != 1) {
                LJLL(error);
                return;
            } else {
                this.i8 = 0;
                this.C2.setIntOption(34, 0);
                retryStrategy = 3;
            }
        }
        if (this.v2 == 2) {
            if (this.i5 == 2 && !TextUtils.isEmpty(this.j5)) {
                this.i5 = 1;
            }
            retryStrategy = 1;
        }
        if (this.z || this.u || ((z3 && this.Og) || ((iVideoModel2 = this.u7) != null && iVideoModel2.getVideoRefBool(253)))) {
            retryStrategy = 3;
        }
        if (this.y8) {
            this.y8 = false;
            retryStrategy = 1;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ6 = LJ();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("retry strategy:");
            sb5.append(retryStrategy);
            TTVideoEngineLog.i(strLJ6, StringBuilderCache.release(sb5));
        }
        if (i != this.i5 && TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ7 = LJ();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("APIVersion rollback from PLAY_API_VERSION_");
            sb6.append(i);
            sb6.append(" to PLAY_API_VERSION_");
            sb6.append(this.i5);
            sb6.append(" errorCount:");
            sb6.append(this.v2);
            TTVideoEngineLog.i(strLJ7, StringBuilderCache.release(sb6));
        }
        String str6 = this.Hb.LIZ;
        if (!TextUtils.isEmpty(str6) && str6.startsWith("mem://bash")) {
            String.format("mem://bash/url_index:%d", ((HashMap) this.R7).get(this.I7));
        }
        if (retryStrategy == 3 && !this.z && error.code == -2139062143) {
            str2 = null;
            this.e = null;
        } else {
            str2 = null;
        }
        if (this.q8) {
            if (this.u7 != null) {
                retryStrategy = 2;
            } else {
                VideoInfoFetcher videoInfoFetcher = this.C7;
                if (videoInfoFetcher != null) {
                    videoInfoFetcher.cancel();
                }
                retryStrategy = 1;
            }
            this.q8 = false;
        }
        if (retryStrategy != 0) {
            this.z7.LJJIZ(error, retryStrategy, i);
            if (retryStrategy == 1) {
                if (this.Sd.LIZIZ()) {
                    this.Sd.LJIIIIZZ(413, 0, 0, error, this.W7);
                } else {
                    this.k7.onVideoURLRouteFailed(error, this.W7);
                }
            }
        }
        if (retryStrategy != 0) {
            if (retryStrategy != 1) {
                if (retryStrategy != 2) {
                    if (retryStrategy != 3) {
                        if (retryStrategy == 12 && !this.xf.LIZ()) {
                            LJLL(error);
                            return;
                        }
                        return;
                    }
                    MediaPlayer mediaPlayer3 = this.e;
                    if (mediaPlayer3 != null && mediaPlayer3.getPlayerType() == 1 && LIZIZ(1130, this.zg) == 1) {
                        this.e.setIntOption(1349, 1);
                    }
                    if (!this.z) {
                        if (this.u) {
                            str3 = this.v;
                        } else {
                            if (!this.q8) {
                                if (this.y8) {
                                    str2 = this.z8.playURL;
                                } else {
                                    C0ILR c0ilr3 = this.Hb;
                                    if (c0ilr3.LIZJ) {
                                        str4 = c0ilr3.LIZIZ;
                                    } else {
                                        str4 = c0ilr3.LIZ;
                                    }
                                    LJLLLL(str4, this.f7);
                                    return;
                                }
                            } else {
                                this.r8.getClass();
                            }
                            LLIIJI(str2, this.f7);
                            return;
                        }
                    } else {
                        str3 = this.A;
                    }
                    LLIIJI(str3, this.f7);
                    return;
                }
                MediaPlayer mediaPlayer4 = this.e;
                if (mediaPlayer4 != null && mediaPlayer4.getPlayerType() == 1 && LIZIZ(1130, this.zg) == 1) {
                    this.e.setIntOption(1349, 1);
                }
                Map<Resolution, Integer> map = this.R7;
                if (map == null || (num = (Integer) ((HashMap) map).get(this.I7)) == null) {
                    return;
                }
                ((HashMap) this.R7).put(this.I7, Integer.valueOf(num.intValue() + 1));
                LJLLILLLL(this.u7);
                return;
            }
            String str7 = this.w7;
            if (str7 != null && "dash".equals(TTHelper.LJIIL(str7)) && (-9993 == error.code || !isInHousePlayer())) {
                this.w7 = TTHelper.LJIJI(this.w7, "format_type", "mp4");
            }
            if (this.w7 != null && (-9993 == error.code || !isInHousePlayer())) {
                this.w7 = TTHelper.LJIJI(this.w7, "codec_type", "0");
            }
            MediaPlayer mediaPlayer5 = this.e;
            if (mediaPlayer5 != null && mediaPlayer5.getPlayerType() == 1 && LIZIZ(1130, this.zg) == 1) {
                this.e.setIntOption(1349, 1);
            }
            LJJZ();
            return;
        }
        LJLL(error);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCustomHeaderSync(String str, String str2) {
        LJJJJZ(str, str2);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCacheInfoLists(String[] strArr, long[] jArr) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJLIIIJJI(strArr, jArr);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCustomInfo(IVideoEventLogger.VideoEventCustomInfo videoEventCustomInfo, Object obj) {
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJLIIIIJ(videoEventCustomInfo, obj);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoader(String[] strArr, String str) throws Throwable {
        setDirectUrlUseDataLoader(strArr, str, this.e7);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setExpectedParams(Resolution resolution, Map<Integer, String> map) {
        this.J7 = resolution;
        this.fa = map;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setLoggerIntOption(int i, int i2) {
        this.z7.LJJZZI(i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setLoggerLongOption(int i, long j) {
        this.z7.LJLIIL(i, j);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setQcomVpp(boolean z, int i) {
        this.O5 = z ? 1 : 0;
        this.P5 = i;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurfaceSync(Surface surface, long j) {
        setSurfaceSync(surface, j, false);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoader(String str, String str2) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setDirectUrlUseDataLoader(str, str2, this.e7);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDisplayMode(View view, int i) {
        TTVideoEngineLog.d(LJ(), "setDisplayMode TOB only");
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayDoubleConfig(int i, double d) {
        C0IOV.LIZ.LJIIIZ().setPlayDoubleConfig(this.Qd, i, d);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayIntConfig(int i, int i2) {
        C0IOV.LIZ.LJIIIZ().setPlayIntConfig(this.Qd, i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public final boolean clearSurface(Surface surface, boolean z) {
        try {
            return TextureRenderManager.getManager().clearSurface(surface, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "clesur", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void configFloatOptionToStrategy(int i, float f) {
        IPlayStrategyRef iPlayStrategyRef;
        WeakReference<IPlayStrategyRef> weakReference = this.C3;
        if (weakReference == null || (iPlayStrategyRef = weakReference.get()) == null) {
            return;
        }
        iPlayStrategyRef.configFloatOptionToStrategy(i, f);
    }

    @Override // X.InterfaceC2178721A8l
    public final void configIntOptionToStrategy(int i, int i2) {
        IPlayStrategyRef iPlayStrategyRef;
        WeakReference<IPlayStrategyRef> weakReference = this.C3;
        if (weakReference == null || (iPlayStrategyRef = weakReference.get()) == null) {
            return;
        }
        iPlayStrategyRef.configIntOptionToStrategy(i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public final void configJsonOptionToStrategy(int i, JSONObject jSONObject) {
        IPlayStrategyRef iPlayStrategyRef;
        WeakReference<IPlayStrategyRef> weakReference = this.C3;
        if (weakReference == null || (iPlayStrategyRef = weakReference.get()) == null) {
            return;
        }
        iPlayStrategyRef.configJsonOptionToStrategy(i, jSONObject);
    }

    @Override // X.InterfaceC2178721A8l
    public final void configStringOptionToStrategy(int i, String str) {
        IPlayStrategyRef iPlayStrategyRef;
        WeakReference<IPlayStrategyRef> weakReference = this.C3;
        if (weakReference == null || (iPlayStrategyRef = weakReference.get()) == null) {
            return;
        }
        iPlayStrategyRef.configStringOptionToStrategy(i, str);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setAsyncInit(boolean z, int i) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(50, z ? 1 : 0, i, null);
        } else {
            LJJJJLL(i, z);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setCustomHeader(String str, String str2) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJFF(57, 0, 0, str, str2);
        } else {
            LJJJJZ(str, str2);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setExtraSurface(Surface surface, int i) {
        synchronized (this.s7) {
            this.s7.offer(new Pair<>(surface, Integer.valueOf(i)));
            LLIFFJFJJ();
        }
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final void setIntOption(int i, int i2) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(101, i, i2, null);
        } else {
            LJJJLL(i, i2);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setLongOption(int i, long j) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(102, i, 0, Long.valueOf(j));
        } else {
            LJJJZ(i, j);
        }
    }

    @Override // X.AbstractC468780IJt, X.InterfaceC2178721A8l
    public final void setStringOption(int i, String str) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(108, i, 0, str);
        } else {
            LJJLIIIJJI(i, str);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setTestSpeedEnable(int i, C0IMG c0img) {
        this.m4 = i;
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZLLL(52, i);
            return;
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.setIntOption(79, i);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setTraitObject(int i, TraitObject traitObject) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(111, i, 0, traitObject);
            return;
        }
        this.i9.LIZ(i, traitObject);
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return;
        }
        ((MediaPlayerWrapper) mediaPlayer).setTraitObject(i, traitObject);
    }

    @Override // X.AbstractC468780IJt
    public final void LJIIL(int i, int i2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSARChanged = ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.Sd.LIZIZ()) {
            this.Sd.LJII(418, i, i2, null);
        } else {
            this.k7.onSARChanged(i, i2);
        }
    }

    public final void LLILII(int i, boolean z) {
        if (LIZIZ(602, this.se) > 0 && this.re != i && i >= 0) {
            this.re = i;
            C469420IMf c469420IMf = this.k7;
            if (z && c469420IMf != null) {
                if (this.Sd.LIZIZ()) {
                    this.Sd.LJII(425, i, 0, null);
                } else {
                    c469420IMf.onCurrentPlaybackTimeUpdate(this.Ig, i);
                }
            }
        }
    }

    public final void LLJJLIIIJLLLLLLLZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject != null && jSONObject2 != null) {
            Boolean bool = Boolean.FALSE;
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.has(next)) {
                    jSONObject.put(next, jSONObject2.get(next));
                    bool = Boolean.TRUE;
                }
            }
            if (bool.booleanValue()) {
                jSONObject.put("mark_flags", 8);
            }
        }
    }

    public final void LLJL(VideoEngineInfos videoEngineInfos, boolean z) {
        if (this.o7 == null) {
            return;
        }
        if (this.Sd.LIZIZ()) {
            if (z) {
                this.Sd.LJII(412, 0, 0, videoEngineInfos);
                return;
            } else {
                this.Sd.LJ(412, 0, 0, videoEngineInfos);
                return;
            }
        }
        this.o7.onVideoEngineInfos(videoEngineInfos);
    }

    @Override // X.InterfaceC2178721A8l
    public final void configParams(Resolution resolution, Map<Integer, String> map) throws Throwable {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("configParams res:");
            sb.append(resolution);
            sb.append(", params:");
            sb.append(map);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (resolution == null) {
            return;
        }
        LJJIJ(resolution, map);
    }

    @Override // X.InterfaceC2178721A8l
    public final void seekTo(int i, SeekCompletionListener seekCompletionListener) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seek to time:");
            sb.append(i);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.U = seekCompletionListener;
        if (this.e != null && this.o3.LJIIJJI) {
            LLILII(i, false);
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LIZLLL(7, i);
        } else {
            LLFFF(i, false);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setAutoRangeRead(int i, int i2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set auto range read = ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.ae = i;
        this.be = i2;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setBarrageMaskUrlUseDataLoader(String str, String str2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBarrageMaskUrl ");
            sb.append(str);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.Ud = str;
        this.Wd = str2;
        C0IOS.LJ(str, str2, this.bf);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setBufferThresholdControl(int i, int i2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBufferThresholdControl= ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (i > 0 && i2 > 0) {
            int i3 = DataLoaderHelper.LJJLIL;
            if (C0IQ1.LIZ.LJJJJ(1150) == 1) {
                i = 0;
                i2 = 0;
            }
            this.ce = i;
            this.de = i2;
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoaderByFilePath(String str, String str2) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LJFF(21, 0, 0, str, str2);
        } else {
            setDirectUrlUseDataLoaderByFilePath(new String[]{str}, str2);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setObjectOption(int i, Object obj) {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(109, i, 0, obj);
            return;
        }
        if (i != 441 || obj == null || !(obj instanceof AudioProcessor)) {
            return;
        }
        AudioProcessor audioProcessor = (AudioProcessor) obj;
        this.g9 = audioProcessor;
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer == null) {
            return;
        }
        ((MediaPlayerWrapper) mediaPlayer).setAudioProcessor(audioProcessor);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayAPIVersion(int i, String str) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPlayAPIVersion:");
            sb.append(i);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.i5 = i;
        this.j5 = str;
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJJJLI = i;
            c2378381Hwn.LJJJJLL = str;
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSrMaxTextureSize(int i, int i2) {
        this.K9 = i;
        this.L9 = i2;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]setSrMaxTextureSize:");
            sb.append(this.K9);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.L9);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LJJJJLL(int i, boolean z) {
        MediaPlayer mediaPlayer = this.Qb;
        if (mediaPlayer == null) {
            mediaPlayer = this.e;
        }
        this.V0 = z ? 1 : 0;
        if (this.u7 != null) {
            i = -1;
        }
        this.P0 = i;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAsyncInit enable:");
            sb.append(this.V0);
            sb.append(" codecid:");
            sb.append(this.P0);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (mediaPlayer != null && this.o3.LJFF == 1) {
            mediaPlayer.setIntOption(181, this.V0);
            mediaPlayer.setIntOption(182, this.P0);
            C2378381Hwn c2378381Hwn = this.z7;
            int i2 = this.V0;
            int i3 = this.P0;
            c2378381Hwn.LJIIL = i2;
            c2378381Hwn.LJJJIL = i3;
        }
    }

    public final void LJJJJZ(String str, String str2) {
        Map<String, String> map;
        if (!TextUtils.isEmpty(str) && (map = this.f7) != null) {
            StringBuilder sb = StringBuilderCache.get();
            int i = 0;
            sb.append(str.substring(0, 1).toUpperCase());
            sb.append(str.substring(1));
            ((ConcurrentHashMap) map).put(StringBuilderCache.release(sb), str2);
            if (TTVideoEngine.sDetectPrivateField) {
                C2378381Hwn c2378381Hwn = this.z7;
                Map<String, String> map2 = this.f7;
                if (c2378381Hwn.LIZIZ != null) {
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map2;
                    boolean zContainsKey = concurrentHashMap.containsKey("Cookie");
                    if (concurrentHashMap.containsKey("X-Tt-Token")) {
                        i = 2;
                    }
                    c2378381Hwn.LIZIZ.LLLILZ = (zContainsKey ? 1 : 0) + i;
                }
            }
        }
    }

    public final void LJJJJZI(String str, String[] strArr) {
        if (((!Arrays.equals(this.x, strArr)) && (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 1L) || this.M)) || this.Vg == 1) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set direct url:");
                sb.append(str);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            LJJIFFI();
            this.o3.LIZIZ = 0;
            this.A8 = true;
            this.C8 = true;
            this.B8 = true;
            this.G = false;
            this.V = 0;
            this.W7 = null;
        }
        this.M = true;
        this.o3.LJIIJJI = false;
        this.u = true;
        this.v = str;
        this.w = str;
        this.x = strArr;
        this.L8 = 0L;
        Resolution resolution = Resolution.Undefine;
        this.I7 = resolution;
        this.z7.LJJ(LLD(resolution), "");
        this.z7.LJLJLJ(1, "");
    }

    public final boolean LJLILLLLZI(VideoInfo videoInfo, IVideoModel iVideoModel) {
        if (videoInfo == null || iVideoModel == null || LIZIZ(450, this.d9 ? 1 : 0) > 0) {
            return false;
        }
        if (iVideoModel.getVideoRefLong(220) > 0 && C469860INx.LIZ() && System.currentTimeMillis() - (iVideoModel.getVideoRefLong(220) * 1000) > -30000) {
            return true;
        }
        if (videoInfo.getValueLong(30) <= 0 || !C469860INx.LIZ() || System.currentTimeMillis() - (videoInfo.getValueLong(30) * 1000) <= -30000) {
            return false;
        }
        return true;
    }

    public final void LLFFF(int i, boolean z) {
        int iLJLI;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_seekTo:");
            sb.append(i);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null && this.o3.LJIIJJI) {
            if (z) {
                iLJLI = this.V;
            } else {
                iLJLI = LJLI();
            }
            this.o3.LJIILIIL = true;
            this.T = SystemClock.currentThreadTimeMillis();
            this.V = i;
            LLLFFI(6, 1L);
            if (this.r6 != 0 && LLJJIJIL()) {
                if (mediaPlayer instanceof MediaPlayerWrapper) {
                    ((MediaPlayerWrapper) mediaPlayer).seekTo(i, this.r6);
                }
            } else {
                mediaPlayer.seekTo(i);
            }
            LLLFFI(1, i);
            VideoSurface videoSurface = this.m9;
            if (videoSurface != null) {
                videoSurface.setIntOption(33, 0);
            }
            this.z7.LJJJLZIJ(iLJLI, i, z);
            return;
        }
        LLFF(false);
    }

    public final void LLIIJI(String str, Map<String, String> map) throws Throwable {
        C0ILR c0ilr = this.Hb;
        c0ilr.LIZ = str;
        c0ilr.LIZJ = false;
        boolean zLIZIZ = C434510Gu6.LIZIZ(str);
        this.x4 = zLIZIZ;
        this.t4 = zLIZIZ;
        this.C2.setIntOption(17, zLIZIZ ? 1 : 0);
        if (!LLILLL(true) && !this.z) {
            if (TTHelper.LJIILL(str)) {
                LJLLLL(str, map);
                return;
            }
            if (str.indexOf("http") == 0) {
                ((HashMap) this.S7).put(this.Hb.LIZ, new C0ILN("", "", LIZIZ(18, this.Q8 ? 1 : 0), LIZIZ(403, this.ma ? 1 : 0), "single"));
                LLILLJJLI();
                LJLLI(str);
                return;
            }
            LJLLLL(str, map);
            return;
        }
        LJLLLL(str, map);
    }

    public final void LLJIJIL(int i, int i2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.i(LJ(), "[SRLog]doOpenSR open=" + i + " reason=" + i2 + " mTextureSurface=" + this.m9 + " mHasFirstFrameShown=" + this.o3.LJIILJJIL);
        }
        this.s9 = i;
        if (i == 0) {
            this.Le = i2;
        }
        VideoSurface videoSurface = this.m9;
        if (videoSurface != null) {
            try {
                if (1 == i) {
                    if (this.o3.LJIILJJIL) {
                        videoSurface.setSuperResolutionMode(i);
                        return;
                    }
                    return;
                }
                videoSurface.setSuperResolutionMode(i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "doopsr", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.i(LJ(), "[SRLog]doOpenSR catch exception e=" + e);
            }
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void openTextureSR(boolean z, boolean z2) {
        int i;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]openTextureSR =  sr = ");
            sb.append(z);
            sb.append(", open =");
            sb.append(z2);
            sb.append(" srStrategyMode=");
            sb.append(this.X9.LIZJ);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        C0IK0 c0ik0 = this.X9;
        if (c0ik0.LIZJ == 0) {
            return;
        }
        c0ik0.LIZJ = 1;
        this.P9 = z;
        this.s9 = z2 ? 1 : 0;
        if (z && z2) {
            i = 0;
        } else {
            i = -7890;
        }
        if (this.U9) {
            LLJIJIL(z2 ? 1 : 0, i);
        }
        C0IOV.LIZ.LJIIIZ().setPlayIntConfig(this.Qd, 50030, z2 ? 1 : 0);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectURL(String str, String str2) throws Throwable {
        if (PlayerSettingCenter.getForceMdlInEngine()) {
            int i = DataLoaderHelper.LJJLIL;
            if (C0IQ1.LIZ.LJJJJZ()) {
                String strLJIJ = TTHelper.LJIJ(str);
                setDirectUrlUseDataLoader(str, strLJIJ);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ = LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("engine hook to mdl in setDirectURL(url,cachePath). url:");
                    sb.append(str);
                    sb.append(", key:");
                    sb.append(strLJIJ);
                    TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LJFF(19, 0, 0, str, str2);
        } else {
            LJJJJZI(str, new String[]{str});
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayAuthToken(String str, int i) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d(LJ(), "setPlayAPIVersion:" + i);
        }
        this.i5 = i;
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            c2378381Hwn.LJJJJLI = i;
            c2378381Hwn.LJJJJLL = str;
        }
        String strLIZIZ = TTHelper.LIZIZ(str, null);
        if (!TextUtils.isEmpty(strLIZIZ)) {
            try {
                String strOptString = new JSONObject(strLIZIZ).optString("GetPlayInfoToken");
                this.j5 = strOptString;
                if (TextUtils.isEmpty(strOptString)) {
                    this.j5 = strLIZIZ;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "seplaut1tok", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.j5 = strLIZIZ;
            }
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurfaceHolder(SurfaceHolder surfaceHolder, boolean z) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceHolder = ");
            sb.append(surfaceHolder);
            sb.append(", this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (surfaceHolder == null) {
            this.Pa = System.currentTimeMillis();
        }
        if (PlayerSettingCenter.getOptimizeSetSurfaceApi()) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "Optimize Set Surface Api");
            }
            if (this.Sd.LIZ(false)) {
                LJJLIIIJJIZ(surfaceHolder, z, -1L);
                return;
            } else {
                LJJLIIIJJIZ(surfaceHolder, z, 0L);
                return;
            }
        }
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(55, z ? 1 : 0, 0, surfaceHolder);
        } else {
            LJJLIIIJJIZ(surfaceHolder, z, 0L);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setVolume(float f, float f2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVolume left:");
            sb.append(f);
            sb.append(" right:");
            sb.append(f2);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        this.f1607X = f;
        this.f1608Y = f2;
        if (this.Sd.LIZ(false)) {
            this.Sd.LJFF(9, 0, 0, Float.valueOf(f), Float.valueOf(f2));
        } else {
            LJIJJ(f, f2);
        }
    }

    public final void LJJIJ(Resolution resolution, Map<Integer, String> map) throws Throwable {
        int i;
        int intOption;
        Map<Integer, String> map2;
        Resolution resolution2 = Resolution.Auto;
        if (this.X9.LIZJ == 0 && this.o3.LJIILJJIL) {
            VideoSurface videoSurface = this.m9;
            if (videoSurface != null) {
                intOption = videoSurface.getIntOption(6);
            } else {
                intOption = 0;
            }
            if (this.I7 != resolution || ((map2 = this.ea) != null ? !map2.equals(map) : map != null) || 1 == intOption) {
                C0IK0 c0ik0 = this.X9;
                C0IK5 c0ik5 = new C0IK5();
                c0ik5.LJJ = Boolean.TRUE;
                c0ik0.LJIIJJI(c0ik5);
                this.s9 = 0;
                this.Le = -7879;
                LLJIJIL(0, -7879);
            }
        }
        if (LIZIZ(503, this.wc) == 0) {
            if (resolution == resolution2) {
                i = 1;
            } else {
                i = 0;
            }
            setIntOption(494, i);
        }
        if (resolution != resolution2) {
            C0IKE c0ike = this.o3;
            int i2 = c0ike.LIZIZ;
            if (i2 != 0 && i2 != 1 && !c0ike.LJIILL) {
                if (i2 == 3) {
                    if (this.Sd.LIZ(false)) {
                        this.Sd.LJFF(8, 0, 0, resolution, map);
                        return;
                    } else {
                        LLIILII(resolution, map);
                        return;
                    }
                }
                return;
            }
            this.K7 = resolution;
            this.I7 = resolution;
            this.ea = map;
            if (!TextUtils.isEmpty(this.v) || !TextUtils.isEmpty(this.A)) {
                return;
            }
            this.z7.LJJ(LLD(resolution), LLD(resolution));
        }
    }

    public final void LJJJZ(int i, long j) {
        if (C469250ILo.LIZ(i)) {
            ((ConcurrentHashMap) this.Lg.LIZIZ).put(Integer.valueOf(i), Long.valueOf(j));
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null) {
                mediaPlayer.setLongOption(i, j);
            }
        }
        if (i != 440) {
            if (i != 709) {
                if (i != 725) {
                    if (this.H2 > 0) {
                        this.G2.LIZJ(this.C2.setLongOption(i, j));
                    }
                } else {
                    C2378381Hwn c2378381Hwn = this.z7;
                    if (c2378381Hwn != null) {
                        c2378381Hwn.LLJL = j;
                    }
                }
            } else {
                this.Df = j;
                MediaPlayer mediaPlayer2 = this.e;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setLongOption(668, j);
                }
            }
        } else if (j > 0) {
            NativeAudioProcessor nativeAudioProcessor = new NativeAudioProcessor();
            this.g9 = nativeAudioProcessor;
            nativeAudioProcessor.setNativeWrapper(j);
            MediaPlayer mediaPlayer3 = this.e;
            if (mediaPlayer3 != null) {
                ((MediaPlayerWrapper) mediaPlayer3).setAudioProcessor(this.g9);
            }
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set long option key:");
            sb.append(i);
            sb.append(",value:");
            sb.append(j);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LLJLILLLLZIIL(String str, String str2) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        try {
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv", "gedas1plsig3str2", "org/json/JSONException", ProfileManager.VERSION);
        } finally {
            this.Fg.clear();
        }
        if (!this.Fg.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            for (DaspSignal daspSignal : this.Fg) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("value", daspSignal.getValue());
                jSONObject3.put("type", daspSignal.getType());
                jSONObject3.put("traceId", this.Qd);
                jSONObject2.put(daspSignal.getName(), jSONObject3);
            }
            jSONObject.put("dasp_signal_play", jSONObject2);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        if (!TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            C0IOV.LIZ.LJIIIZ().businessEvent(31224, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        try {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("traceId", str);
            jSONObject4.put("mediaId", str2);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.ttv", "gedas1asengpre2str2", "org/json/JSONException", ProfileManager.VERSION);
        }
        C0IOV.LIZ.LJIIIZ().businessEvent(31232, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
    }

    public final void LLLF(IABRModule iABRModule, IVideoModel iVideoModel) {
        List<VideoInfo> videoInfoList;
        long cacheFileSize;
        if (iVideoModel != null) {
            if ((this.tc == 0 && this.rc == 0) || (videoInfoList = iVideoModel.getVideoInfoList()) == null || videoInfoList.size() == 0) {
                return;
            }
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null) {
                    String valueStr = videoInfo.getValueStr(15);
                    if (LIZIZ(584, this.wd ? 1 : 0) == 1) {
                        cacheFileSize = TTVideoEngine.quickGetCacheFileSize(valueStr);
                    } else {
                        cacheFileSize = TTVideoEngine.getCacheFileSize(valueStr);
                    }
                    iABRModule.addBufferInfo(videoInfo.getMediatype(), valueStr, videoInfo.getValueInt(3), cacheFileSize, videoInfo.getValueInt(38));
                }
            }
            iABRModule.setIntOptionForKey(34, LIZIZ(334, this.Rc));
            iABRModule.setIntOptionForKey(35, LIZIZ(335, this.Sc));
            iABRModule.setIntOptionForKey(6, this.Tc);
            iABRModule.setIntOptionForKey(7, this.Uc);
            iABRModule.setStringOptionForKey(75, this.a);
            iABRModule.setStringOptionForKey(76, this.b);
            JSONObject jSONObjectLIZLLL = C0IN3.LIZ.LIZLLL("abr_params");
            if (jSONObjectLIZLLL == null) {
                return;
            }
            this.gc = (float) jSONObjectLIZLLL.optDouble("user_quality_sensitivity");
            this.hc = jSONObjectLIZLLL.optInt("user_enter_full_screen");
            iABRModule.setFloatOptionForKey(72, this.gc);
            iABRModule.setIntOptionForKey(73, this.hc);
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("standalong abr start up set mAbrUserQualitySensitivity=");
            sb.append(this.gc);
            sb.append(" mAbrUserEnterFullScreen=");
            sb.append(this.hc);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LLLFFI(int i, long j) {
        int i2;
        long longOption = j;
        if (LIZIZ(BalanceExecutionNormalLow.ID, this.W8) > 0) {
            if (TextUtils.isEmpty(this.Qd)) {
                TTVideoEngineLog.t(LJ(), "trace id null, not allow setplayinfo");
                return;
            }
            switch (i) {
                case 0:
                    i2 = 22;
                    break;
                case 1:
                    i2 = 23;
                    break;
                case 2:
                    i2 = 24;
                    break;
                case 3:
                    i2 = 25;
                    break;
                case 4:
                    i2 = 26;
                    break;
                case 5:
                    MediaPlayer mediaPlayer = this.e;
                    if (mediaPlayer == null) {
                        TTVideoEngineLog.t("MDL-SETPLAYINFO", "mediaplayer is null not allow set PLAY_INFO_CURRENT_BUFFER");
                        return;
                    }
                    if (longOption == -1) {
                        longOption = mediaPlayer.getLongOption(73, -1L);
                        long longOption2 = mediaPlayer.getLongOption(72, -1L);
                        if (longOption >= 0 && longOption2 >= 0) {
                            longOption = Math.min(longOption, longOption2);
                        } else if (longOption2 >= 0) {
                            longOption = longOption2;
                        }
                    }
                    i2 = 27;
                    break;
                    break;
                case 6:
                    i2 = 28;
                    break;
                default:
                    i2 = -1;
                    break;
            }
            if (this.Ja != 0 && LIZIZ(302, this.d5) != 1) {
                int i3 = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJLIIIJLLLLLLLZ(i2, longOption, this.Qd, this.e7);
            } else {
                int i4 = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJLIIJ(i2, longOption, this.e7);
            }
            if (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 8L)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set play info into mdl key:");
                sb.append(i2);
                sb.append("value:");
                sb.append(longOption);
                sb.append("traceid:");
                sb.append(this.Qd);
                TTVideoEngineLog.t("MDL-SETPLAYINFO", StringBuilderCache.release(sb));
            }
        }
    }

    public final void LLLIIL(int i, int i2) {
        C2378381Hwn c2378381Hwn;
        MediaPlayer mediaPlayer;
        C2378381Hwn c2378381Hwn2;
        int iLJJIIJZLJL;
        if (this.o3.LIZJ != i) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load state changed, prev:");
                sb.append(this.o3.LIZJ);
                sb.append(", current:");
                sb.append(i);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            if (i == 2) {
                C0IKE c0ike = this.o3;
                if (c0ike.LJIILJJIL && !c0ike.LJIILIIL && c0ike.LIZJ != 3) {
                    int iLJLI = LJLI();
                    this.f1610t = i2;
                    C2378381Hwn c2378381Hwn3 = this.z7;
                    if (c2378381Hwn3 != null) {
                        c2378381Hwn3.LJJJI(i2, iLJLI);
                        iLJJIIJZLJL = this.z7.LJJIIJZLJL();
                    } else {
                        iLJJIIJZLJL = -1;
                    }
                    if (i2 == 0) {
                        LLLFFI(3, iLJJIIJZLJL);
                    }
                    this.L8 = SystemClock.elapsedRealtime();
                }
                C0IKE c0ike2 = this.o3;
                if (c0ike2.LJIILJJIL && c0ike2.LJIILIIL && (c2378381Hwn2 = this.z7) != null) {
                    c2378381Hwn2.LJJZZI(155, i2 + 1);
                    this.z7.LJLIIIL(170);
                }
            } else if (i == 1) {
                C0IKE c0ike3 = this.o3;
                if (c0ike3.LJIILJJIL && c0ike3.LJIILIIL && (c2378381Hwn = this.z7) != null) {
                    c2378381Hwn.LJLIIIL(171);
                }
            }
            this.o3.LIZJ = i;
            if (this.Sd.LIZIZ()) {
                this.Sd.LJII(401, i, this.o3.LJIJJ ? 1 : 0, null);
            } else if (!this.o3.LJIJJ && i == 3) {
                return;
            } else {
                this.k7.onLoadStateChanged(this.Ig, i);
            }
            if (i == 2 && (mediaPlayer = this.e) != null) {
                long longOption = mediaPlayer.getLongOption(665, 0L);
                if (longOption > 0) {
                    HashMap map = new HashMap();
                    map.put("diff", Long.valueOf(longOption));
                    this.z7.LJJJJ(longOption);
                    if (this.Sd.LIZIZ()) {
                        this.Sd.LJII(420, 0, 0, map);
                    } else {
                        this.k7.onAVBadInterlaced(map);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoaderByFilePath(String[] strArr, String str) throws Throwable {
        if (strArr != null && strArr.length != 0 && !TextUtils.isEmpty(strArr[0])) {
            this.Ng = strArr[0];
            if (TextUtils.isEmpty(str)) {
                setDirectURL(strArr[0]);
                this.z7.LJJZZI(174, IVideoEventLogger.MdlInvalidCode.EmptyFilepath.ordinal());
                return;
            }
            if (LIZIZ(BalanceExecutionNormalLow.ID, this.W8) == 0) {
                setDirectURL(strArr[0]);
                this.z7.LJJZZI(174, IVideoEventLogger.MdlInvalidCode.OptionNotSet.ordinal());
                return;
            }
            LL();
            String strLJIIZILJ = TTHelper.LJIIZILJ(this.d, str);
            String strLJLJLLL = LJLJLLL(strLJIIZILJ, this.e7, LIZIZ(161, this.Z8), strArr, Resolution.Undefine, this.m8, null, str, null, 0L);
            if (!((ArrayList) this.Zd).contains(strLJIIZILJ)) {
                ((ArrayList) this.Zd).add(strLJIIZILJ);
            }
            if (TextUtils.isEmpty(strLJLJLLL)) {
                setDirectURL(strArr[0]);
                return;
            } else {
                setDirectURL(strLJLJLLL);
                return;
            }
        }
        TTVideoEngineLog.e(LJ(), "invalid urls list, it is empty");
    }

    public final void LJJLIIIJJI(int i, String str) {
        if (C469250ILo.LIZ(i)) {
            ((ConcurrentHashMap) this.Lg.LIZLLL).put(Integer.valueOf(i), str);
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null) {
                mediaPlayer.setStringOption(i, str);
            }
        }
        switch (i) {
            case 355:
                this.j6 = str;
                MediaPlayer mediaPlayer2 = this.e;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setStringOption(1158, str);
                    break;
                }
                break;
            case 360:
                this.k6 = str;
                break;
            case 361:
                this.l6 = str;
                break;
            case 362:
                this.m6 = str;
                break;
            case 531:
                this.v8 = str;
                break;
            case 532:
                this.s8 = str;
                break;
            case 538:
                this.Ec = str;
                break;
            case 539:
                this.Fc = str;
                break;
            case 540:
                this.Gc = str;
                break;
            case 545:
                this.Jc = str;
                break;
            case 546:
                this.t8 = str;
                break;
            case 547:
                this.u8 = str;
                break;
            case 549:
                this.w8 = str;
                break;
            case 659:
                this.Hc = str;
                break;
            case 662:
                this.va = str;
                break;
            case 715:
                this.z7.LJLL(113, str);
                break;
            case 957:
                if (!this.Ue.contains(str)) {
                    this.Ue.add(str);
                    break;
                }
                break;
            case 1000:
                ((HashSet) this.k4).add(Integer.valueOf(i));
                this.s4 = str;
                break;
            case 1410:
                this.P2 = str;
                break;
            case 1411:
                this.T2 = str;
                break;
            case 1412:
                this.V2 = str;
                break;
            case 4204:
                this.Tg = str;
                break;
            default:
                super.setStringOption(i, str);
                break;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set string option key:");
            sb.append(i);
            sb.append(" value:");
            sb.append(str);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LLLFF(IABRModule iABRModule, IVideoModel iVideoModel) {
        HashMap map;
        HashMap map2;
        List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
        if (videoInfoList != null && videoInfoList.size() != 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (VideoInfo videoInfo : videoInfoList) {
                if (videoInfo != null) {
                    if (videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                        ABRVideoStream aBRVideoStream = new ABRVideoStream();
                        String valueStr = videoInfo.getValueStr(15);
                        aBRVideoStream.setStreamId(valueStr);
                        aBRVideoStream.setBandWidth(videoInfo.getValueInt(3));
                        aBRVideoStream.setCodec(videoInfo.getValueStr(8));
                        aBRVideoStream.setRealBitrate(videoInfo.getValueInt(44));
                        int valueInt = videoInfo.getValueInt(1);
                        int valueInt2 = videoInfo.getValueInt(2);
                        aBRVideoStream.setWidth(valueInt);
                        aBRVideoStream.setHeight(valueInt2);
                        aBRVideoStream.setFrameRate(-1);
                        aBRVideoStream.setSegmentDuration(5000);
                        if (!TextUtils.isEmpty(valueStr)) {
                            arrayList.add(aBRVideoStream);
                        }
                        boolean zBooleanValue = this.X9.LJIIL(videoInfo, videoInfoList).booleanValue();
                        int iLIZIZ = C0IK0.LIZIZ(videoInfo);
                        aBRVideoStream.setSupportSR(zBooleanValue ? 1 : 0);
                        aBRVideoStream.setResolution(iLIZIZ);
                    } else {
                        ABRAudioStream aBRAudioStream = new ABRAudioStream();
                        String valueStr2 = videoInfo.getValueStr(15);
                        aBRAudioStream.setStreamId(valueStr2);
                        aBRAudioStream.setBandWidth(videoInfo.getValueInt(3));
                        aBRAudioStream.setCodec(videoInfo.getValueStr(8));
                        aBRAudioStream.setRealBitrate(videoInfo.getValueInt(44));
                        aBRAudioStream.setSampleRate(-1);
                        aBRAudioStream.setSegmentDuration(5000);
                        if (!TextUtils.isEmpty(valueStr2)) {
                            arrayList2.add(aBRAudioStream);
                        }
                    }
                }
            }
            iABRModule.setMediaInfo(arrayList, arrayList2);
            String strLIZJ = LIZJ(538, this.Ec);
            Resolution resolutionValueOf = Resolution.valueOf(LIZIZ(502, this.Ac));
            HashMap map3 = null;
            if (resolutionValueOf != null || !TextUtils.isEmpty(strLIZJ)) {
                if (!TextUtils.isEmpty(strLIZJ)) {
                    map = new HashMap();
                    map.put(32, strLIZJ);
                } else {
                    map = null;
                }
                if (iVideoModel.getVideoInfo(resolutionValueOf, (Map<Integer, String>) map, true) != null) {
                    iABRModule.setLongOptionForKey(2, r0.getValueInt(3));
                }
            }
            Resolution resolutionValueOf2 = Resolution.valueOf(LIZIZ(536, this.Bc));
            String strLIZJ2 = LIZJ(539, this.Fc);
            if (resolutionValueOf2 != null || !TextUtils.isEmpty(strLIZJ2)) {
                if (!TextUtils.isEmpty(strLIZJ2)) {
                    map2 = new HashMap();
                    map2.put(32, strLIZJ2);
                } else {
                    map2 = null;
                }
                if (iVideoModel.getVideoInfo(resolutionValueOf2, (Map<Integer, String>) map2, true) != null) {
                    iABRModule.setLongOptionForKey(12, r0.getValueInt(3));
                }
            }
            Resolution resolutionValueOf3 = Resolution.valueOf(LIZIZ(537, this.Cc));
            String strLIZJ3 = LIZJ(540, this.Gc);
            if (resolutionValueOf3 != null || !TextUtils.isEmpty(strLIZJ3)) {
                if (!TextUtils.isEmpty(strLIZJ3)) {
                    map3 = new HashMap();
                    map3.put(32, strLIZJ3);
                }
                if (iVideoModel.getVideoInfo(resolutionValueOf3, (Map<Integer, String>) map3, true) != null) {
                    iABRModule.setLongOptionForKey(13, r0.getValueInt(3));
                }
            }
            iABRModule.setIntOptionForKey(66, iVideoModel.getVideoRefInt(3));
            String videoRefStr = iVideoModel.getVideoRefStr(237);
            if (!TextUtils.isEmpty(videoRefStr)) {
                iABRModule.setStringOptionForKey(69, videoRefStr);
            }
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final ArrayList<HashMap<String, Object>> crosstalkHappen(ArrayList<TTVideoEngine> arrayList, SparseArray<C0IPE> sparseArray) {
        int size;
        int size2;
        int i;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList2 = new ArrayList();
        ArrayList<HashMap<String, Object>> arrayList3 = new ArrayList<>();
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        if (sparseArray != null) {
            size2 = sparseArray.size();
        } else {
            size2 = 0;
        }
        int i5 = size2 + size;
        AnonymousClass0274 crosstalkWhiteList = PlayerSettingCenter.getCrosstalkWhiteList();
        HashMap<String, Object> mapLIZLLL = CrosstalkSilenceDetectKt.LIZLLL(this);
        int iLJII = CrosstalkSilenceDetectKt.LJII(this);
        mapLIZLLL.put("silence_type", Integer.valueOf(iLJII));
        if (iLJII == 0) {
            i = 1;
        } else {
            i = 0;
        }
        arrayList3.add(mapLIZLLL);
        String strLLJILJILJ = LLJILJILJ(mapLIZLLL);
        if (!TextUtils.isEmpty(strLLJILJILJ)) {
            arrayList2.add(strLLJILJILJ);
        }
        StringBuilder sb = new StringBuilder();
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<TTVideoEngine> it = arrayList.iterator();
            while (it.hasNext()) {
                TTVideoEngine next = it.next();
                if (!next.equals(this.Ig)) {
                    HashMap<String, Object> mapLIZLLL2 = CrosstalkSilenceDetectKt.LIZLLL(next);
                    int iLJII2 = CrosstalkSilenceDetectKt.LJII(next);
                    mapLIZLLL2.put("silence_type", Integer.valueOf(iLJII2));
                    if (iLJII2 == 0) {
                        i++;
                        String subTag = next.getSubTag();
                        if (subTag != null && !subTag.isEmpty()) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                            sb.append(subTag);
                        }
                    }
                    arrayList3.add(mapLIZLLL2);
                    String strLLJILJILJ2 = LLJILJILJ(mapLIZLLL2);
                    if (!TextUtils.isEmpty(strLLJILJILJ2)) {
                        arrayList2.add(strLLJILJILJ2);
                    }
                }
            }
        }
        if (sparseArray != null) {
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                C0IPE c0ipe = sparseArray.get(sparseArray.keyAt(i6));
                if (c0ipe != null && !c0ipe.LIZ.equals("live")) {
                    HashMap<String, Object> mapLJ = CrosstalkSilenceDetectKt.LJ(c0ipe);
                    if (c0ipe.LJII) {
                        i4 = 1;
                    } else if (c0ipe.LJI == 0.0f) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    mapLJ.put("silence_type", Integer.valueOf(i4));
                    if (i4 == 0) {
                        i++;
                        String str = c0ipe.LIZJ;
                        if (str != null && !str.isEmpty()) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                            sb.append(str);
                        }
                    }
                    arrayList3.add(mapLJ);
                    String strLLJILJILJ3 = LLJILJILJ(mapLJ);
                    if (!TextUtils.isEmpty(strLLJILJILJ3)) {
                        arrayList2.add(strLLJILJILJ3);
                    }
                }
            }
        }
        if (crosstalkWhiteList != null && i5 == 2) {
            if (size == 2) {
                i3 = 1;
                if (CrosstalkSilenceDetectKt.LIZ(arrayList.get(0), arrayList.get(1))) {
                    i2 = 0;
                }
                if (size2 == 2 && CrosstalkSilenceDetectKt.LIZJ(sparseArray.get(sparseArray.keyAt(0)), sparseArray.get(sparseArray.keyAt(1)))) {
                    i2 = 0;
                }
            } else {
                i3 = 1;
            }
            i2 = i;
            if (size != i3 || size2 != i3) {
                if (size2 == 2) {
                    i2 = 0;
                }
            } else {
                if (CrosstalkSilenceDetectKt.LIZIZ(arrayList.get(0), sparseArray.get(sparseArray.keyAt(0)))) {
                    i2 = 0;
                }
            }
        } else {
            i2 = i;
        }
        if (arrayList2.size() >= 2) {
            this.z7.LJJI(new C470230IPi(arrayList2.size(), i, i2, arrayList2, sb.toString()));
        }
        return arrayList3;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setFloatOption(int i, float f) {
        if (C469250ILo.LIZ(i)) {
            ((ConcurrentHashMap) this.Lg.LIZJ).put(Integer.valueOf(i), Float.valueOf(f));
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null) {
                mediaPlayer.setFloatOption(i, f);
            }
        }
        if (i != 359) {
            if (i != 535) {
                if (i != 651) {
                    if (i != 722) {
                        if (i != 723) {
                            if (i != 762) {
                                if (i != 763) {
                                    switch (i) {
                                        case 325:
                                            this.R5 = f;
                                            break;
                                        case 326:
                                            this.S5 = f;
                                            break;
                                        case 327:
                                            this.T5 = f;
                                            break;
                                        case 328:
                                            this.U5 = f;
                                            break;
                                        default:
                                            boolean z = true;
                                            switch (i) {
                                                case 344:
                                                    this.X5 = f;
                                                    MediaPlayer mediaPlayer2 = this.e;
                                                    if (mediaPlayer2 != null) {
                                                        mediaPlayer2.setFloatOption(645, f);
                                                        break;
                                                    }
                                                    break;
                                                case 345:
                                                    this.B4 = true;
                                                    this.V5 = f;
                                                    MediaPlayer mediaPlayer3 = this.e;
                                                    if (mediaPlayer3 != null) {
                                                        mediaPlayer3.setFloatOption(644, f);
                                                        break;
                                                    }
                                                    break;
                                                case 346:
                                                    this.C4 = true;
                                                    this.W5 = f;
                                                    MediaPlayer mediaPlayer4 = this.e;
                                                    if (mediaPlayer4 != null) {
                                                        mediaPlayer4.setFloatOption(646, f);
                                                        break;
                                                    }
                                                    break;
                                                case 347:
                                                    if (f <= 0.0f) {
                                                        z = false;
                                                    }
                                                    this.D4 = z;
                                                    break;
                                                case 348:
                                                    this.Y5 = f;
                                                    break;
                                                case 349:
                                                    this.Z5 = f;
                                                    break;
                                                case 350:
                                                    this.b6 = f;
                                                    MediaPlayer mediaPlayer5 = this.e;
                                                    if (mediaPlayer5 != null) {
                                                        mediaPlayer5.setFloatOption(1153, f);
                                                        break;
                                                    }
                                                    break;
                                                case 351:
                                                    this.c6 = f;
                                                    MediaPlayer mediaPlayer6 = this.e;
                                                    if (mediaPlayer6 != null) {
                                                        mediaPlayer6.setFloatOption(1154, f);
                                                        break;
                                                    }
                                                    break;
                                                case 352:
                                                    this.d6 = f;
                                                    MediaPlayer mediaPlayer7 = this.e;
                                                    if (mediaPlayer7 != null) {
                                                        mediaPlayer7.setFloatOption(1155, f);
                                                        break;
                                                    }
                                                    break;
                                                case 353:
                                                    this.e6 = f;
                                                    MediaPlayer mediaPlayer8 = this.e;
                                                    if (mediaPlayer8 != null) {
                                                        mediaPlayer8.setFloatOption(1156, f);
                                                        break;
                                                    }
                                                    break;
                                                case 354:
                                                    this.f6 = f;
                                                    MediaPlayer mediaPlayer9 = this.e;
                                                    if (mediaPlayer9 != null) {
                                                        mediaPlayer9.setFloatOption(1157, f);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    switch (i) {
                                                        case 526:
                                                            break;
                                                        case 527:
                                                            this.Nc = f;
                                                            break;
                                                        case 528:
                                                            this.Oc = f;
                                                            break;
                                                        case 529:
                                                            this.Pc = f;
                                                            break;
                                                        default:
                                                            if (this.H2 > 0) {
                                                                this.G2.LIZJ(this.C2.LIZ(f, i));
                                                                break;
                                                            }
                                                            break;
                                                    }
                                            }
                                    }
                                } else {
                                    this.Xc = f;
                                    MediaPlayer mediaPlayer10 = this.e;
                                    if (mediaPlayer10 != null) {
                                        mediaPlayer10.setFloatOption(484, f);
                                    }
                                }
                            } else {
                                this.Wc = f;
                                MediaPlayer mediaPlayer11 = this.e;
                                if (mediaPlayer11 != null) {
                                    mediaPlayer11.setFloatOption(483, f);
                                }
                            }
                        } else {
                            C2378381Hwn c2378381Hwn = this.z7;
                            if (c2378381Hwn != null) {
                                c2378381Hwn.LLJJL = f;
                            }
                        }
                    } else {
                        C2378381Hwn c2378381Hwn2 = this.z7;
                        if (c2378381Hwn2 != null) {
                            c2378381Hwn2.LJLLLL(f);
                        }
                    }
                } else {
                    VideoSurface videoSurface = this.m9;
                    if (videoSurface != null) {
                        videoSurface.setFloatOption(4, f);
                    }
                }
            } else {
                this.z7.LJJLJ(20, f);
            }
        } else {
            this.C6 = f;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set float option key:");
            sb.append(i);
            sb.append(",value:");
            sb.append(f);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bf A[PHI: r1
      0x01bf: PHI (r1v12 int) = (r1v11 int), (r1v17 int) binds: [B:67:0x01bd, B:65:0x01b9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLI(java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LLI(java.lang.String, java.util.Map):void");
    }

    public final void LLIIJLIL(int i, boolean z) {
        int iLIZIZ;
        C0ILG c0ilg;
        C0IKN c0ikn;
        C0IKN c0ikn2;
        C0IKN c0ikn3;
        if (LIZIZ(982, this.Je ? 1 : 0) == 1 && (c0ikn3 = this.L0) != null) {
            c0ikn3.LJ();
        }
        LLL();
        MediaPlayer mediaPlayer = this.Qb;
        if (mediaPlayer == null) {
            mediaPlayer = this.e;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_stop, mState:");
            sb.append(this.o3.LIZIZ);
            sb.append(", this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        int i2 = this.o3.LIZIZ;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            this.G = true;
                            VideoInfoFetcher videoInfoFetcher = this.C7;
                            if (videoInfoFetcher != null) {
                                videoInfoFetcher.cancel();
                            }
                            C0H45 c0h45 = this.D7;
                            if (c0h45 != null) {
                                c0h45.LIZ();
                            }
                        }
                    } else {
                        this.G = true;
                    }
                } else {
                    this.G = true;
                    C0H45 c0h452 = this.D7;
                    if (c0h452 != null) {
                        c0h452.LIZ();
                    }
                }
            } else {
                this.G = true;
                VideoInfoFetcher videoInfoFetcher2 = this.C7;
                if (videoInfoFetcher2 != null) {
                    videoInfoFetcher2.cancel();
                }
            }
        } else {
            this.G = true;
        }
        LLILL();
        if (mediaPlayer != null && z && (mediaPlayer.getPlayerType() != 0 || (mediaPlayer.getPlayerType() == 0 && this.f1605J))) {
            if (!PlayerSettingCenter.getMediaPlayerNonCallWhileAsyncClose() && !this.H3) {
                mediaPlayer.stop();
            } else {
                TTVideoEngineLog.i(LJ(), "skip mediaPlayer.stop in _stop()");
            }
        }
        if (LIZIZ(982, this.Je ? 1 : 0) != 1 && (c0ikn2 = this.L0) != null) {
            c0ikn2.LJ();
        }
        VideoSurface videoSurface = this.m9;
        if (videoSurface != null) {
            videoSurface.setIntOption(33, 0);
        }
        C0INU c0inu = this.Ee;
        if (c0inu != null) {
            c0inu.LJI();
        }
        if (this.z7 != null) {
            if (mediaPlayer != null) {
                int currentPosition = mediaPlayer.getCurrentPosition();
                LLILII(currentPosition, false);
                C2378381Hwn c2378381Hwn = this.z7;
                C2378391Hwo c2378391Hwo = c2378381Hwn.LIZIZ;
                if (c2378391Hwo != null) {
                    c2378391Hwo.LJLIIIL = currentPosition;
                }
                if (this.o3.LIZIZ == 3) {
                    c2378381Hwn.LJJLJLI(mediaPlayer.getIntOption(204, -1));
                }
            }
            if (this.n != 0 && (c0ikn = this.L0) != null) {
                this.z7.LIZIZ.LLD = c0ikn.LIZJ();
                this.z7.LJJJJIZL(this.Sg, this.L0.LIZIZ());
            }
            this.z7.LJZL(i);
            LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
            String str = this.p8;
            boolean z2 = !this.g1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stopMethod ");
            sb2.append(i);
            sb2.append(" mState ");
            sb2.append(this.o3.LIZIZ);
            C469520IMp.LIZIZ(43, str, StringBuilderCache.release(sb2), z2);
        }
        LLLIILIL(0);
        C0IKE c0ike = this.o3;
        c0ike.LJIILJJIL = false;
        this.a8 = false;
        this.G7 = -1L;
        this.F7 = -1L;
        this.b8 = false;
        this.f1606O = 0L;
        this.r9 = false;
        this.p9 = false;
        this.o9 = false;
        c0ike.LJIILIIL = false;
        if (i != 6) {
            if (this.t7 != null) {
                SurfaceHolder surfaceHolderLLJILLL = LLJILLL();
                if (surfaceHolderLLJILLL != null) {
                    surfaceHolderLLJILLL.removeCallback(this.t7);
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ2 = LJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("remove surface callback:");
                    sb3.append(this.t7);
                    TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb3));
                }
                this.t7.a.clear();
                this.t7 = null;
            }
            this.Bf = false;
            this.C2.remove(681);
            LLILLIZIL(3);
            VideoSurface videoSurface2 = this.m9;
            if (videoSurface2 != null) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ3 = LJ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("_isEnableEffect:");
                    sb4.append(0);
                    sb4.append(",type:");
                    sb4.append(8);
                    TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb4));
                }
                Bundle bundle = new Bundle();
                bundle.putInt("action", 19);
                bundle.putInt("effect_type", 8);
                bundle.putInt("int_value", 0);
                videoSurface2.setEffect(bundle);
            }
            this.Y6 = 0;
            this.Z6 = 0;
            this.a7 = 0;
        }
        if (PlayerSettingCenter.getCcv2()) {
            iLIZIZ = this.y2.LIZIZ(42082, 0);
        } else {
            C435030Guw c435030Guw = this.Lg;
            if (c435030Guw != null) {
                iLIZIZ = c435030Guw.LIZIZ(42082, 0);
            } else {
                iLIZIZ = 0;
            }
        }
        C0IO8 c0io8 = this.A7;
        if (c0io8 != null && (c0ilg = this.fh) != null && this.dh && iLIZIZ > 0) {
            this.dh = false;
            C0IO8.LJI(c0io8.LIZIZ, new ARunnableS150S0200000_11(c0io8, c0ilg, 23));
            TTVideoEngineLog.i(LJ(), "HeadsetMonitor removeStateChangedListener");
        }
        if (PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
            LJL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIILII(com.ss.ttvideoengine.Resolution r12, java.util.Map<java.lang.Integer, java.lang.String> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LLIILII(com.ss.ttvideoengine.Resolution, java.util.Map):void");
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoader(String str, String str2, String str3) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setDirectUrlUseDataLoader(new String[]{str}, str2, str3);
    }

    public final void LJJLIIIJL(Surface surface, long j, boolean z) {
        C2378381Hwn c2378381Hwn;
        this.i = surface;
        if (surface != null && (c2378381Hwn = this.z7) != null && !this.o3.LJIILJJIL) {
            c2378381Hwn.LJLLI(C13Y0.LJ(surface));
        }
        if (this.Qb != null || this.e != null) {
            LLLI(this.i, j, z);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
        this.N8 = j;
        this.O8 = j2;
        if (this.Sd.LIZ(false)) {
            this.Sd.LJ(12, 0, 0, fileDescriptor);
            return;
        }
        LJJIFFI();
        this.M8 = fileDescriptor;
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn == null) {
            return;
        }
        c2378381Hwn.LJLJLJ(6, null);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoader(String[] strArr, String str, String str2) throws Throwable {
        if (this.Sd.LIZ(false)) {
            this.Sd.LJI(20, strArr, 0, str, 0, str2);
        } else {
            LJJJLIIL(str, 0L, strArr, str2);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setPlayerSurface(Surface surface, int i, int i2) {
        if (this.Sd.LIZ(false)) {
            if (i2 == 1) {
                this.Sd.LJIIJJI(LIZIZ(950, (int) this.Oe), surface, 56, i, 0);
                return;
            } else {
                this.Sd.LJ(56, i, 0, surface);
                return;
            }
        }
        LJJLIIIJ(surface, i, 0L, false);
    }

    @Override // X.AbstractC468780IJt
    public final boolean LJIIIZ(MediaPlayer mediaPlayer, int i, int i2) throws Throwable {
        C0IKN c0ikn = this.L0;
        if (c0ikn != null) {
            c0ikn.LJ();
        }
        LLLIILIL(3);
        LLLIIL(3, -1);
        if (this.o3.LIZIZ == 0) {
            TTVideoEngineLog.i(LJ(), "invalid state,return directly");
            return true;
        }
        String stringOption = mediaPlayer.getStringOption(5002);
        String domainForPlayer = Error.getDomainForPlayer(mediaPlayer);
        if (domainForPlayer.equals("kTTVideoErrorDomainVideoOwnPlayer") && this.Q) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("retrying, not handle error: ");
                sb.append(i);
                sb.append(", i1:");
                sb.append(i2);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            return true;
        }
        this.x2 = new Error(domainForPlayer, i, i2, stringOption);
        LLJLLL(this.x2);
        return true;
    }

    public final VideoInfo LLILZ(Resolution resolution, int i, Map<Integer, String> map) {
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null && iVideoModel.hasData()) {
            VideoInfo videoInfo = this.u7.getVideoInfo(resolution, i, map, true);
            if (videoInfo != null) {
                int videoRefInt = this.u7.getVideoRefInt(7);
                if (videoRefInt == VideoRef.TYPE_AUDIO && videoInfo.getMediatype() == VideoRef.TYPE_AUDIO) {
                    this.I7 = videoInfo.getResolution();
                    this.ha = videoInfo.getValueStr(32);
                } else if (videoRefInt == VideoRef.TYPE_VIDEO && videoInfo.getMediatype() == VideoRef.TYPE_VIDEO) {
                    this.I7 = videoInfo.getResolution();
                    this.ha = videoInfo.getValueStr(32);
                }
                this.z7.LJJLI(this.ha);
                this.z7.LJJ(LLD(this.I7), "");
            }
            return videoInfo;
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public final void setDirectUrlUseDataLoaderByFilePath(String[] strArr, String str, String str2) throws Throwable {
        if (strArr != null && strArr.length != 0 && !TextUtils.isEmpty(strArr[0])) {
            this.Ng = strArr[0];
            if (TextUtils.isEmpty(str2)) {
                setDirectUrlUseDataLoader(strArr, str);
                return;
            }
            LL();
            String strLJLJLLL = LJLJLLL(str, this.e7, LIZIZ(161, this.Z8), strArr, Resolution.Undefine, this.m8, null, str2, null, 0L);
            if (!((ArrayList) this.Zd).contains(str)) {
                ((ArrayList) this.Zd).add(str);
            }
            if (TextUtils.isEmpty(strLJLJLLL)) {
                setDirectURL(strArr[0]);
                return;
            } else {
                setDirectURL(strLJLJLLL);
                return;
            }
        }
        TTVideoEngineLog.e(LJ(), "invalid urls list, it is empty");
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSurfaceSync(Surface surface, long j, boolean z) {
        long j2 = j;
        if (j2 < 0) {
            j2 = 0;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceSync = ");
            sb.append(C13XX.LJIIIIZZ(surface));
            sb.append(",timeout:");
            sb.append(j2);
            sb.append(",fromSurfaceHolder:");
            sb.append(z);
            sb.append(",this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        LLIIIL(surface, j2, true, z);
    }

    public final void LJJLIIIJJIZ(SurfaceHolder surfaceHolder, boolean z, long j) {
        C0IKN c0ikn;
        if (z && (c0ikn = this.L0) != null) {
            c0ikn.LJ();
        }
        SurfaceHolder surfaceHolderLLJILLL = LLJILLL();
        C0IMT c0imt = this.t7;
        if (c0imt != null && surfaceHolderLLJILLL != null) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove callback:");
                sb.append(this.t7);
                sb.append(", surfaceholder:");
                sb.append(surfaceHolder);
                sb.append(", mSurface:");
                sb.append(C13Y0.LJ(this.i));
                sb.append(", getRealSurfaceHolder():");
                sb.append(LLJILLL());
                TTVideoEngineLog.d(strLJ, StringBuilderCache.release(sb));
            }
            c0imt.a.clear();
            surfaceHolderLLJILLL.removeCallback(c0imt);
            this.t7 = null;
        }
        if (this.k > 0) {
            this.l = null;
            if (surfaceHolder != null) {
                this.l = new WeakReference<>(surfaceHolder);
            }
        } else {
            this.j = surfaceHolder;
        }
        if (LIZIZ(951, this.f1609m) != 0) {
            MediaPlayer mediaPlayer = this.e;
            if (mediaPlayer != null) {
                this.z7.LJLLL("external");
                this.z7.LJLLILLLL();
                mediaPlayer.setDisplay(surfaceHolder);
                this.z7.LJLLJ();
                if (surfaceHolder != null) {
                    this.z7.LJLLI(surfaceHolder.toString());
                    return;
                }
                return;
            }
            return;
        }
        if (surfaceHolder == null) {
            LLLI(null, j, false);
            return;
        }
        Surface surface = surfaceHolder.getSurface();
        LLILZLL(surfaceHolder);
        LLLI(surface, j, true);
        if (surface != null) {
            C2378381Hwn c2378381Hwn = this.z7;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SurfaceHolderWithSurface@");
            sb2.append(C13Y0.LJ(surface));
            c2378381Hwn.LJLLI(StringBuilderCache.release(sb2));
        }
        LLLFZ();
    }

    @Override // X.AbstractC468780IJt
    public final void LJIILJJIL(MediaPlayer mediaPlayer, int i, int i2) {
        int i3;
        boolean z;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video size changed = ");
            sb.append(i);
            sb.append(", ");
            sb.append(i2);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        VideoSurface videoSurface = this.m9;
        if (videoSurface != null) {
            videoSurface.updateTexDimension(i, i2);
            if (this.O9 && !this.Q9 && !videoSurface.supportProcessResolution(i, i2)) {
                TTVideoEngineLog.i(LJ(), "VideoSurface resolution not support for sr");
                LLJIJIL(0, -7891);
            }
            if (mediaPlayer != null) {
                videoSurface.setIntOption(133, mediaPlayer.getIntOption(139, -1));
                videoSurface.setIntOption(169, mediaPlayer.getIntOption(1087, -1));
            }
        }
        int intOption = mediaPlayer.getIntOption(912, -1);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("colorTrc ");
            sb2.append(intOption);
            TTVideoEngineLog.d(strLJ2, StringBuilderCache.release(sb2));
        }
        if (intOption == 16) {
            i3 = 1;
        } else if (intOption == 18) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        VideoSurface videoSurface2 = this.m9;
        if (videoSurface2 != null) {
            videoSurface2.setIntOption(8, i3);
            if (C0ILX.LIZLLL > 8) {
                int intOption2 = mediaPlayer.getIntOption(1082, -1);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ3 = LJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("bitDepth:");
                    sb3.append(intOption2);
                    TTVideoEngineLog.d(strLJ3, StringBuilderCache.release(sb3));
                }
                videoSurface2.setIntOption(130, intOption2);
            }
            if (LIZIZ(652, this.ba) == 1) {
                if (i3 != 1 && i3 != 2) {
                    z = false;
                } else {
                    z = true;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("effect_type", 4);
                if (z) {
                    bundle.putInt("action", 21);
                    bundle.putInt("hdr_type", i3);
                    bundle.putInt("use_effect", 1);
                } else {
                    bundle.putInt("action", 19);
                    bundle.putInt("use_effect", 0);
                }
                videoSurface2.setEffect(bundle);
            }
        }
        this.z7.LJJZZI(90, i3);
        if (this.J9) {
            int i4 = i / 3;
            if (this.Sd.LIZIZ()) {
                this.Sd.LJII(402, i4, i2, null);
            } else {
                this.k7.onVideoSizeChanged(this.Ig, i4, i2);
            }
        } else if (this.Sd.LIZIZ()) {
            this.Sd.LJII(402, i, i2, null);
        } else {
            this.k7.onVideoSizeChanged(this.Ig, i, i2);
        }
        if (!this.X7 && this.S) {
            TTVideoEngineLog.d(LJ(), "changed video size set");
            this.S = false;
            C2378381Hwn c2378381Hwn = this.z7;
            c2378381Hwn.LJJIJL = i;
            c2378381Hwn.LJJIJLIJ = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJZZIII(java.lang.String r13, java.util.List r14, java.util.Map r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LJJZZIII(java.lang.String, java.util.List, java.util.Map):java.lang.String");
    }

    public final void LLLI(Surface surface, long j, boolean z) {
        MediaPlayer mediaPlayer = this.Qb;
        if (mediaPlayer == null) {
            mediaPlayer = this.e;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceHook, player:");
            sb.append(mediaPlayer);
            sb.append(", surface:");
            sb.append(C13Y0.LJ(surface));
            sb.append(", texturesurface:");
            sb.append(this.m9);
            sb.append(", fromSurfaceHolder:");
            sb.append(z);
            sb.append(", this:");
            sb.append(this);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (this.X6 > 0 && surface != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) nh;
            if (concurrentHashMap.get(surface) != null && ((Boolean) concurrentHashMap.get(surface)).booleanValue()) {
                TTVideoEngineLog.i(LJ(), "remain native render from surface hashmap");
                this.K4 = 5;
                MediaPlayer mediaPlayer2 = this.e;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setIntOption(56, 5);
                }
            }
        }
        if (mediaPlayer != null) {
            this.z7.LJLLL("external");
            this.z7.LJLLILLLL();
            if ((LIZIZ(661, this.n9) == 1 && LLJILLL() == null && !this.p9) || (LIZIZ(587, this.Nb ? 1 : 0) == 1 && LIZIZ(588, this.Ob ? 1 : 0) == 1)) {
                LJJLIIIJ(surface, 1, j, z);
            } else {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ2 = LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("set surface to player = ");
                    Object objLJ = this.m9;
                    if (objLJ == null) {
                        objLJ = C13Y0.LJ(surface);
                    }
                    sb2.append(objLJ);
                    sb2.append(", timeoutMs = ");
                    sb2.append(j);
                    TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
                }
                Surface surface2 = this.m9;
                if (surface2 == null) {
                    surface2 = surface;
                }
                LJJLIIIJ(surface2, 0, j, z);
                if (this.m9 != null && this.l9 != null) {
                    if (this.Q4 == 1) {
                        LJJII();
                    }
                    this.m9.updateRenderSurface(surface);
                    C2378391Hwo c2378391Hwo = this.z7.LIZIZ;
                    if (c2378391Hwo != null) {
                        c2378391Hwo.LLLLII = 1;
                    }
                }
            }
            if (this.X6 > 0 && surface != null) {
                this.wf = surface;
            }
            this.z7.LJLLJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x028e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJ(android.content.Context r10, int r11, java.util.Map r12) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.TTVideoEngineImpl.LLJJ(android.content.Context, int, java.util.Map):void");
    }

    public final void LJJLIIIJ(Surface surface, int i, long j, boolean z) {
        int i2;
        MediaPlayer mediaPlayer = this.Qb;
        if (mediaPlayer != null || (mediaPlayer = this.e) != null) {
            if (surface == null) {
                mediaPlayer.setSurfaceTimeOut(null, (int) j);
                return;
            }
            int i3 = 0;
            if (i == 1) {
                if (this.R4 == 1) {
                    mediaPlayer.setIntOption(4024, 0);
                }
                mediaPlayer.setIntOption(4027, z ? 1 : 0);
                mediaPlayer.setSurfaceTimeOut(surface, (int) j);
                C2378381Hwn c2378381Hwn = this.z7;
                String strLJ = C13Y0.LJ(surface);
                if (!TextUtils.isEmpty(c2378381Hwn.LJLJLJ)) {
                    return;
                }
                c2378381Hwn.LJLJLJ = strLJ;
                return;
            }
            if (this.R4 == 1) {
                if (this.m9 != null) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                mediaPlayer.setIntOption(4024, i2);
            }
            if (z && this.m9 == null) {
                i3 = 1;
            }
            mediaPlayer.setIntOption(4027, i3);
            Surface surface2 = this.m9;
            if (surface2 == null) {
                surface2 = surface;
            }
            mediaPlayer.setSurfaceTimeOut(surface2, (int) j);
            C2378381Hwn c2378381Hwn2 = this.z7;
            Object objLJ = this.m9;
            if (objLJ == null) {
                objLJ = C13Y0.LJ(surface);
            }
            String string = objLJ.toString();
            if (!TextUtils.isEmpty(c2378381Hwn2.LJLJLJ)) {
                return;
            }
            c2378381Hwn2.LJLJLJ = string;
        }
    }

    public final void LLIIIL(Surface surface, long j, boolean z, boolean z2) {
        if (surface == null) {
            this.Pa = System.currentTimeMillis();
        }
        if (PlayerSettingCenter.getOptimizeSetSurfaceApi()) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i(LJ(), "Optimize Set Surface Api");
            }
            if (this.Sd.LIZ(false)) {
                LJJLIIIJL(surface, j, z2);
                return;
            } else if (z) {
                LJJLIIIJL(surface, j, z2);
                return;
            } else {
                LJJLIIIJL(surface, 0L, z2);
                return;
            }
        }
        if (this.Sd.LIZ(false)) {
            if (this.Bg > 0) {
                C1C7B.LIZLLL(j, new ARunnableS7S0210000_11(this, surface, z2, 5));
                return;
            } else {
                if (this.Sd.LJIIJJI(j, surface, 54, 0, z2 ? 1 : 0) || surface == null) {
                    return;
                }
                this.Qa = 1;
                return;
            }
        }
        if (z) {
            C1C7B.LIZLLL(j, new ARunnableS7S0210000_11(this, surface, z2, 6));
        } else {
            LJJLIIIJL(surface, 0L, z2);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSRInitConfig(int i, String str, String str2, String str3) {
        this.u9 = this.v9;
        this.v9 = i;
        this.w9 = str;
        this.x9 = str2;
        this.y9 = str3;
        C2378381Hwn c2378381Hwn = this.z7;
        c2378381Hwn.LJLLLLLL.LIZ = i;
        c2378381Hwn.LJLLLLLL.LIZIZ = EngineGlobalConfig.getInstance().getEnableBmf();
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]sr init config = ");
            sb.append(this.v9);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.w9);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.x9);
            sb.append(", ");
            sb.append(this.y9);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final void LJJJLIIL(String str, long j, String[] strArr, String str2) throws Throwable {
        String strLJIJ = str;
        if (strArr != null && strArr.length != 0 && !TextUtils.isEmpty(strArr[0])) {
            if (PlayerSettingCenter.getForceMdlInEngineV2()) {
                int i = DataLoaderHelper.LJJLIL;
                if (C0IQ1.LIZ.LJJJJZ()) {
                    if (TextUtils.isEmpty(strLJIJ) && strArr.length == 1) {
                        strLJIJ = TTHelper.LJIJ(strArr[0]);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            String strLJ = LJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("engine hook to mdl in _doSetDirectUrlUseDataLoader. url:");
                            sb.append(strArr[0]);
                            sb.append(", key:");
                            sb.append(strLJIJ);
                            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
                        }
                    }
                    if (LIZIZ(BalanceExecutionNormalLow.ID, this.W8) == 0) {
                        setIntOption(BalanceExecutionNormalLow.ID, 1);
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            TTVideoEngineLog.i(LJ(), "engine hook to mdl in _doSetDirectUrlUseDataLoader. set enable dataloader to 1");
                        }
                    }
                }
            }
            this.Ng = strArr[0];
            if (TextUtils.isEmpty(strLJIJ)) {
                LJJJJZI(strArr[0], strArr);
                this.z7.LJJZZI(174, IVideoEventLogger.MdlInvalidCode.EmptyKey.ordinal());
            } else if (LIZIZ(BalanceExecutionNormalLow.ID, this.W8) == 0) {
                LJJJJZI(strArr[0], strArr);
                this.z7.LJJZZI(174, IVideoEventLogger.MdlInvalidCode.OptionNotSet.ordinal());
            } else {
                LL();
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ2 = LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setDirectUrlUseDataLoader key = ");
                    sb2.append(strLJIJ);
                    sb2.append(", videoId = ");
                    sb2.append(str2);
                    TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
                }
                String str3 = strLJIJ;
                String strLJLJLLL = LJLJLLL(strLJIJ, str2, LIZIZ(161, this.Z8), strArr, Resolution.Undefine, this.m8, null, null, null, j);
                if (!((ArrayList) this.Zd).contains(str3)) {
                    ((ArrayList) this.Zd).add(str3);
                }
                if (TextUtils.isEmpty(strLJLJLLL)) {
                    LJJJJZI(strArr[0], strArr);
                } else {
                    this.e7 = str2;
                    if (LIZIZ(606, this.Ab) == 1) {
                        for (String str4 : strArr) {
                            if (!URLUtil.isValidUrl(str4)) {
                            }
                        }
                        TTVideoEngineLog.e(LJ(), "invalid urls list, all url invalid");
                        LLJLLL(new Error("kTTVideoErrorDomainVideoOwnPlayer", -9966, "Direct url is invalid url."));
                        return;
                    }
                    LJJJJZI(strLJLJLLL, strArr);
                    C0IOS.LJFF(this.bf, str2, str3, strArr);
                }
                C2378381Hwn c2378381Hwn = this.z7;
                if (c2378381Hwn != null) {
                    c2378381Hwn.LJJIII = strLJLJLLL;
                }
            }
            this.e7 = str2;
            return;
        }
        TTVideoEngineLog.e(LJ(), "invalid urls list, it is empty");
    }

    /* JADX WARN: Type inference failed for: r0v49, types: [X.0ILG] */
    public TTVideoEngineImpl(Context context, int i, Map map, TTVideoEngine tTVideoEngine) {
        Resolution resolution = Resolution.Undefine;
        this.Ac = resolution.getIndex();
        Resolution resolution2 = Resolution.SuperHigh;
        this.Bc = resolution2.getIndex();
        this.Cc = resolution2.getIndex();
        this.Dc = 1;
        this.Ec = null;
        this.Fc = null;
        this.Gc = null;
        this.Hc = null;
        this.Ic = resolution.getIndex();
        this.Jc = null;
        this.Kc = 0;
        this.Mc = 0;
        this.Nc = 9.0f;
        this.Oc = 2.0f;
        this.Pc = 1.0f;
        this.Qc = 0;
        this.Rc = -1;
        this.Sc = -1;
        this.Tc = -1;
        this.Uc = -1;
        this.Vc = 0;
        this.Wc = 1.0f;
        this.Xc = 1.0f;
        this.Yc = 0;
        this.Zc = 0;
        this.ad = 0;
        this.bd = 0;
        this.cd = 0;
        this.dd = 0;
        this.ed = 0;
        this.fd = 0;
        this.gd = 0;
        this.hd = 0;
        this.id = 0;
        this.jd = 0;
        this.kd = 0;
        this.ld = 0;
        this.md = 0;
        this.nd = 0;
        this.od = 1;
        this.pd = 0;
        this.qd = 0;
        this.rd = 0;
        this.sd = 1;
        this.td = 0;
        this.ud = 0;
        this.vd = 0;
        this.wd = false;
        this.xd = 0;
        this.yd = 0;
        this.zd = 0;
        this.Ad = 0;
        this.Bd = 0;
        this.Cd = 0;
        this.Dd = 0;
        this.Ed = 0;
        this.Fd = 0;
        this.Gd = 0;
        this.Hd = 0;
        this.Id = 0;
        this.Jd = 0;
        this.Kd = 0;
        this.Ld = 0;
        this.Md = 0;
        this.Nd = 0;
        this.Od = 0;
        this.Pd = 0;
        this.Qd = "";
        this.Rd = false;
        this.Td = new HashMap<>();
        this.Yd = null;
        this.Zd = new ArrayList();
        this.ae = 0;
        this.ee = -1;
        this.fe = 0;
        this.ge = 0;
        this.he = 0;
        this.ie = 0;
        this.je = -3;
        this.ke = 0;
        this.le = 0;
        this.f14123me = 0;
        this.ne = 0;
        this.oe = -1;
        this.pe = 0;
        this.qe = 0;
        this.re = -1;
        this.se = 0;
        this.te = -1;
        this.ue = -1;
        this.ve = -1L;
        this.we = 0.0f;
        this.xe = 0;
        this.ye = 0;
        this.ze = 0;
        this.Ae = false;
        this.Be = 0;
        this.Ce = 0;
        this.De = 0;
        this.Ee = null;
        this.Fe = 0;
        this.Ge = false;
        this.He = false;
        this.Ie = false;
        this.Je = false;
        this.Ke = 300;
        this.Le = 0;
        this.Oe = 0L;
        this.Pe = 0;
        this.Qe = -1;
        this.Re = -1;
        this.Se = -1;
        this.Te = -1;
        this.Ue = new ArrayList<>();
        this.Ve = -1;
        this.We = -1;
        this.Xe = -1;
        this.Ye = 0;
        this.Ze = false;
        this.af = 0;
        this.bf = new ConcurrentHashMap();
        this.cf = 0;
        this.df = 0;
        this.ef = 0;
        this.ff = 1;
        this.gf = 0;
        this.hf = 0;
        this.f77if = 0;
        this.jf = 0;
        this.kf = 0;
        this.lf = 0;
        this.mf = 0;
        this.nf = 0;
        this.of = 0;
        this.pf = 0;
        this.qf = 60;
        this.rf = 0;
        this.sf = 0;
        this.tf = 0;
        this.uf = 0;
        this.vf = 0;
        this.wf = null;
        this.yf = null;
        this.Af = new AtomicBoolean(false);
        this.Bf = false;
        this.Cf = 0;
        this.Df = 0L;
        this.Ef = -1;
        this.Ff = 0;
        this.Gf = -1;
        this.Hf = -1;
        this.If = -1;
        this.Jf = -1;
        this.Kf = -1;
        this.Lf = -1;
        this.Mf = -1;
        this.Nf = -1;
        this.Of = -1;
        this.Pf = -1;
        this.Qf = -1;
        this.Rf = -1;
        this.Sf = -1;
        this.Tf = -1;
        this.Uf = -1;
        this.Vf = -1;
        this.Wf = -1;
        this.Xf = -1;
        this.Yf = -1;
        this.Zf = -1;
        this.ag = -1;
        this.bg = -1;
        this.cg = 1;
        this.dg = -1;
        this.eg = -1;
        this.fg = -1;
        this.gg = -1;
        this.hg = -1;
        this.ig = -1;
        this.jg = -1;
        this.kg = -1;
        this.lg = -1;
        this.mg = -1;
        this.ng = -1;
        this.og = -1;
        this.pg = -1;
        this.qg = -1;
        this.rg = -1;
        this.sg = -1;
        this.tg = -1;
        this.ug = -1;
        this.vg = -1;
        this.wg = -1;
        this.xg = -1;
        this.yg = -1;
        this.Ag = -1;
        this.Bg = -1;
        this.Cg = false;
        this.Dg = false;
        this.Eg = false;
        this.Hg = new CopyOnWriteArraySet();
        this.Jg = false;
        this.Mg = null;
        this.Ng = null;
        this.Og = false;
        this.Pg = false;
        this.Qg = false;
        this.Rg = false;
        this.Sg = -1;
        this.Tg = "";
        this.Ug = -1;
        this.Vg = 0;
        this.Wg = 0;
        this.Xg = 0;
        this.Yg = 0;
        this.Zg = 0;
        this.ah = null;
        this.bh = 0;
        this.ch = 0;
        this.dh = false;
        this.eh = 0;
        this.fh = new InterfaceC469490IMm() { // from class: X.0ILG
            @Override // X.InterfaceC469490IMm
            public final void LIZ(boolean z, boolean z2) {
                MediaPlayer mediaPlayer = this.LIZ.e;
                if (mediaPlayer != null) {
                    mediaPlayer.setIntOption(4011, 1);
                }
            }
        };
        this.Ig = tTVideoEngine;
        if (EngineGlobalConfig.getInstance().LJIIJ != 1) {
            TTVideoEngineLog.d(LJ(), "JniUtils.loadLibrary in TTVideoEngineImpl new");
            C0INJ.LIZJ();
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init2, type:");
            sb.append(i);
            sb.append(", this:");
            sb.append(this);
            sb.append(", version:");
            sb.append("1.10.174.1");
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
        if (PlayerSettingCenter.INSTANCE.getDASP_SIGNAL_COLLECTIONS_CONCURRENT_OPT()) {
            this.Fg = new CopyOnWriteArrayList();
        } else {
            this.Fg = new ArrayList();
        }
        LLJJ(context, i, map);
    }

    @Override // X.InterfaceC2178721A8l
    public final void setSRInitConfig(int i, String str, String str2, String str3, int i2, int i3, int i4) {
        this.u9 = this.v9;
        this.v9 = i;
        this.w9 = str;
        this.x9 = str2;
        this.y9 = str3;
        this.z9 = i2;
        this.A9 = i3;
        this.B9 = i4;
        C2378381Hwn c2378381Hwn = this.z7;
        if (c2378381Hwn != null) {
            C0IMW c0imw = c2378381Hwn.LJLLLLLL;
            c0imw.LIZ = i;
            c0imw.LJ = i3;
            c2378381Hwn.LJLLLLLL.LIZIZ = EngineGlobalConfig.getInstance().getEnableBmf();
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ = LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[SRLog]sr init config = ");
            sb.append(this.v9);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.w9);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(this.x9);
            sb.append(", ");
            sb.append(this.y9);
            TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
        }
    }

    public final String LJLJLLL(String str, String str2, long j, String[] strArr, Resolution resolution, String str3, VideoInfo videoInfo, String str4, String str5, long j2) throws Throwable {
        boolean z;
        boolean z2;
        String str6 = str2;
        IVideoModel iVideoModel = this.u7;
        if (iVideoModel != null && iVideoModel.hasFormat(IVideoModel.Format.HLS)) {
            z = true;
        } else {
            z = false;
        }
        if (this.g != 0 && (LIZIZ(5010, this.u2 ? 1 : 0) == 0 || this.g != 5)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ = LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("force disable native mal because play type: ");
                sb.append(this.g);
                TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
            }
            z2 = true;
        } else {
            z2 = false;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            String strLJ2 = LJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cdn type is: ");
            sb2.append(this.c5);
            TTVideoEngineLog.d(strLJ2, StringBuilderCache.release(sb2));
        }
        int intOption = this.bg;
        if (this.H2 > 0) {
            intOption = this.C2.getIntOption(803);
        }
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        String strLJIILL = dataLoaderHelper.LJIILL(str, str6, j, strArr, resolution, str3, videoInfo, str4, str5, z2, z, this.Jb, intOption);
        int i2 = dataLoaderHelper.LJJLIIIJ;
        dataLoaderHelper.LJJLIIIJ = IVideoEventLogger.MdlInvalidCode.None.ordinal();
        if (i2 > 0) {
            this.z7.LJJZZI(174, i2);
            if (i2 == IVideoEventLogger.MdlInvalidCode.StateError.ordinal()) {
                LLJJJJLIIL();
            }
        }
        if (!TextUtils.isEmpty(strLJIILL)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ3 = LJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("_mdlUrl get proxyUrl: key = ");
                sb3.append(str);
                sb3.append(", videoId = ");
                sb3.append(str6);
                TTVideoEngineLog.i(strLJ3, StringBuilderCache.release(sb3));
            }
            if (this.Ff == 1) {
                LLLIIIIL(strLJIILL);
            }
            if (strLJIILL.startsWith("mdl://")) {
                C2378381Hwn c2378381Hwn = this.z7;
                c2378381Hwn.LJI.LJJZZI = 2;
                if (this.A8) {
                    c2378381Hwn.LJJZZI(173, 2);
                }
            } else {
                C2378381Hwn c2378381Hwn2 = this.z7;
                c2378381Hwn2.LJI.LJJZZI = 1;
                if (this.A8) {
                    c2378381Hwn2.LJJZZI(173, 1);
                }
            }
            this.z7.LJJIII = strLJIILL;
            if (TextUtils.isEmpty(str6)) {
                str6 = str;
            }
            this.c9 = str6;
            if (!TextUtils.isEmpty(str4)) {
                this.b9.add(str4);
            }
            if (!TextUtils.isEmpty(str)) {
                this.a9.add(str);
            }
            C0IQ1.LIZ.LIZIZ(this.c9, this.Ig);
        }
        return strLJIILL;
    }
}
