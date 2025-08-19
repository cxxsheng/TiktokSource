package kotlin.jvm.internal;

import X.C1758560vkp;
import X.C1763090vs8;
import X.C1769960w3D;
import X.C1770760w4V;
import X.C1770800w4Z;
import X.C1771850w6G;
import X.C1772180w6n;
import X.C1773540w8z;
import X.C1781280wLT;
import X.C1781290wLU;
import X.C1783520wP5;
import X.C1790620waX;
import X.C2293821Ejh;
import X.C380820Eph;
import X.C540660L2f;
import X.C705580RfF;
import X.InterfaceC1788490wX6;
import android.content.SharedPreferences;
import android.database.SQLException;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextPaint;
import android.util.TypedValue;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sonic.base.utils.Log;
import com.bytedance.unisus.proto.demo.DemoRequest;
import com.bytedance.unisus.proto.network.NetworkError;
import com.bytedance.unisus.proto.network.NetworkMetric;
import com.bytedance.unisus.proto.network.NetworkRequest;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.runtime.util.MomentCameraEventBus;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.ContactShareHelper;
import com.ss.android.ugc.aweme.pizza_impl.db.cache.PzDBCacheManager;
import com.ss.android.ugc.aweme.services.camera.MomentCameraEvent;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentStageChangeEvent;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VERecorder;
import com.ss.ttvideoengine.model.VideoRef;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AFLambdaS393S0000000_35 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(82);
    public final int $t;

    public static AFLambdaS393S0000000_35 get$arr$(int i) {
        AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = (AFLambdaS393S0000000_35) arr$.get(i);
        if (aFLambdaS393S0000000_35 != null) {
            return aFLambdaS393S0000000_35;
        }
        arr$.compareAndSet(i, null, new AFLambdaS393S0000000_35(i));
        return (AFLambdaS393S0000000_35) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS393S0000000_35(int i) {
        super(1);
        this.$t = i;
    }

    public final DemoRequest.State invoke$1(ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        return DemoRequest.State.INIT;
                    }
                    return DemoRequest.State.STOP;
                }
                return DemoRequest.State.PAUSE;
            }
            return DemoRequest.State.PLAY;
        }
        return DemoRequest.State.INIT;
    }

    public final DemoRequest.State2 invoke$2(ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        if (b != 0) {
            if (b != 1) {
                if (b != 3) {
                    return DemoRequest.State2.INIT;
                }
                return DemoRequest.State2.STOP;
            }
            return DemoRequest.State2.PLAY;
        }
        return DemoRequest.State2.INIT;
    }

    public final NetworkMetric.HttpClientType invoke$4(ByteBuffer byteBuffer) {
        if (byteBuffer.get() != 0) {
            return NetworkMetric.HttpClientType.DEFAULT_HTTP_CLIENT;
        }
        return NetworkMetric.HttpClientType.DEFAULT_HTTP_CLIENT;
    }

    public final NetworkRequest.EngineType invoke$6(ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        if (b != 0) {
            if (b != 1) {
                return NetworkRequest.EngineType.DEFAULT;
            }
            return NetworkRequest.EngineType.TTNET;
        }
        return NetworkRequest.EngineType.DEFAULT;
    }

    public final Log.LogLevel invoke$0(ByteBuffer getLogLevel) {
        Intrinsics.checkNotNullParameter(getLogLevel, "$this$getLogLevel");
        byte b = getLogLevel.get();
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b != 4) {
                            return Log.LogLevel.LOG_DEBUG;
                        }
                        return Log.LogLevel.LOG_FATAL;
                    }
                    return Log.LogLevel.LOG_ERROR;
                }
                return Log.LogLevel.LOG_WARN;
            }
            return Log.LogLevel.LOG_INFO;
        }
        return Log.LogLevel.LOG_DEBUG;
    }

    public final NetworkError.ErrorType invoke$3(ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 9) {
                        return NetworkError.ErrorType.NO_ERROR;
                    }
                    return NetworkError.ErrorType.UNKNOWN_EXCEPTION;
                }
                return NetworkError.ErrorType.BAD_RESPONSE_STATUS;
            }
            return NetworkError.ErrorType.TTNET_ERROR;
        }
        return NetworkError.ErrorType.NO_ERROR;
    }

    public final NetworkRequest.MethodType invoke$5(ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b != 4) {
                            if (b != 5) {
                                return NetworkRequest.MethodType.GET;
                            }
                            return NetworkRequest.MethodType.HEAD;
                        }
                        return NetworkRequest.MethodType.OPTIONS;
                    }
                    return NetworkRequest.MethodType.DELETE;
                }
                return NetworkRequest.MethodType.PUT;
            }
            return NetworkRequest.MethodType.POST;
        }
        return NetworkRequest.MethodType.GET;
    }

    public final NetworkRequest.TagType invoke$7(ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    return NetworkRequest.TagType.NONE;
                }
                return NetworkRequest.TagType.MANUAL;
            }
            return NetworkRequest.TagType.AUTO;
        }
        return NetworkRequest.TagType.NONE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        return Constants.ACCEPT_TIME_SEPARATOR_SP;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        return aFLambdaS393S0000000_35.invoke$0((ByteBuffer) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        return aFLambdaS393S0000000_35.invoke$1((ByteBuffer) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        return aFLambdaS393S0000000_35.invoke$2((ByteBuffer) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        return aFLambdaS393S0000000_35.invoke$3((ByteBuffer) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        return aFLambdaS393S0000000_35.invoke$4((ByteBuffer) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        return aFLambdaS393S0000000_35.invoke$5((ByteBuffer) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        return aFLambdaS393S0000000_35.invoke$6((ByteBuffer) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        return aFLambdaS393S0000000_35.invoke$7((ByteBuffer) obj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        MomentStageChangeEvent it = (MomentStageChangeEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C1771850w6G.LIZLLL("NowShootViewModel", "observeEffectFirstFrame error", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C1771850w6G.LIZLLL("NowShootViewModel", "saveFrameBitmap error", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C1771850w6G.LJFF(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C1771850w6G.LJ("NowCameraOpenFrameWidget bind observe error", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) throws JSONException {
        ((JSONObject) obj).put("type", "createBtmIdBeforeEnterPage");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        GameCPLogger.LIZ("TencentGameBindManager", "auth success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        GameCPLogger.LIZ("TencentGameBindManager", "auth error");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        C1763090vs8 it = (C1763090vs8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ.LIZLLL = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        final VERecorder it = (VERecorder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new GenericLifecycleObserver(it) { // from class: X.0vur
            public final VERecorder a;

            {
                Intrinsics.checkNotNullParameter(it, "veRecorder");
                this.a = it;
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    this.a.onDestroy();
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        InterfaceC1788490wX6 it = (InterfaceC1788490wX6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.getSource();
        return "color_ring";
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        C1771850w6G.LIZIZ("PublishMateComponent observeMateObdChange fail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        TextPaint textPaint = (TextPaint) obj;
        Intrinsics.checkNotNullParameter(textPaint, "<this>");
        textPaint.setFakeBoldText(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        BdpLogger.e("SocialInvite", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        BdpLogger.e("SocialInvite", (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        SharedPreferences.Editor edit = (SharedPreferences.Editor) obj;
        Intrinsics.checkNotNullParameter(edit, "$this$edit");
        edit.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        C1769960w3D it = (C1769960w3D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("PaymentInfoSettingActivity");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay("MvEnterAlbumAction");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        SupportSQLiteDatabase it = (SupportSQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.execSQL("ALTER TABLE `color_ring` ADD COLUMN `notes` TEXT");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        SupportSQLiteDatabase it = (SupportSQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.execSQL("ALTER TABLE `basic_user` ADD COLUMN `account_cert_info` TEXT");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        MomentCameraEvent it = (MomentCameraEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        MomentCameraEventBus.LIZIZ(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        C1771850w6G.LJII("prepareForCamera error");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        C1771850w6G.LJII("prepareForCamera error");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        MomentCameraEventBus.LIZIZ(1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        boolean z;
        C1769960w3D it = (C1769960w3D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beauty observeCameraEvent error msg=");
        sb.append(((Throwable) obj).getMessage());
        C1771850w6G.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observeResourceLoadResult error msg=");
        sb.append(((Throwable) obj).getMessage());
        C1771850w6G.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beauty doOnCameraOpen error msg=");
        sb.append(((Throwable) obj).getMessage());
        C1771850w6G.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        boolean z;
        C1769960w3D it = (C1769960w3D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        String fileName = (String) obj;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return Boolean.valueOf(ArraysKt___ArraysKt.contains(C1781280wLT.LIZ, fileName));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        VECameraSettings.Builder it = (VECameraSettings.Builder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.setCameraZoomLimitFactor(1.0f);
        C705580RfF.LIZ.logD("ZOOM enableMaxZoomOptimized");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error=");
        sb.append(((Throwable) obj).getMessage());
        C1758560vkp.LIZ("Fetch Interest Label Error", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error=");
        sb.append(((Throwable) obj).getMessage());
        C1758560vkp.LIZ("PlayVideoAndTriggerActivity Error", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error=");
        sb.append(((Throwable) obj).getMessage());
        C1758560vkp.LIZ("PlayVideoAndTriggerActivity Error", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        C1771850w6G.LJI("PublishMateComponent", "observeMateObdChange call forceChangePermissionForMate()");
        C1772180w6n c1772180w6n = C1772180w6n.LIZ;
        C1772180w6n.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        String fileName = (String) obj;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return Boolean.valueOf(ArraysKt___ArraysKt.contains(C1781290wLU.LIZ, fileName));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        String name;
        C1773540w8z it = (C1773540w8z) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FilterBean filterBean = it.LIZ;
        if (filterBean != null && (name = filterBean.getName()) != null) {
            return name;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        String name;
        C1773540w8z it = (C1773540w8z) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        FilterBean filterBean = it.LIZ;
        if (filterBean != null && (name = filterBean.getName()) != null) {
            return name;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8F8F9"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        if (PzDBCacheManager.LJI > 0) {
            PzDBCacheManager.LJII = System.currentTimeMillis();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        boolean z;
        C1769960w3D it = (C1769960w3D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        boolean z;
        C1790620waX it = (C1790620waX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.a.get() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getProfileUserSelf error ");
        sb.append(((Throwable) obj).getMessage());
        C1783520wP5.LIZ("CloneXVirtualStateLoopController", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("close emotion error ");
        sb.append(((Throwable) obj).getMessage());
        C1783520wP5.LIZ("PandaHeaderAvatarMy", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        SupportSQLiteDatabase it = (SupportSQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            it.execSQL("ALTER TABLE `mate` ADD COLUMN `status` INTEGER NOT NULL DEFAULT 3");
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.use.in.db.UserCenterDbMigrations$getLocalMigrations$7", "inv1", "android/database/SQLException", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        boolean z;
        MomentCameraEvent it = (MomentCameraEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getType() == 102) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        C1769960w3D it = (C1769960w3D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (it.LIZ != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        VideoResolutionHelper.ResolutionInfo it = (VideoResolutionHelper.ResolutionInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String string = it.resolution.toString(VideoRef.TYPE_VIDEO);
        Intrinsics.checkNotNullExpressionValue(string, "it.resolution.toString(VideoRef.TYPE_VIDEO)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        C1769960w3D it = (C1769960w3D) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z = true;
        if (it.LIZ != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("download_type", "placeholder");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        shapeDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#20000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setSolidColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
        shapeDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        shapeDrawable.setColors(new int[]{0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CC000000")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        shapeDrawable.setColors(new int[]{0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CC000000")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        shapeDrawable.setColors(new int[]{0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CC000000")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        shapeDrawable.setColors(new int[]{0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CC000000")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        shapeDrawable.setColors(new int[]{0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CC000000")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        IGradientDrawable shapeDrawable = (IGradientDrawable) obj;
        Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
        shapeDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        shapeDrawable.setColors(new int[]{0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CC000000")});
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        SupportSQLiteDatabase it = (SupportSQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE TABLE IF NOT EXISTS `close_friend` (");
        sb.append("`uid` TEXT NOT NULL PRIMARY KEY, `close_friend_type` INTEGER NOT NULL, `close_time` INTEGER NOT NULL, `rev_close_time` INTEGER NOT NULL,  `sync_time` INTEGER NOT NULL, `modify_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL");
        sb.append(')');
        it.execSQL(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        SupportSQLiteDatabase it = (SupportSQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Iterator it2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"block", "reverse_block", "not_show", "not_other_show", "reverse_not_other_show"}).iterator();
        while (it2.hasNext()) {
            it.execSQL(C380820Eph.LIZ((String) it2.next()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        SupportSQLiteDatabase it = (SupportSQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Iterator it2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"mate", "basic_user_v2", "familiar_confidence"}).iterator();
        while (it2.hasNext()) {
            it.execSQL(C380820Eph.LIZ((String) it2.next()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        SupportSQLiteDatabase it = (SupportSQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            it.execSQL("ALTER TABLE `familiar_confidence` ADD COLUMN `relation_type` INTEGER");
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.use.in.db.UserCenterDbMigrations$getLocalMigrations$6", "inv1", "android/database/SQLException", ProfileManager.VERSION);
        }
        it.execSQL(C380820Eph.LIZ("follow"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        BaseOperateResult it = (BaseOperateResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFollowState failed, account info is null, errMsg:");
        sb.append(it.getErrMsg());
        BdpLogger.e("AwemeUserCardController", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        VideoResolutionHelper.ResolutionInfo it = (VideoResolutionHelper.ResolutionInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{resolution=");
        sb.append(it.resolution);
        sb.append(", bitrate=");
        sb.append(it.bitrate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        IMContact it = (IMContact) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ContactShareHelper.INSTANCE.getClass();
        if (it instanceof IMConversation) {
            return "chat";
        }
        if (it instanceof IMUser) {
            IMUser iMUser = (IMUser) it;
            if (iMUser.getFollowStatus() == 2) {
                return "friends";
            }
            if (iMUser.getFollowStatus() != 0 && iMUser.getFollowStatus() != 4) {
                if (iMUser.getFollowStatus() == 1) {
                    return "follow";
                }
                return "unknown";
            }
            if (iMUser.getFollowerStatus() == 0) {
                return "strangers";
            }
            return "fans";
        }
        return "unknown";
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        File fileLJIIJJI;
        File absoluteFile;
        Keva keva = C1770800w4Z.LIZ;
        Object objM1875unboximpl = ((Result) obj).m1875unboximpl();
        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
            objM1875unboximpl = null;
        }
        Bitmap bitmap = (Bitmap) objM1875unboximpl;
        if (bitmap != null && !bitmap.isRecycled() && (fileLJIIJJI = FileUtils.LJIIJJI(CukaieManifest.LIZ())) != null && (absoluteFile = fileLJIIJJI.getAbsoluteFile()) != null) {
            Bitmap bitmapLIZ = C2293821Ejh.LIZ(bitmap, new C1770760w4V().LJIILIIL());
            FileUtils.LJIJI(C1770800w4Z.LIZ());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absoluteFile);
            sb.append("/moment");
            FileUtils.LJII(StringBuilderCache.release(sb), false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(absoluteFile);
            sb2.append("/moment/camera_msg_frame_");
            sb2.append(System.currentTimeMillis());
            sb2.append(".jpeg");
            String strRelease = StringBuilderCache.release(sb2);
            boolean zLJII = C540660L2f.LJII(80, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strRelease));
            C540660L2f.LJI(bitmapLIZ);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("save frame bitmap to ");
            sb3.append(strRelease);
            sb3.append(", result=");
            sb3.append(zLJII);
            C1771850w6G.LJII(StringBuilderCache.release(sb3));
            Keva keva2 = C1770800w4Z.LIZ;
            if (!zLJII) {
                strRelease = "";
            }
            keva2.storeString("preview_frame_path", strRelease);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS393S0000000_35 aFLambdaS393S0000000_35, Object obj) {
        boolean z;
        long jLJ;
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1770760w4V c1770760w4V = new C1770760w4V();
        if (it.booleanValue() && c1770760w4V.LJI()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter frame, wait filter=");
        sb.append(z);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        Observable observableTake = MomentCameraEventBus.LIZ(1).take(1L);
        if (z) {
            if (c1770760w4V.LJ() > 0) {
                jLJ = c1770760w4V.LJ();
            } else if (StringsKt__StringsJVMKt.equals(Build.BRAND, "Xiaomi", true)) {
                jLJ = 700;
            } else {
                jLJ = 400;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enter frame, filter renderDelay=");
            sb2.append(jLJ);
            C1771850w6G.LJII(StringBuilderCache.release(sb2));
            Observable observableTake2 = MomentCameraEventBus.LIZ(2).take(1L);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Observable observableDelay = observableTake2.delay(jLJ, timeUnit);
            final AFLambdaS448S0000000_35 aFLambdaS448S0000000_35 = AFLambdaS448S0000000_35.get$arr$(7);
            return observableTake.zipWith(observableDelay, new BiFunction(aFLambdaS448S0000000_35) { // from class: X.0w8H
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS448S0000000_35, "function");
                    this.LIZ = aFLambdaS448S0000000_35;
                }

                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj2, Object obj3) {
                    return this.LIZ.invoke(obj2, obj3);
                }
            }).timeout(c1770760w4V.LJII(), timeUnit);
        }
        return observableTake.timeout(c1770760w4V.LJFF(), TimeUnit.MILLISECONDS);
    }
}
