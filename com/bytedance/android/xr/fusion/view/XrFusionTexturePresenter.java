package com.bytedance.android.xr.fusion.view;

import X.C10XR;
import X.C1811190x7i;
import X.C1818100xIr;
import X.C1818670xJm;
import X.C1821050xNc;
import X.C1821290xO0;
import X.C1821340xO5;
import X.C1821350xO6;
import X.C1821370xO8;
import X.C1821380xO9;
import X.C1821410xOC;
import X.C1821510xOM;
import X.C1821610xOW;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1828450xZY;
import X.C1828640xZr;
import X.InterfaceC1819600xLH;
import X.InterfaceC1821270xNy;
import X.InterfaceC1821500xOL;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.chat.presenter.XrChatMsgPresenter;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.fusion.IXrPreviewUIEventCallback;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.XrRingToneInfo;
import com.bytedance.android.xr.xrsdk_api.base.ab.XrUseSurfaceViewExp;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrFusionTexturePresenter implements InterfaceC1819600xLH {
    public final Context LIZ;
    public final XrRoomInfo LIZIZ;
    public volatile XrSceneEnum LIZJ;
    public final Lazy LIZLLL;
    public final CopyOnWriteArrayList<C1821510xOM> LJ;
    public IXrPreviewUIEventCallback LJFF;
    public volatile boolean LJI;
    public final XrDispatcherHolder LJII;
    public InterfaceC1821270xNy LJIIIIZZ;
    public final CopyOnWriteArrayList<C1821050xNc> LJIIIZ;

    static {
        new Object() { // from class: X.0xFK
        };
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TaskType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TaskType[] $VALUES;
        public static final TaskType ADD;
        public static final TaskType DELETE;
        public static final TaskType UPDATE_CALLER_STATE;
        public static final TaskType UPDATE_CAMERA_STATE;
        public static final TaskType UPDATE_RECORD_STATE;
        public static final TaskType UPDATE_VOLUME_STATE;

        public static EnumEntries<TaskType> getEntries() {
            return $ENTRIES;
        }

        public static TaskType[] values() {
            return (TaskType[]) $VALUES.clone();
        }

        static {
            TaskType taskType = new TaskType("ADD", 0);
            ADD = taskType;
            TaskType taskType2 = new TaskType("DELETE", 1);
            DELETE = taskType2;
            TaskType taskType3 = new TaskType("UPDATE_CALLER_STATE", 2);
            UPDATE_CALLER_STATE = taskType3;
            TaskType taskType4 = new TaskType("UPDATE_RECORD_STATE", 3);
            UPDATE_RECORD_STATE = taskType4;
            TaskType taskType5 = new TaskType("UPDATE_CAMERA_STATE", 4);
            UPDATE_CAMERA_STATE = taskType5;
            TaskType taskType6 = new TaskType("UPDATE_VOLUME_STATE", 5);
            UPDATE_VOLUME_STATE = taskType6;
            TaskType[] taskTypeArr = {taskType, taskType2, taskType3, taskType4, taskType5, taskType6};
            $VALUES = taskTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(taskTypeArr);
        }

        public static TaskType valueOf(String str) {
            return (TaskType) Enum.valueOf(TaskType.class, str);
        }

        public TaskType(String str, int i) {
        }
    }

    public final class XrDispatcherHolder {
        public final Lazy LIZ;
        public final Lazy LIZIZ;
        public XrCallingSceneDispatcher LIZJ;
        public XrFeedShareSceneDispatcher LIZLLL;
        public XrVoipFloatWindowSceneDispatcher LJ;
        public XrFeedShareFloatWindowSceneDispatcher LJFF;

        public final FrameLayout LIZ() {
            Object value = this.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (FrameLayout) value;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final synchronized X.InterfaceC1821270xNy LIZIZ() {
            /*
                r7 = this;
                monitor-enter(r7)
                com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter r0 = com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter.this     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum r0 = r0.LIZJ     // Catch: java.lang.Throwable -> La4
                int[] r1 = X.C1813170xAu.LIZ     // Catch: java.lang.Throwable -> La4
                int r0 = r0.ordinal()     // Catch: java.lang.Throwable -> La4
                r1 = r1[r0]     // Catch: java.lang.Throwable -> La4
                r0 = 1
                if (r1 == r0) goto L80
                r0 = 2
                if (r1 == r0) goto L51
                r0 = 3
                if (r1 == r0) goto L35
                r0 = 4
                if (r1 != r0) goto La1
                com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher r0 = r7.LJFF     // Catch: java.lang.Throwable -> La4
                if (r0 != 0) goto L32
                com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher r4 = new com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter r0 = com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter.this     // Catch: java.lang.Throwable -> La4
                android.content.Context r3 = r0.LIZ     // Catch: java.lang.Throwable -> La4
                android.widget.FrameLayout r2 = r7.LIZ()     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter r0 = com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter.this     // Catch: java.lang.Throwable -> La4
                java.util.concurrent.CopyOnWriteArrayList<X.0xOM> r1 = r0.LJ     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.group.room.XrRoomInfo r0 = r0.LIZIZ     // Catch: java.lang.Throwable -> La4
                r4.<init>(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La4
                r7.LJFF = r4     // Catch: java.lang.Throwable -> La4
            L32:
                com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher r0 = r7.LJFF     // Catch: java.lang.Throwable -> La4
                goto La2
            L35:
                com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher r0 = r7.LJ     // Catch: java.lang.Throwable -> La4
                if (r0 != 0) goto L4e
                com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher r4 = new com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter r0 = com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter.this     // Catch: java.lang.Throwable -> La4
                android.content.Context r3 = r0.LIZ     // Catch: java.lang.Throwable -> La4
                android.widget.FrameLayout r2 = r7.LIZ()     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter r0 = com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter.this     // Catch: java.lang.Throwable -> La4
                java.util.concurrent.CopyOnWriteArrayList<X.0xOM> r1 = r0.LJ     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.group.room.XrRoomInfo r0 = r0.LIZIZ     // Catch: java.lang.Throwable -> La4
                r4.<init>(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La4
                r7.LJ = r4     // Catch: java.lang.Throwable -> La4
            L4e:
                com.bytedance.android.xr.fusion.view.XrVoipFloatWindowSceneDispatcher r0 = r7.LJ     // Catch: java.lang.Throwable -> La4
                goto La2
            L51:
                com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher r0 = r7.LIZLLL     // Catch: java.lang.Throwable -> La4
                if (r0 != 0) goto L7d
                com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter r0 = com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter.this     // Catch: java.lang.Throwable -> La4
                android.content.Context r1 = r0.LIZ     // Catch: java.lang.Throwable -> La4
                kotlin.Lazy r0 = r7.LIZIZ     // Catch: java.lang.Throwable -> La4
                java.lang.Object r2 = r0.getValue()     // Catch: java.lang.Throwable -> La4
                java.lang.String r0 = "getValue(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.business.floatwindow.VideoWindowLayout r2 = (com.bytedance.android.xr.business.floatwindow.VideoWindowLayout) r2     // Catch: java.lang.Throwable -> La4
                android.widget.FrameLayout r3 = r7.LIZ()     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter r0 = com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter.this     // Catch: java.lang.Throwable -> La4
                java.util.concurrent.CopyOnWriteArrayList<X.0xOM> r4 = r0.LJ     // Catch: java.lang.Throwable -> La4
                android.view.ViewGroup r6 = r0.LJIIJJI()     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter r0 = com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter.this     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.group.room.XrRoomInfo r5 = r0.LIZIZ     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher r0 = new com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher     // Catch: java.lang.Throwable -> La4
                r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> La4
                r7.LIZLLL = r0     // Catch: java.lang.Throwable -> La4
            L7d:
                com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher r0 = r7.LIZLLL     // Catch: java.lang.Throwable -> La4
                goto La2
            L80:
                com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher r0 = r7.LIZJ     // Catch: java.lang.Throwable -> La4
                if (r0 != 0) goto L99
                com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher r4 = new com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter r0 = com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter.this     // Catch: java.lang.Throwable -> La4
                android.content.Context r3 = r0.LIZ     // Catch: java.lang.Throwable -> La4
                android.widget.FrameLayout r2 = r7.LIZ()     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter r0 = com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter.this     // Catch: java.lang.Throwable -> La4
                java.util.concurrent.CopyOnWriteArrayList<X.0xOM> r1 = r0.LJ     // Catch: java.lang.Throwable -> La4
                com.bytedance.android.xr.group.room.XrRoomInfo r0 = r0.LIZIZ     // Catch: java.lang.Throwable -> La4
                r4.<init>(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> La4
                r7.LIZJ = r4     // Catch: java.lang.Throwable -> La4
            L99:
                com.bytedance.android.xr.fusion.view.XrCallingSceneDispatcher r0 = r7.LIZJ     // Catch: java.lang.Throwable -> La4
                if (r0 == 0) goto La1
                r0.LJIIJ()     // Catch: java.lang.Throwable -> La4
                goto La2
            La1:
                r0 = 0
            La2:
                monitor-exit(r7)
                return r0
            La4:
                r0 = move-exception
                monitor-exit(r7)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter.XrDispatcherHolder.LIZIZ():X.0xNy");
        }

        public XrDispatcherHolder() {
            this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(XrFusionTexturePresenter.this, 168));
            this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(XrFusionTexturePresenter.this, 167));
        }
    }

    public final ViewGroup LJIIJJI() {
        return (ViewGroup) this.LIZLLL.getValue();
    }

    public final void LJ() {
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy instanceof XrFeedShareSceneDispatcher) {
            Intrinsics.checkNotNull(interfaceC1821270xNy, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher");
            InterfaceC1821500xOL interfaceC1821500xOL = ((XrFeedShareSceneDispatcher) interfaceC1821270xNy).f7396m;
            if (interfaceC1821500xOL instanceof FeedShareDisplayDelegate) {
                Intrinsics.checkNotNull(interfaceC1821500xOL, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.FeedShareDisplayDelegate");
                ((FeedShareDisplayDelegate) interfaceC1821500xOL).LJIL();
            }
        }
    }

    public final void LJFF() {
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy instanceof XrFeedShareFloatWindowSceneDispatcher) {
            Intrinsics.checkNotNull(interfaceC1821270xNy, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher");
            ((XrFeedShareFloatWindowSceneDispatcher) interfaceC1821270xNy).LJIL();
        }
    }

    public final void LJI() {
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy instanceof XrFeedShareFloatWindowSceneDispatcher) {
            Intrinsics.checkNotNull(interfaceC1821270xNy, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher");
            ((XrFeedShareFloatWindowSceneDispatcher) interfaceC1821270xNy).LJIIL();
        }
    }

    public final void LJII() {
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy instanceof XrFeedShareFloatWindowSceneDispatcher) {
            Intrinsics.checkNotNull(interfaceC1821270xNy, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher");
            ((XrFeedShareFloatWindowSceneDispatcher) interfaceC1821270xNy).LJIILIIL();
        }
    }

    public final void LJIIIIZZ() {
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy instanceof XrFeedShareFloatWindowSceneDispatcher) {
            Intrinsics.checkNotNull(interfaceC1821270xNy, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher");
            ((XrFeedShareFloatWindowSceneDispatcher) interfaceC1821270xNy).LJIILJJIL();
        }
    }

    public final void LJIIIZ() {
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy instanceof XrFeedShareFloatWindowSceneDispatcher) {
            Intrinsics.checkNotNull(interfaceC1821270xNy, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher");
            ((XrFeedShareFloatWindowSceneDispatcher) interfaceC1821270xNy).LJIILL();
        }
    }

    public final void LJIIJ() {
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy instanceof XrFeedShareFloatWindowSceneDispatcher) {
            Intrinsics.checkNotNull(interfaceC1821270xNy, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher");
            ((XrFeedShareFloatWindowSceneDispatcher) interfaceC1821270xNy).LJIILLIIL();
        }
    }

    public final boolean LJIILJJIL() {
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy instanceof XrFeedShareFloatWindowSceneDispatcher) {
            Intrinsics.checkNotNull(interfaceC1821270xNy, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher");
            return ((XrFeedShareFloatWindowSceneDispatcher) interfaceC1821270xNy).r;
        }
        return false;
    }

    public final void LIZLLL() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkTaskQueue, queue size = ");
        sb.append(this.LJIIIZ.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTexturePresenter", StringBuilderCache.release(sb), 1);
        if (this.LJIIIZ.isEmpty()) {
            C1822560xQ3.LIZLLL(xrRtcLogger, "[xr_preview] XrFusionTexturePresenter", "taskQueue isEmpty and set isAnimating = false", null, 4);
            this.LJI = false;
            return;
        }
        while (this.LJIIIZ.size() > 0) {
            C1821050xNc c1821050xNcRemove = this.LJIIIZ.remove(0);
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkTaskQueue, currentTask = ");
            sb2.append(c1821050xNcRemove);
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] XrFusionTexturePresenter", StringBuilderCache.release(sb2), 1);
            int i = C1821290xO0.LIZ[c1821050xNcRemove.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5 && (c1821050xNcRemove.LIZIZ instanceof C1821370xO8)) {
                                this.LJI = true;
                                Object obj = c1821050xNcRemove.LIZIZ;
                                InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
                                if (interfaceC1821270xNy != null) {
                                    C1821370xO8 c1821370xO8 = (C1821370xO8) obj;
                                    interfaceC1821270xNy.LIZ(c1821370xO8.LIZ, c1821370xO8.LIZIZ);
                                }
                                LIZLLL();
                                return;
                            }
                        } else if (c1821050xNcRemove.LIZIZ instanceof C1821380xO9) {
                            this.LJI = true;
                            Object obj2 = c1821050xNcRemove.LIZIZ;
                            InterfaceC1821270xNy interfaceC1821270xNy2 = this.LJIIIIZZ;
                            if (interfaceC1821270xNy2 != null) {
                                C1821380xO9 c1821380xO9 = (C1821380xO9) obj2;
                                interfaceC1821270xNy2.LJI(c1821380xO9.LIZ, c1821380xO9.LIZIZ);
                            }
                            LIZLLL();
                            return;
                        }
                    } else if (c1821050xNcRemove.LIZIZ instanceof C1821340xO5) {
                        this.LJI = true;
                        Object obj3 = c1821050xNcRemove.LIZIZ;
                        InterfaceC1821270xNy interfaceC1821270xNy3 = this.LJIIIIZZ;
                        if (interfaceC1821270xNy3 != null) {
                            C1821340xO5 c1821340xO5 = (C1821340xO5) obj3;
                            interfaceC1821270xNy3.LJ(c1821340xO5.LIZ, c1821340xO5.LIZIZ, c1821340xO5.LIZJ, c1821340xO5.LIZLLL, null);
                        }
                        LIZLLL();
                        return;
                    }
                } else if (c1821050xNcRemove.LIZIZ instanceof C1821410xOC) {
                    this.LJI = true;
                    LJIJJLI(((C1821410xOC) c1821050xNcRemove.LIZIZ).LIZ);
                    return;
                }
            } else if (c1821050xNcRemove.LIZIZ instanceof C1821350xO6) {
                this.LJI = true;
                C1821350xO6 c1821350xO6 = (C1821350xO6) c1821050xNcRemove.LIZIZ;
                LIZIZ(c1821350xO6.LIZ, c1821350xO6.LIZIZ);
                return;
            }
        }
        if (this.LJIIIZ.isEmpty()) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "[xr_preview] XrFusionTexturePresenter", "taskQueue isEmpty and set isAnimating = false", null, 4);
            this.LJI = false;
        }
    }

    public final void LJIJI() {
        XrChatMsgPresenter xrChatMsgPresenterLJIIL;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        XrRingToneInfo xrRingToneInfo;
        this.LJ.clear();
        XrDispatcherHolder xrDispatcherHolder = this.LJII;
        XrCallingSceneDispatcher xrCallingSceneDispatcher = xrDispatcherHolder.LIZJ;
        if (xrCallingSceneDispatcher != null) {
            xrCallingSceneDispatcher.f = null;
            final SingleMemberDisplayDelegate singleMemberDisplayDelegate = xrCallingSceneDispatcher.i.LIZJ;
            if (singleMemberDisplayDelegate != null) {
                C1822620xQ9.LIZLLL(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate$release$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        SingleMemberDisplayDelegate singleMemberDisplayDelegate2 = singleMemberDisplayDelegate;
                        C1821610xOW c1821610xOW = singleMemberDisplayDelegate2.l;
                        if (c1821610xOW != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1821610xOW);
                        }
                        C1821610xOW c1821610xOW2 = singleMemberDisplayDelegate2.f7392m;
                        if (c1821610xOW2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1821610xOW2);
                        }
                        C1821610xOW c1821610xOW3 = singleMemberDisplayDelegate2.l;
                        if (c1821610xOW3 != null) {
                            c1821610xOW3.setOnMoveGestureListener(null);
                        }
                        C1821610xOW c1821610xOW4 = singleMemberDisplayDelegate2.f7392m;
                        if (c1821610xOW4 != null) {
                            c1821610xOW4.setOnMoveGestureListener(null);
                        }
                        C1821610xOW c1821610xOW5 = singleMemberDisplayDelegate2.l;
                        if (c1821610xOW5 != null) {
                            c1821610xOW5.setScaleY(1.0f);
                        }
                        C1821610xOW c1821610xOW6 = singleMemberDisplayDelegate2.f7392m;
                        if (c1821610xOW6 != null) {
                            c1821610xOW6.setScaleY(1.0f);
                        }
                        C1821610xOW c1821610xOW7 = singleMemberDisplayDelegate2.l;
                        if (c1821610xOW7 != null) {
                            c1821610xOW7.setTranslationY(0.0f);
                        }
                        C1821610xOW c1821610xOW8 = singleMemberDisplayDelegate2.f7392m;
                        if (c1821610xOW8 != null) {
                            c1821610xOW8.setTranslationY(0.0f);
                        }
                        TextView textView = singleMemberDisplayDelegate2.f;
                        if (textView != null) {
                            textView.setVisibility(8);
                        }
                        View view = singleMemberDisplayDelegate2.e;
                        if (view != null) {
                            view.setAlpha(0.0f);
                        }
                        singleMemberDisplayDelegate2.f7393t = null;
                        singleMemberDisplayDelegate2.u = null;
                        SingleMemberDisplayDelegate singleMemberDisplayDelegate3 = singleMemberDisplayDelegate;
                        singleMemberDisplayDelegate3.g.removeObserver(singleMemberDisplayDelegate3.q);
                        return Unit.INSTANCE;
                    }
                });
                if (XrUseSurfaceViewExp.LIZ()) {
                    C1818670xJm.LIZJ(singleMemberDisplayDelegate.n.LJFF);
                }
            }
            XrRoomInfo xrRoomInfo = xrCallingSceneDispatcher.d;
            if (xrRoomInfo != null && (xrRingToneInfo = xrRoomInfo.LJII) != null) {
                xrRingToneInfo.d.remove(xrCallingSceneDispatcher);
            }
        }
        XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher = xrDispatcherHolder.LIZLLL;
        if (xrFeedShareSceneDispatcher != null) {
            xrFeedShareSceneDispatcher.l.LIZIZ();
            xrFeedShareSceneDispatcher.g = false;
        }
        XrVoipFloatWindowSceneDispatcher xrVoipFloatWindowSceneDispatcher = xrDispatcherHolder.LJ;
        if (xrVoipFloatWindowSceneDispatcher != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(xrVoipFloatWindowSceneDispatcher.b, xrVoipFloatWindowSceneDispatcher.e);
            xrVoipFloatWindowSceneDispatcher.LJIJ().getClass();
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "[xr_preview] XrVoipFloatWindowDelegate", BuildConfig.BUILD_TYPE, 1);
            final SingleMemberDisplayDelegate singleMemberDisplayDelegateLJIJJ = xrVoipFloatWindowSceneDispatcher.LJIJJ();
            singleMemberDisplayDelegateLJIJJ.getClass();
            C1822620xQ9.LIZLLL(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.SingleMemberDisplayDelegate$release$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    SingleMemberDisplayDelegate singleMemberDisplayDelegate2 = singleMemberDisplayDelegateLJIJJ;
                    C1821610xOW c1821610xOW = singleMemberDisplayDelegate2.l;
                    if (c1821610xOW != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1821610xOW);
                    }
                    C1821610xOW c1821610xOW2 = singleMemberDisplayDelegate2.f7392m;
                    if (c1821610xOW2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1821610xOW2);
                    }
                    C1821610xOW c1821610xOW3 = singleMemberDisplayDelegate2.l;
                    if (c1821610xOW3 != null) {
                        c1821610xOW3.setOnMoveGestureListener(null);
                    }
                    C1821610xOW c1821610xOW4 = singleMemberDisplayDelegate2.f7392m;
                    if (c1821610xOW4 != null) {
                        c1821610xOW4.setOnMoveGestureListener(null);
                    }
                    C1821610xOW c1821610xOW5 = singleMemberDisplayDelegate2.l;
                    if (c1821610xOW5 != null) {
                        c1821610xOW5.setScaleY(1.0f);
                    }
                    C1821610xOW c1821610xOW6 = singleMemberDisplayDelegate2.f7392m;
                    if (c1821610xOW6 != null) {
                        c1821610xOW6.setScaleY(1.0f);
                    }
                    C1821610xOW c1821610xOW7 = singleMemberDisplayDelegate2.l;
                    if (c1821610xOW7 != null) {
                        c1821610xOW7.setTranslationY(0.0f);
                    }
                    C1821610xOW c1821610xOW8 = singleMemberDisplayDelegate2.f7392m;
                    if (c1821610xOW8 != null) {
                        c1821610xOW8.setTranslationY(0.0f);
                    }
                    TextView textView = singleMemberDisplayDelegate2.f;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    View view = singleMemberDisplayDelegate2.e;
                    if (view != null) {
                        view.setAlpha(0.0f);
                    }
                    singleMemberDisplayDelegate2.f7393t = null;
                    singleMemberDisplayDelegate2.u = null;
                    SingleMemberDisplayDelegate singleMemberDisplayDelegate3 = singleMemberDisplayDelegateLJIJJ;
                    singleMemberDisplayDelegate3.g.removeObserver(singleMemberDisplayDelegate3.q);
                    return Unit.INSTANCE;
                }
            });
            if (XrUseSurfaceViewExp.LIZ()) {
                C1818670xJm.LIZJ(singleMemberDisplayDelegateLJIJJ.n.LJFF);
            }
            xrVoipFloatWindowSceneDispatcher.y = null;
        }
        XrFeedShareFloatWindowSceneDispatcher xrFeedShareFloatWindowSceneDispatcher = xrDispatcherHolder.LJFF;
        if (xrFeedShareFloatWindowSceneDispatcher != null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            xrRtcLogger.LJI("[xr_preview] XrFeedShareFloatWindowSceneDispatcher", BuildConfig.BUILD_TYPE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(xrFeedShareFloatWindowSceneDispatcher.b, xrFeedShareFloatWindowSceneDispatcher.LJIJ());
            if (xrFeedShareFloatWindowSceneDispatcher.f7395t != null) {
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareFloatWindowDelegate", BuildConfig.BUILD_TYPE, 1);
            }
            XrRoomInfo xrRoomInfo2 = xrFeedShareFloatWindowSceneDispatcher.d;
            if (xrRoomInfo2 != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo2.LJIIIZ()) != null) {
                xrCollectDeviceManagerLJIIIZ.LJI(xrFeedShareFloatWindowSceneDispatcher.w);
            }
            xrFeedShareFloatWindowSceneDispatcher.r = true;
            XrRoomInfo xrRoomInfo3 = xrFeedShareFloatWindowSceneDispatcher.d;
            if (xrRoomInfo3 != null && (xrChatMsgPresenterLJIIL = xrRoomInfo3.LJIIL()) != null) {
                xrChatMsgPresenterLJIIL.LIZIZ.remove("XrFeedShareFloatWindowSceneDispatcher");
                xrChatMsgPresenterLJIIL.LIZJ.clear();
            }
            xrFeedShareFloatWindowSceneDispatcher.s = null;
        }
        this.LJFF = null;
    }

    public final void LJIILLIIL(C1811190x7i changes) {
        Intrinsics.checkNotNullParameter(changes, "changes");
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy != null) {
            interfaceC1821270xNy.LJIIIIZZ(changes);
        }
    }

    public final void LJJ(C1818100xIr c1818100xIr) {
        this.LJFF = c1818100xIr;
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy != null) {
            interfaceC1821270xNy.LJIIIZ(c1818100xIr);
        }
    }

    public final void LIZJ(Boolean bool) {
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy instanceof XrFeedShareFloatWindowSceneDispatcher) {
            Intrinsics.checkNotNull(interfaceC1821270xNy, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher");
            ((XrFeedShareFloatWindowSceneDispatcher) interfaceC1821270xNy).LJIIJ(bool);
        }
    }

    public final void LJIIL(XrAvCallActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1822620xQ9.LJFF(1500L, new ALambdaS561S0200000_36(this, context, 63));
    }

    public final void LJIL(boolean z) {
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy instanceof XrFeedShareFloatWindowSceneDispatcher) {
            Intrinsics.checkNotNull(interfaceC1821270xNy, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.XrFeedShareFloatWindowSceneDispatcher");
            XrFeedShareFloatWindowSceneDispatcher xrFeedShareFloatWindowSceneDispatcher = (XrFeedShareFloatWindowSceneDispatcher) interfaceC1821270xNy;
            if (z) {
                LinearLayout linearLayout = xrFeedShareFloatWindowSceneDispatcher.j;
                if (linearLayout != null) {
                    C1822360xPj.LJI(linearLayout);
                    return;
                }
                return;
            }
            LinearLayout linearLayout2 = xrFeedShareFloatWindowSceneDispatcher.j;
            if (linearLayout2 == null) {
                return;
            }
            C1822360xPj.LJFF(linearLayout2);
        }
    }

    public final void LJIILIIL(List<C1821510xOM> memberList) {
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMemberDisplayView NewScene 6 cells, memberList.size = ");
        sb.append(memberList);
        sb.append(", currentSceneDispatcher=");
        sb.append(this.LJIIIIZZ);
        xrRtcLogger.LJI("[xr_preview] XrFusionTexturePresenter_avCallcost_liukeang", StringBuilderCache.release(sb));
        this.LJ.clear();
        this.LJ.addAll(memberList);
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy != null) {
            interfaceC1821270xNy.LJFF(memberList);
        }
    }

    public final void LJIILL(boolean z) {
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy instanceof XrFeedShareSceneDispatcher) {
            Intrinsics.checkNotNull(interfaceC1821270xNy, "null cannot be cast to non-null type com.bytedance.android.xr.fusion.view.XrFeedShareSceneDispatcher");
            XrFeedShareSceneDispatcher xrFeedShareSceneDispatcher = (XrFeedShareSceneDispatcher) interfaceC1821270xNy;
            if (z) {
                xrFeedShareSceneDispatcher.b.setVisibility(8);
                int size = xrFeedShareSceneDispatcher.d.size();
                for (int i = 0; i < size; i++) {
                    View childAt = xrFeedShareSceneDispatcher.b.getChildAt(i);
                    Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.bytedance.android.xr.group.commonpreview.FeedShareMemberInfoDisplayView");
                    C10XR mChatMsgBubbleView = ((FeedShareMemberInfoDisplayView) childAt).getMChatMsgBubbleView();
                    if (mChatMsgBubbleView != null) {
                        mChatMsgBubbleView.LIZLLL();
                    }
                }
                return;
            }
            xrFeedShareSceneDispatcher.b.setVisibility(0);
        }
    }

    public final void LJIJJ(final long j) {
        boolean z;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMember, imUid = ");
        sb.append(j);
        sb.append(", addTask = ");
        if (!this.LJI && !(!this.LJIIIZ.isEmpty())) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append(", isAnimating: ");
        sb.append(this.LJI);
        sb.append(", taskQueue: ");
        sb.append(this.LJIIIZ.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTexturePresenter", StringBuilderCache.release(sb), 1);
        if (!this.LJI && !(!this.LJIIIZ.isEmpty())) {
            if (this.LJIIIZ.isEmpty()) {
                this.LJI = true;
                C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter$removeMember$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        this.this$0.LJIJJLI(j);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        this.LJIIIZ.add(new C1821050xNc(TaskType.DELETE, new C1821410xOC(j)));
    }

    public final void LJIJJLI(long j) {
        C1821510xOM next;
        CallerState callerState;
        CopyOnWriteArrayList<C1821510xOM> copyOnWriteArrayList = this.LJ;
        ArrayList arrayList = new ArrayList();
        Iterator<C1821510xOM> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C1821510xOM next2 = it.next();
            if (next2.LIZ == j) {
                arrayList.add(next2);
            }
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMemberTask1 toRemove toRemove: ");
        sb.append(arrayList);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTexturePresenter", StringBuilderCache.release(sb), 1);
        if (arrayList.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("removeMemberTask2 toRemove toRemove: ");
            sb2.append(arrayList);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTexturePresenter", StringBuilderCache.release(sb2), 1);
            LIZLLL();
            return;
        }
        int size = this.LJ.size();
        Iterator<C1821510xOM> it2 = this.LJ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (next.LIZ == XrUserManager.LIZJ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1821510xOM c1821510xOM = next;
        if (c1821510xOM != null) {
            callerState = c1821510xOM.LIZLLL;
        } else {
            callerState = null;
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("removeMemberTask currentMemberSize: ");
        sb3.append(size);
        sb3.append(", currentState: ");
        sb3.append(callerState);
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] XrFusionTexturePresenter", StringBuilderCache.release(sb3), 1);
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy == null) {
            return;
        }
        interfaceC1821270xNy.LIZLLL(j, new XrFusionTexturePresenter$removeMemberTask$1(this, j));
    }

    public final void LJIIZILJ(int i, long j) {
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy != null) {
            interfaceC1821270xNy.LIZJ(i, j);
        }
    }

    public final synchronized void LIZIZ(Integer num, C1821510xOM c1821510xOM) {
        CopyOnWriteArrayList<C1821510xOM> copyOnWriteArrayList = this.LJ;
        ArrayList arrayList = new ArrayList();
        Iterator<C1821510xOM> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C1821510xOM next = it.next();
            if (next.LIZ == c1821510xOM.LIZ) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            LIZLLL();
        } else {
            int size = this.LJ.size();
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addMemberTask currentMemberSize: ");
            sb.append(size);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTexturePresenter", StringBuilderCache.release(sb), 1);
            InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
            if (interfaceC1821270xNy != null) {
                interfaceC1821270xNy.LIZIZ(num, c1821510xOM, new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter$addMemberTask$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        this.this$0.LIZLLL();
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    public final void LJIJ(final long j, final CameraState status) {
        boolean z;
        Intrinsics.checkNotNullParameter(status, "status");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onParticipantCameraStateChanged uid = ");
        sb.append(j);
        sb.append(", status = ");
        sb.append(status);
        sb.append(", addTask = ");
        if (!this.LJI && !(!this.LJIIIZ.isEmpty())) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append(", isAnimating = ");
        sb.append(this.LJI);
        C1822560xQ3.LIZLLL(xrRtcLogger, "[xr_preview] XrFusionTexturePresenter", StringBuilderCache.release(sb), null, 4);
        if (!this.LJI && !(!this.LJIIIZ.isEmpty())) {
            C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter$onParticipantCameraStateChanged$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    InterfaceC1821270xNy interfaceC1821270xNy = this.this$0.LJIIIIZZ;
                    if (interfaceC1821270xNy != null) {
                        interfaceC1821270xNy.LIZ(j, status);
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            this.LJIIIZ.add(new C1821050xNc(TaskType.UPDATE_CAMERA_STATE, new C1821370xO8(j, status)));
        }
    }

    public final void LJJII(final long j, final RecordState status) {
        Intrinsics.checkNotNullParameter(status, "status");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append(": ");
        sb.append(j);
        sb.append(" ---- ");
        sb.append(status);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTexturePresenter", StringBuilderCache.release(sb), 1);
        if (!this.LJI && !(!this.LJIIIZ.isEmpty())) {
            C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter$updateRecordStatus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    InterfaceC1821270xNy interfaceC1821270xNy = this.this$0.LJIIIIZZ;
                    if (interfaceC1821270xNy != null) {
                        interfaceC1821270xNy.LJI(j, status);
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            this.LJIIIZ.add(new C1821050xNc(TaskType.UPDATE_RECORD_STATE, new C1821380xO9(j, status)));
        }
    }

    public final void LIZ(final Integer num, final C1821510xOM callerModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(callerModel, "callerModel");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMember, ");
        sb.append(callerModel);
        sb.append(", isAnimating = ");
        sb.append(this.LJI);
        sb.append(", addTask = ");
        if (!this.LJI && !(!this.LJIIIZ.isEmpty())) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append(", isAnimating: ");
        sb.append(this.LJI);
        sb.append(", taskQueue: ");
        sb.append(this.LJIIIZ.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTexturePresenter", StringBuilderCache.release(sb), 1);
        if (!this.LJI && !(!this.LJIIIZ.isEmpty())) {
            if (this.LJIIIZ.isEmpty()) {
                this.LJI = true;
                C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter$addMember$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        this.this$0.LIZIZ(num, callerModel);
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        this.LJIIIZ.add(new C1821050xNc(TaskType.ADD, new C1821350xO6(num, callerModel)));
    }

    public XrFusionTexturePresenter(Context context, XrRoomInfo xrRoomInfo, XrSceneEnum currentScene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentScene, "currentScene");
        this.LIZ = context;
        this.LIZIZ = xrRoomInfo;
        this.LIZJ = currentScene;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<ViewGroup>() { // from class: com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter$rootView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ViewGroup invoke() {
                C1828640xZr c1828640xZr = XrPageZoomLargeExp.LIZ;
                View viewInflate = LayoutInflater.from(XrPageZoomLargeExp.LIZIZ(this.this$0.LIZ)).inflate(R.layout.__res_0x7f0d4542, (ViewGroup) null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                return (ViewGroup) viewInflate;
            }
        });
        this.LJ = new CopyOnWriteArrayList<>();
        XrDispatcherHolder xrDispatcherHolder = new XrDispatcherHolder();
        this.LJII = xrDispatcherHolder;
        this.LJIIIIZZ = xrDispatcherHolder.LIZIZ();
        this.LJIIIZ = new CopyOnWriteArrayList<>();
    }

    public final void LJJIFFI(final long j, final CallerState status, final C1828450xZY c1828450xZY, final ModelUpdateReason modelUpdateReason) {
        boolean z;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(modelUpdateReason, "modelUpdateReason");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onParticipantStatusChange, ");
        sb.append(j);
        sb.append(": ");
        sb.append(j);
        sb.append(" ---- ");
        sb.append(status);
        sb.append(", addTask = ");
        if (!this.LJI && !(!this.LJIIIZ.isEmpty())) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTexturePresenter", StringBuilderCache.release(sb), 1);
        if (!this.LJI && !(!this.LJIIIZ.isEmpty())) {
            C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter$updateCallerStatus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    InterfaceC1821270xNy interfaceC1821270xNy = this.this$0.LJIIIIZZ;
                    if (interfaceC1821270xNy != null) {
                        interfaceC1821270xNy.LJ(j, status, c1828450xZY, modelUpdateReason, null);
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            this.LJIIIZ.add(new C1821050xNc(TaskType.UPDATE_CALLER_STATE, new C1821340xO5(j, status, c1828450xZY, modelUpdateReason)));
        }
    }

    public final void LJJI(XrSceneEnum newScene, XrSceneEnum xrSceneEnum, boolean z, Function1<? super Boolean, Unit> result) {
        Intrinsics.checkNotNullParameter(newScene, "newScene");
        Intrinsics.checkNotNullParameter(result, "result");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchScene, supposeCurrentScene=");
        sb.append(xrSceneEnum);
        sb.append(", currentScene = ");
        sb.append(this.LIZJ);
        sb.append(", newScene=");
        sb.append(newScene);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFusionTexturePresenter", StringBuilderCache.release(sb), 1);
        if (xrSceneEnum != null && this.LIZJ != xrSceneEnum) {
            result.invoke(Boolean.FALSE);
            return;
        }
        if (newScene == this.LIZJ && !z) {
            result.invoke(Boolean.FALSE);
            return;
        }
        InterfaceC1821270xNy interfaceC1821270xNy = this.LJIIIIZZ;
        if (interfaceC1821270xNy == null) {
            result.invoke(Boolean.FALSE);
            return;
        }
        this.LIZJ = newScene;
        InterfaceC1821270xNy interfaceC1821270xNyLIZIZ = this.LJII.LIZIZ();
        this.LJIIIIZZ = interfaceC1821270xNyLIZIZ;
        if (interfaceC1821270xNyLIZIZ == null) {
            result.invoke(Boolean.FALSE);
            return;
        }
        result.invoke(Boolean.TRUE);
        if (!Intrinsics.areEqual(interfaceC1821270xNy, interfaceC1821270xNyLIZIZ) || z) {
            interfaceC1821270xNy.LJIIIZ(null);
            interfaceC1821270xNy.onDetach();
            interfaceC1821270xNyLIZIZ.LJIIIZ(this.LJFF);
            interfaceC1821270xNyLIZIZ.onAttach();
        }
    }
}
