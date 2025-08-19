package kotlin.jvm.internal;

import X.C1F6P;
import X.C1F6T;
import X.C1F6U;
import X.C1FCB;
import X.C1FJ0;
import X.C2305501F6b;
import X.C2305561F6h;
import X.InterfaceC1101290eei;
import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.by.fastinflater.utils.InflateCancelException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.INitaConfigService;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.INitaMonitor;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.api.TtlType;
import com.bytedance.nita.exception.NitaRuntimeException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.sug.SystemMsgMiddleware;
import com.ss.android.ugc.aweme.services.NitaConfigServiceImpl;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public class ALambdaS134S0201000_50 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS134S0201000_50 aLambdaS134S0201000_50) {
        ((SystemMsgMiddleware) aLambdaS134S0201000_50.l1).LIZJ(aLambdaS134S0201000_50.i2, (Function1) aLambdaS134S0201000_50.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS134S0201000_50 aLambdaS134S0201000_50) {
        if (Intrinsics.areEqual(((C1FJ0) aLambdaS134S0201000_50.l0).LIZJ, (C1FJ0) aLambdaS134S0201000_50.l1)) {
            C1FJ0 c1fj0 = (C1FJ0) aLambdaS134S0201000_50.l0;
            c1fj0.LIZLLL((C1FJ0) aLambdaS134S0201000_50.l1, c1fj0, aLambdaS134S0201000_50.i2, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS134S0201000_50 aLambdaS134S0201000_50) {
        ((ArrayList) ((C1FCB) aLambdaS134S0201000_50.l1).b).clear();
        List list = (List) aLambdaS134S0201000_50.l0;
        if (list != null) {
            ((ArrayList) ((C1FCB) aLambdaS134S0201000_50.l1).b).addAll(list);
        }
        List list2 = (List) aLambdaS134S0201000_50.l0;
        if (list2 != null && CollectionsKt___CollectionsKt.getOrNull(list2, aLambdaS134S0201000_50.i2) != null) {
            ((C1FCB) aLambdaS134S0201000_50.l1).LLLLJI(aLambdaS134S0201000_50.i2, false);
        }
        ((C1FCB) aLambdaS134S0201000_50.l1).notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS134S0201000_50 aLambdaS134S0201000_50) {
        boolean forceAutoClear;
        Context context = (Context) ((Function0) aLambdaS134S0201000_50.l0).invoke();
        if (context != null) {
            ViewGroup viewGroupParent = ((INitaView) aLambdaS134S0201000_50.l1).parent(context);
            int length = ((INitaView) aLambdaS134S0201000_50.l1).layoutResIds().length;
            int i = 0;
            loop0: while (true) {
                if (i < length) {
                    int i2 = aLambdaS134S0201000_50.i2;
                    for (int i3 = 0; i3 < i2; i3++) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        new Ref.ObjectRef();
                        if (!C2305501F6b.LIZ(context)) {
                            break loop0;
                        }
                        INitaView iNitaView = (INitaView) aLambdaS134S0201000_50.l1;
                        synchronized (iNitaView.acquireLock(iNitaView.layoutResIds()[i])) {
                            try {
                                View viewInflate = ((INitaView) aLambdaS134S0201000_50.l1).viewFactory().inflate(context, viewGroupParent, ((INitaView) aLambdaS134S0201000_50.l1).layoutResIds()[i]);
                                C1F6T c1f6t = C1F6T.z;
                                INitaView iNitaView2 = (INitaView) aLambdaS134S0201000_50.l1;
                                c1f6t.LJIIIIZZ(viewInflate, iNitaView2, iNitaView2.layoutResIds()[i]);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.nit.schduler.AbsSchduler$getInflateFunc$inflate$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                if (!(e instanceof InflateCancelException)) {
                                    Nita.INSTANCE.getClass();
                                    if (!Nita.LJII()) {
                                        INitaMonitor iNitaMonitorLJIIIZ = Nita.LJIIIZ();
                                        if (iNitaMonitorLJIIIZ != null) {
                                            INitaView iNitaView3 = (INitaView) aLambdaS134S0201000_50.l1;
                                            iNitaMonitorLJIIIZ.inflateError(iNitaView3, iNitaView3.layoutResIds()[i], e, context);
                                        }
                                    } else {
                                        throw e;
                                    }
                                }
                            }
                        }
                        Nita.INSTANCE.getClass();
                        INitaMonitor iNitaMonitorLJIIIZ2 = Nita.LJIIIZ();
                        if (iNitaMonitorLJIIIZ2 != null) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            INitaView iNitaView4 = (INitaView) aLambdaS134S0201000_50.l1;
                            iNitaMonitorLJIIIZ2.logInflateTime(jCurrentTimeMillis2, iNitaView4, iNitaView4.layoutResIds()[i], context, "default");
                        }
                    }
                    C1F6T c1f6t2 = C1F6T.z;
                    INitaView iNitaView5 = (INitaView) aLambdaS134S0201000_50.l1;
                    int i4 = iNitaView5.layoutResIds()[i];
                    c1f6t2.getClass();
                    String strViewTag = iNitaView5.viewTag();
                    INitaConfigService iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin = NitaConfigServiceImpl.createINitaConfigServicebyMonsterPlugin(false);
                    if (iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin != null) {
                        forceAutoClear = iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin.getForceAutoClear();
                    } else {
                        forceAutoClear = false;
                    }
                    if (forceAutoClear) {
                        long delay = TtlType.LONG.getDelay();
                        if (iNitaView5.ttlType() == TtlType.ACTIVITY_DESTORY) {
                            if (!(context instanceof Activity)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("NitaView[");
                                sb.append(strViewTag);
                                sb.append("] with non activity context, can not be cleared with TtlType.ACTIVITY_DESTORY");
                                throw new NitaRuntimeException(StringBuilderCache.release(sb));
                            }
                        } else {
                            TtlType ttlType = iNitaView5.ttlType();
                            TtlType ttlType2 = TtlType.SHORT;
                            if (ttlType == ttlType2) {
                                delay = ttlType2.getDelay();
                            }
                        }
                        C1F6T.LJII(context, iNitaView5);
                        Message messageObtain = Message.obtain(c1f6t2);
                        messageObtain.obj = strViewTag;
                        messageObtain.what = i4;
                        messageObtain.arg1 = c1f6t2.LJIIL(context, strViewTag, false);
                        c1f6t2.sendMessageDelayed(messageObtain, delay);
                    } else if (iNitaView5.ttlType() == TtlType.ACTIVITY_DESTORY) {
                        if (context instanceof Activity) {
                            C1F6T.LJII(context, iNitaView5);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("NitaView[");
                            sb2.append(strViewTag);
                            sb2.append("] with non activity context, can not be cleared with TtlType.ACTIVITY_DESTORY");
                            throw new NitaRuntimeException(StringBuilderCache.release(sb2));
                        }
                    } else {
                        C1F6T.LJII(context, iNitaView5);
                        Message messageObtain2 = Message.obtain(c1f6t2);
                        messageObtain2.obj = strViewTag;
                        messageObtain2.what = i4;
                        messageObtain2.arg1 = c1f6t2.LJIIL(context, strViewTag, false);
                        int i5 = C2305561F6h.LIZ[iNitaView5.ttlType().ordinal()];
                        if (i5 != 1) {
                            if (i5 == 2) {
                                c1f6t2.sendMessageDelayed(messageObtain2, TtlType.SHORT.getDelay());
                            }
                        } else {
                            c1f6t2.sendMessageDelayed(messageObtain2, TtlType.LONG.getDelay());
                        }
                    }
                    if (C1F6T.s.size() > C1F6T.r) {
                        C1F6P.LJ.LIZJ().execute(C1F6U.a);
                    }
                    i++;
                } else {
                    C1F6T c1f6t3 = C1F6T.z;
                    String strViewTag2 = ((INitaView) aLambdaS134S0201000_50.l1).viewTag();
                    c1f6t3.getClass();
                    C1F6T.LJIILIIL(strViewTag2);
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0201000_50(C1FJ0 c1fj0, C1FJ0 c1fj02, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c1fj0;
        this.l1 = c1fj02;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS134S0201000_50(C1FCB c1fcb, C1FCB c1fcb2, List<UploadPicData> list, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1fcb;
        this.l0 = c1fcb2;
        this.i2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS134S0201000_50(SystemMsgMiddleware systemMsgMiddleware, SystemMsgMiddleware systemMsgMiddleware2, int i, Function1<? super InterfaceC1101290eei, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = systemMsgMiddleware;
        this.i2 = systemMsgMiddleware2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS134S0201000_50(Function0 function0, INitaView iNitaView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = function0;
        this.l1 = iNitaView;
        this.i2 = i;
    }
}
