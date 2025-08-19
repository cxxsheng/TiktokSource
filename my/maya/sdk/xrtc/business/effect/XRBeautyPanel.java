package my.maya.sdk.xrtc.business.effect;

import X.AbstractC1394320mHL;
import X.AbstractC1394380mHR;
import X.C1393100mFN;
import X.C1393390mFq;
import X.C1394400mHT;
import X.C1394460mHZ;
import X.C1814570xDA;
import X.C1815710xF0;
import X.InterfaceC1815200xEB;
import android.view.ViewGroup;
import com.bytedance.android.xferrari.effect.api.IXQBeautyApi;
import com.bytedance.android.xr.business.floatwindow.XrtcFloatWindowDowngradeHelper;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.settings.XrEffectConfigFetchImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautyContentViewConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS481S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class XRBeautyPanel extends AbstractC1394320mHL {
    public final ViewGroup LJIILJJIL;
    public final InterfaceC1815200xEB LJIILL;
    public final boolean LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;

    @Override // X.AbstractC1394320mHL
    public final void LJ() {
    }

    static {
        new Object() { // from class: X.0mHV
        };
    }

    @Override // X.AbstractC1394320mHL
    public final AbstractC1394380mHR LJFF() {
        return (AbstractC1394380mHR) this.LJIJ.getValue();
    }

    @Override // X.AbstractC1394320mHL
    public final int LIZJ() {
        IXQBeautyApi iXQBeautyApiLIZJ;
        Integer numValueOf;
        IXQBeautyApi iXQBeautyApiLIZJ2;
        C1394460mHZ.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XQBeautyPerformanceConfig, enableRemoveEyeMakeup， getImpl = ");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IXQBeautyApi.class, false);
        if (serviceFromMap != null) {
            iXQBeautyApiLIZJ = (IXQBeautyApi) serviceFromMap;
        } else {
            iXQBeautyApiLIZJ = XrEffectConfigFetchImpl.LIZJ();
        }
        if (iXQBeautyApiLIZJ != null) {
            numValueOf = Integer.valueOf(iXQBeautyApiLIZJ.LIZIZ());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1814570xDA.LIZIZ("XQ_Toolline", StringBuilderCache.release(sb));
        Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IXQBeautyApi.class, false);
        if (serviceFromMap2 != null) {
            iXQBeautyApiLIZJ2 = (IXQBeautyApi) serviceFromMap2;
        } else {
            iXQBeautyApiLIZJ2 = XrEffectConfigFetchImpl.LIZJ();
        }
        if (iXQBeautyApiLIZJ2 == null) {
            return 0;
        }
        return iXQBeautyApiLIZJ2.LIZIZ();
    }

    public final void LJIIIZ() {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRBeautyPanel # release, needCloseBeautyResInFloatWindow=");
        Lazy lazy = XrtcFloatWindowDowngradeHelper.LIZJ;
        sb.append(((Boolean) lazy.getValue()).booleanValue());
        xrRtcLogger.LJI("XQ_Toolline", StringBuilderCache.release(sb));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            LIZ();
        }
        C1393390mFq c1393390mFq = (C1393390mFq) this.LJIIIZ.getValue();
        if (c1393390mFq != null) {
            c1393390mFq.LIZ.release();
        }
        LJFF().LJ();
    }

    @Override // X.AbstractC1394320mHL
    public final BeautyCategoryGender LIZLLL(int i) {
        LJFF().getClass();
        if (i != 0) {
            if (i != 1) {
                return BeautyCategoryGender.ALL;
            }
            return BeautyCategoryGender.FEMALE;
        }
        return BeautyCategoryGender.MALE;
    }

    @Override // X.AbstractC1394320mHL
    public final void LIZIZ(C1393100mFN configBuilder) {
        Intrinsics.checkNotNullParameter(configBuilder, "configBuilder");
        if (this.LJIILLIIL) {
            configBuilder.LJI.LIZLLL = R.color.__res_0x7f061bec;
            configBuilder.LJ.LJIIIIZZ = R.color.__res_0x7f061c03;
            XRBeautyPanel$customizeBeautyPanelConfigure$1$1 contentViewConfigBuilder = (XRBeautyPanel$customizeBeautyPanelConfigure$1$1) new Function1<BeautyContentViewConfig, Unit>() { // from class: my.maya.sdk.xrtc.business.effect.XRBeautyPanel$customizeBeautyPanelConfigure$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BeautyContentViewConfig beautyContentViewConfig) {
                    BeautyContentViewConfig it = beautyContentViewConfig;
                    Intrinsics.checkNotNullParameter(it, "it");
                    AFLambdaS481S0000000_20 aFLambdaS481S0000000_20 = AFLambdaS481S0000000_20.get$arr$(12);
                    it.getClass();
                    Intrinsics.checkNotNullParameter(aFLambdaS481S0000000_20, "<set-?>");
                    it.LIZIZ = aFLambdaS481S0000000_20;
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(contentViewConfigBuilder, "contentViewConfigBuilder");
            contentViewConfigBuilder.invoke(configBuilder.LIZLLL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    @Override // X.AbstractC1394320mHL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.lang.String r9) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r0 = "effectName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            kotlin.Lazy r0 = r8.LJIIZILJ
            java.lang.Object r7 = r0.getValue()
            com.bytedance.android.xr.group.room.XrRoomInfo r7 = (com.bytedance.android.xr.group.room.XrRoomInfo) r7
            if (r7 != 0) goto L10
            return
        L10:
            java.lang.String r0 = X.C1817500xHt.LIZ
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r7.LIZJ
            r6 = 1
            if (r0 == 0) goto L57
            java.lang.Long r0 = r0.getFromImUid()
            long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            if (r0 == 0) goto L57
            long r1 = r0.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L57
            r0 = 1
        L2a:
            java.lang.String r3 = "0"
            java.lang.String r5 = "1"
            if (r0 == 0) goto L55
            r2 = r5
        L31:
            X.0xDq r0 = r7.LJJIIZ
            if (r0 == 0) goto L3c
            boolean r0 = r0.LJFF()
            if (r0 != r6) goto L3c
            r3 = r5
        L3c:
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r7.LIZJ
            if (r0 == 0) goto L52
            java.lang.Boolean r0 = r0.isGroup()
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L52
            java.lang.String r1 = "personal"
        L4c:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            goto L59
        L52:
            java.lang.String r1 = "group"
            goto L4c
        L55:
            r2 = r3
            goto L31
        L57:
            r0 = 0
            goto L2a
        L59:
            java.lang.String r0 = "icon_name"
            r4.put(r0, r9)     // Catch: org.json.JSONException -> L6e
            java.lang.String r0 = "is_answer"
            r4.put(r0, r3)     // Catch: org.json.JSONException -> L6e
            java.lang.String r0 = "is_host"
            r4.put(r0, r2)     // Catch: org.json.JSONException -> L6e
            java.lang.String r0 = "chat_type"
            r4.put(r0, r1)     // Catch: org.json.JSONException -> L6e
            goto L78
        L6e:
            r3 = move-exception
            java.lang.String r2 = "org/json/JSONException"
            java.lang.String r1 = "c.b.a.x.bu.ev.xr"
            java.lang.String r0 = "lvicalclbeae"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
        L78:
            java.lang.String r0 = "video_call_click_beauty"
            X.C1817500xHt.LJJIIZI(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: my.maya.sdk.xrtc.business.effect.XRBeautyPanel.LJII(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[PHI: r3
      0x003f: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:16:0x0034, B:18:0x003a, B:20:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055 A[PHI: r3
      0x0055: PHI (r3v1 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String), (r3v4 java.lang.String), (r3v5 java.lang.String) binds: [B:14:0x0030, B:22:0x0041, B:24:0x004b, B:20:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    @Override // X.AbstractC1394320mHL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r9) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r0 = "tabName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            kotlin.Lazy r0 = r8.LJIIZILJ
            java.lang.Object r7 = r0.getValue()
            com.bytedance.android.xr.group.room.XrRoomInfo r7 = (com.bytedance.android.xr.group.room.XrRoomInfo) r7
            java.lang.String r0 = X.C1817500xHt.LIZ
            r6 = 1
            if (r7 == 0) goto L5a
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r7.LIZJ
            if (r0 == 0) goto L5a
            java.lang.Long r0 = r0.getFromImUid()
            long r3 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            if (r0 == 0) goto L5a
            long r1 = r0.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L5a
            r0 = 1
        L29:
            java.lang.String r3 = "0"
            java.lang.String r5 = "1"
            if (r0 == 0) goto L58
            r2 = r5
        L30:
            if (r7 == 0) goto L55
            X.0xDq r0 = r7.LJJIIZ
            if (r0 == 0) goto L3f
            boolean r0 = r0.LJFF()
            if (r0 != r6) goto L3f
            r3 = r5
            if (r7 == 0) goto L55
        L3f:
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r7.LIZJ
            if (r0 == 0) goto L55
            java.lang.Boolean r0 = r0.isGroup()
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L55
            java.lang.String r1 = "personal"
        L4f:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            goto L5c
        L55:
            java.lang.String r1 = "group"
            goto L4f
        L58:
            r2 = r3
            goto L30
        L5a:
            r0 = 0
            goto L29
        L5c:
            java.lang.String r0 = "Search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)     // Catch: org.json.JSONException -> L7b
            if (r0 == 0) goto L66
            java.lang.String r9 = "搜索"
        L66:
            java.lang.String r0 = "tab_name"
            r4.put(r0, r9)     // Catch: org.json.JSONException -> L7b
            java.lang.String r0 = "is_answer"
            r4.put(r0, r3)     // Catch: org.json.JSONException -> L7b
            java.lang.String r0 = "is_host"
            r4.put(r0, r2)     // Catch: org.json.JSONException -> L7b
            java.lang.String r0 = "chat_type"
            r4.put(r0, r1)     // Catch: org.json.JSONException -> L7b
            goto L85
        L7b:
            r3 = move-exception
            java.lang.String r2 = "org/json/JSONException"
            java.lang.String r1 = "c.b.a.x.bu.ev.xr"
            java.lang.String r0 = "lvicalclbeatabe"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
        L85:
            java.lang.String r0 = "video_call_enter_beauty_tab"
            X.C1817500xHt.LJJIIZI(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: my.maya.sdk.xrtc.business.effect.XRBeautyPanel.LJIIIIZZ(java.lang.String):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public XRBeautyPanel(XrAvCallActivity activity, ViewGroup panelViewGroup, int i) {
        InterfaceC1815200xEB xqKeva = C1815710xF0.LIZJ.LIZJ("xrtc");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(panelViewGroup, "panelViewGroup");
        Intrinsics.checkNotNullParameter(xqKeva, "xqKeva");
        super(activity, panelViewGroup, "dxmakeup", i, xqKeva);
        this.LJIILJJIL = panelViewGroup;
        this.LJIILL = xqKeva;
        this.LJIILLIIL = false;
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy((XRBeautyPanel$currentRoomInfo$2) new Function0<XrRoomInfo>() { // from class: my.maya.sdk.xrtc.business.effect.XRBeautyPanel$currentRoomInfo$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ XrRoomInfo invoke() {
                Lazy lazy = RoomInfoUtils.LIZ;
                return RoomInfoUtils.LIZ();
            }
        });
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new Function0<C1394400mHT>() { // from class: my.maya.sdk.xrtc.business.effect.XRBeautyPanel$xsEffectBeautyRes$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0mHT] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1394400mHT invoke() {
                return new AbstractC1394380mHR(this.this$0.LJIILL) { // from class: X.0mHT
                    public final InterfaceC1815200xEB LJFF;

                    @Override // X.AbstractC1394380mHR
                    public final void LJ() {
                    }

                    static {
                        new Object() { // from class: X.0mHW
                        };
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(kevaImpl);
                        Intrinsics.checkNotNullParameter(kevaImpl, "kevaImpl");
                        this.LJFF = kevaImpl;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC1394380mHR
                    public final List LJFF(int i2, List list) {
                        Intrinsics.checkNotNullParameter(list, "list");
                        C1394470mHa.LIZ.getClass();
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        for (Object obj : list) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("it = ");
                            sb.append(obj);
                            arrayList.add(StringBuilderCache.release(sb));
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            C1394390mHS c1394390mHS = (C1394390mHS) it.next();
                            c1394390mHS.LIZLLL = c1394390mHS.LIZIZ.getString(c1394390mHS.LJI(i2, false), "");
                            c1394390mHS.LIZIZ.getString(c1394390mHS.LIZJ(i2), "");
                            c1394390mHS.getClass();
                            c1394390mHS.LJFF = c1394390mHS.LIZIZ.getString(c1394390mHS.LJ(i2, false), "");
                            c1394390mHS.LJI = c1394390mHS.LIZIZ.getInt(c1394390mHS.LIZLLL(i2, false), -1);
                            String string = c1394390mHS.LIZIZ.getString(c1394390mHS.LJFF(i2, false), "");
                            try {
                                if (!StringsKt__StringsKt.isBlank(string)) {
                                    Iterator it2 = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"|"}, false, 0, 6, (Object) null).iterator();
                                    while (it2.hasNext()) {
                                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it2.next(), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                                        if (listSplit$default.size() == 2) {
                                            c1394390mHS.LJ.put(listSplit$default.get(0), Float.valueOf(Float.parseFloat((String) listSplit$default.get(1))));
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.xf.ef.ent1.xqb1", "initDataFromLocal$xrsdk_inner_api_release", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            arrayList2.add(c1394390mHS);
                        }
                        return arrayList2;
                    }
                };
            }
        });
    }
}
