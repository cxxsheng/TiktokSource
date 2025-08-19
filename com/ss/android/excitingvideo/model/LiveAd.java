package com.ss.android.excitingvideo.model;

import X.AbstractC21485718w0;
import X.C21484718vq;
import X.C21485518vy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.model.RawLive;
import com.ss.android.excitingvideo.model.data.onestop.ComponentType;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LiveAd extends VideoAd {
    public static final Companion Companion = new Companion();
    public String liveActionExtra;
    public C21484718vq liveRoom;
    public RawLive rawLive;
    public String rawLiveStr;

    @JvmStatic
    public static final boolean isLiveAdType(String str) {
        return Companion.isLiveAdType(str);
    }

    public final String getLiveActionExtra() {
        return this.liveActionExtra;
    }

    public final C21484718vq getLiveRoom() {
        return this.liveRoom;
    }

    public final RawLive getRawLive() {
        return this.rawLive;
    }

    public final String getRawLiveStr() {
        return this.rawLiveStr;
    }

    public LiveAd() {
        this(null);
    }

    public final boolean isDirectLive() {
        return Intrinsics.areEqual(this.type, "direct_live");
    }

    public final boolean isVideoLive() {
        return Intrinsics.areEqual(this.type, "video_live");
    }

    @Override // com.ss.android.excitingvideo.model.VideoAd, com.ss.android.excitingvideo.model.BaseAd
    public boolean isValid() {
        C21484718vq c21484718vq;
        if (!isIdValid() || !Companion.isLiveAdType(this.type) || (c21484718vq = this.liveRoom) == null || !c21484718vq.LJ()) {
            return false;
        }
        return true;
    }

    public final void setLiveActionExtra(String str) {
        this.liveActionExtra = str;
    }

    public final void setLiveRoom(C21484718vq c21484718vq) {
        this.liveRoom = c21484718vq;
    }

    public final void setRawLive(RawLive rawLive) {
        this.rawLive = rawLive;
    }

    public final void setRawLiveStr(String str) {
        this.rawLiveStr = str;
    }

    public LiveAd(JSONObject jSONObject) {
        super(jSONObject);
        C21485518vy c21485518vy = this.adParser;
        if (c21485518vy != null) {
            c21485518vy.LIZ(new AbstractC21485718w0<LiveAd>(this) { // from class: X.18w3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "ad");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC21485718w0
                public final void LIZ(C21485818w1 model) {
                    C21486618w9 c21486618w9LIZ;
                    boolean z;
                    String title;
                    C968830bD4 owner;
                    Intrinsics.checkNotNullParameter(model, "model");
                    C21487318wG c21487318wGLIZ = model.LIZ();
                    if (c21487318wGLIZ != null && (c21486618w9LIZ = c21487318wGLIZ.LIZ()) != null) {
                        ((LiveAd) this.LIZ).setLiveRoom(c21486618w9LIZ.LJIILL());
                        ((LiveAd) this.LIZ).setLiveActionExtra(c21486618w9LIZ.LJIILJJIL());
                        ((LiveAd) this.LIZ).setRawLive(c21486618w9LIZ.LJIL());
                        ((LiveAd) this.LIZ).setRawLiveStr(c21486618w9LIZ.LJJ());
                        BaseAd baseAd = (BaseAd) this.LIZ;
                        String strLJJIII = c21486618w9LIZ.LJJIII();
                        if (strLJJIII != null && strLJJIII.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        String strLIZ = null;
                        if (!z && !Intrinsics.areEqual(c21486618w9LIZ.LJJIII(), "live")) {
                            title = c21486618w9LIZ.LJJIII();
                        } else {
                            RawLive rawLiveLJIL = c21486618w9LIZ.LJIL();
                            if (rawLiveLJIL != null) {
                                title = rawLiveLJIL.getTitle();
                            } else {
                                title = null;
                            }
                        }
                        baseAd.title = title;
                        BaseAd baseAd2 = (BaseAd) this.LIZ;
                        String strLJJII = c21486618w9LIZ.LJJII();
                        if (strLJJII != null && strLJJII.length() != 0 && !Intrinsics.areEqual(c21486618w9LIZ.LJJII(), "live")) {
                            strLIZ = c21486618w9LIZ.LJJII();
                        } else {
                            RawLive rawLiveLJIL2 = c21486618w9LIZ.LJIL();
                            if (rawLiveLJIL2 != null && (owner = rawLiveLJIL2.getOwner()) != null) {
                                strLIZ = owner.LIZ();
                            }
                        }
                        baseAd2.source = strLIZ;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC21485718w0
                public final void LIZJ(C21486718wA model) {
                    boolean z;
                    String title;
                    C968830bD4 owner;
                    Intrinsics.checkNotNullParameter(model, "model");
                    ((LiveAd) this.LIZ).setLiveRoom(model.LJIILL());
                    ((LiveAd) this.LIZ).setLiveActionExtra(model.LJIILJJIL());
                    ((LiveAd) this.LIZ).setRawLive(model.LJIL());
                    ((LiveAd) this.LIZ).setRawLiveStr(model.LJJ());
                    BaseAd baseAd = (BaseAd) this.LIZ;
                    String strLJJIII = model.LJJIII();
                    if (strLJJIII != null && strLJJIII.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    String strLIZ = null;
                    if (!z && !Intrinsics.areEqual(model.LJJIII(), "live")) {
                        title = model.LJJIII();
                    } else {
                        RawLive rawLiveLJIL = model.LJIL();
                        if (rawLiveLJIL != null) {
                            title = rawLiveLJIL.getTitle();
                        } else {
                            title = null;
                        }
                    }
                    baseAd.title = title;
                    BaseAd baseAd2 = (BaseAd) this.LIZ;
                    String strLJJII = model.LJJII();
                    if (strLJJII != null && strLJJII.length() != 0 && !Intrinsics.areEqual(model.LJJII(), "live")) {
                        strLIZ = model.LJJII();
                    } else {
                        RawLive rawLiveLJIL2 = model.LJIL();
                        if (rawLiveLJIL2 != null && (owner = rawLiveLJIL2.getOwner()) != null) {
                            strLIZ = owner.LIZ();
                        }
                    }
                    baseAd2.source = strLIZ;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC21485718w0
                public final void LIZIZ(C21485918w2 model) {
                    Object obj;
                    StyleTemplate styleTemplateLJFF;
                    Map<String, ComponentData> componentDataMap;
                    ComponentData componentData;
                    Object objCreateFailure;
                    StyleTemplate styleTemplateLJFF2;
                    Map<String, ComponentData> componentDataMap2;
                    ComponentData componentData2;
                    Object objCreateFailure2;
                    Intrinsics.checkNotNullParameter(model, "model");
                    ComponentType componentType = (ComponentType) C21486518w8.class.getAnnotation(ComponentType.class);
                    Object obj2 = null;
                    if (componentType != null && (styleTemplateLJFF2 = model.LJFF()) != null && (componentDataMap2 = styleTemplateLJFF2.getComponentDataMap()) != null && (componentData2 = componentDataMap2.get(componentType.type())) != null) {
                        if (componentData2.getDataModel() != null) {
                            Object dataModel = componentData2.getDataModel();
                            if (!(dataModel instanceof C21486518w8)) {
                                dataModel = null;
                            }
                            obj = (C21486518w8) dataModel;
                        } else {
                            try {
                                objCreateFailure2 = (InterfaceC891803Tt) new Gson().fromJson(componentData2.getData(), new TypeToken<C21486518w8>() { // from class: X.18wK
                                }.getType());
                                Result.m1866constructorimpl(objCreateFailure2);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.exc.mo.LiveAdParser", "parserOneStopAd", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                            if (thM1869exceptionOrNullimpl != null) {
                                RewardLogUtils.error("OneStopAdModel getDecodedDataModel for " + C21486518w8.class + " error.", thM1869exceptionOrNullimpl);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                objCreateFailure2 = null;
                            }
                            obj = (InterfaceC891803Tt) objCreateFailure2;
                            componentData2.setDataModel(obj);
                        }
                    } else {
                        obj = null;
                    }
                    C21486518w8 c21486518w8 = (C21486518w8) obj;
                    ComponentType componentType2 = (ComponentType) C21487018wD.class.getAnnotation(ComponentType.class);
                    if (componentType2 != null && (styleTemplateLJFF = model.LJFF()) != null && (componentDataMap = styleTemplateLJFF.getComponentDataMap()) != null && (componentData = componentDataMap.get(componentType2.type())) != null) {
                        if (componentData.getDataModel() != null) {
                            Object dataModel2 = componentData.getDataModel();
                            if (dataModel2 instanceof C21487018wD) {
                                obj2 = dataModel2;
                            }
                            obj2 = (C21487018wD) obj2;
                        } else {
                            try {
                                objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<C21487018wD>() { // from class: X.18wM
                                }.getType());
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.exc.mo.LiveAdParser", "parserOneStopAd", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl2 != null) {
                                RewardLogUtils.error("OneStopAdModel getDecodedDataModel for " + C21487018wD.class + " error.", thM1869exceptionOrNullimpl2);
                            }
                            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                obj2 = objCreateFailure;
                            }
                            obj2 = (InterfaceC891803Tt) obj2;
                            componentData.setDataModel(obj2);
                        }
                    }
                    C21487018wD c21487018wD = (C21487018wD) obj2;
                    if (c21487018wD != null) {
                        ((LiveAd) this.LIZ).setLiveRoom(c21487018wD.LIZIZ());
                        ((LiveAd) this.LIZ).setLiveActionExtra(c21487018wD.LIZ());
                        ((LiveAd) this.LIZ).setRawLive(c21487018wD.LIZJ());
                        ((LiveAd) this.LIZ).setRawLiveStr(c21487018wD.LIZLLL());
                        return;
                    }
                    if (c21486518w8 == null) {
                        return;
                    }
                    ((LiveAd) this.LIZ).setLiveRoom(c21486518w8.LIZLLL());
                    ((LiveAd) this.LIZ).setLiveActionExtra(c21486518w8.LIZJ());
                    ((LiveAd) this.LIZ).setRawLive(c21486518w8.LJ());
                    ((LiveAd) this.LIZ).setRawLiveStr(c21486518w8.LJFF());
                }
            });
        }
    }

    public static final class Companion {
        @JvmStatic
        public final boolean isLiveAdType(String str) {
            if (!Intrinsics.areEqual(str, "direct_live") && !Intrinsics.areEqual(str, "video_live")) {
                return false;
            }
            return true;
        }
    }
}
