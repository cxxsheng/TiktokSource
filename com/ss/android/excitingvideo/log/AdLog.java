package com.ss.android.excitingvideo.log;

import X.C21484718vq;
import Y.ARunnableS11S0210000_44;
import android.content.Context;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.rewarded.utils.BDARExecutors;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.LiveAd;
import com.ss.android.excitingvideo.model.RawLive;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdLog {
    public static final AdLog INSTANCE = new AdLog();
    public static final Lazy sdkColor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(110));

    @JvmStatic
    public static final Log get() {
        return new Log();
    }

    public static final class Log {
        public String eventName;
        public long extValue;
        public String label;
        public final JSONObject params = new JSONObject();
        public String tag;
        public long value;

        private final void putCommonAdParams() {
            ExtensionsKt.safePut(this.params, "is_ad_event", ProfileManager.VERSION);
        }

        public final void sendV1() {
            sendV1(null, true);
        }

        public final void sendV3() {
            sendV3(null, true);
        }

        private final void sdkColoring() {
            if (Intrinsics.areEqual(this.params.optString("is_ad_event"), ProfileManager.VERSION)) {
                adExtraData(AdLog.INSTANCE.getSdkColor());
            }
        }

        public final Log creativeId(long j) {
            this.value = j;
            return this;
        }

        public final Log event(String str) {
            this.eventName = str;
            return this;
        }

        public final Log groupId(long j) {
            this.extValue = j;
            return this;
        }

        public final Log label(String str) {
            this.label = str;
            return this;
        }

        public final Log tag(String str) {
            this.tag = str;
            return this;
        }

        public final Log logExtra(String str) {
            param("log_extra", str);
            return this;
        }

        public final Log refer(String str) {
            param("refer", str);
            return this;
        }

        public final void sendV1(Context context) {
            sendV1(context, true);
        }

        public final void sendV3(Context context) {
            sendV3(context, true);
        }

        public final Log creativeId(String str) throws NumberFormatException {
            long j;
            if (str != null) {
                j = Long.parseLong(str);
            } else {
                j = 0;
            }
            this.value = j;
            return this;
        }

        public final Log fill(Function1<? super Log, Unit> block) {
            Intrinsics.checkNotNullParameter(block, "block");
            block.invoke(this);
            return this;
        }

        public final Log groupId(String str) throws NumberFormatException {
            long j;
            if (str != null) {
                j = Long.parseLong(str);
            } else {
                j = 0;
            }
            this.extValue = j;
            return this;
        }

        public final Log isDynamicStyle(boolean z) {
            if (z) {
                adExtraData("dynamic_style", 1);
            }
            return this;
        }

        public final Log param(JSONObject jSONObject) {
            if (jSONObject != null && jSONObject.length() > 0) {
                ExtensionsKt.putAll(this.params, jSONObject);
            }
            return this;
        }

        public final Log adExtraData(JSONObject jSONObject) {
            if (jSONObject != null && jSONObject.length() > 0) {
                JSONObject jSONObjectOptJSONObject = this.params.optJSONObject("ad_extra_data");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                ExtensionsKt.putAll(jSONObjectOptJSONObject, jSONObject);
                ExtensionsKt.safePut(this.params, "ad_extra_data", jSONObjectOptJSONObject);
            }
            return this;
        }

        public final Log param(String str, Object obj) {
            if (ExtensionsKt.isNotNullOrEmpty(str) && obj != null) {
                ExtensionsKt.safePut(this.params, str, obj);
            }
            return this;
        }

        public final Log adExtraData(String str, Object obj) {
            if (ExtensionsKt.isNotNullOrEmpty(str) && obj != null) {
                JSONObject jSONObjectOptJSONObject = this.params.optJSONObject("ad_extra_data");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                ExtensionsKt.safePut(jSONObjectOptJSONObject, str, obj);
                ExtensionsKt.safePut(this.params, "ad_extra_data", jSONObjectOptJSONObject);
            }
            return this;
        }

        public final void sendV1(Context context, boolean z) {
            if (com.bytedance.android.ad.sdk.utils.ExtensionsKt.isMainThread()) {
                BDARExecutors.INSTANCE.background().execute(new ARunnableS11S0210000_44(this, z, context, 6));
                return;
            }
            if (z) {
                putCommonAdParams();
            }
            sdkColoring();
            IAdEventDepend iAdEventDepend = (IAdEventDepend) BDAServiceManager.getService(IAdEventDepend.class, null);
            if (iAdEventDepend != null) {
                iAdEventDepend.onAdEvent(this.tag, this.label, this.value, this.extValue, this.params, "umeng");
            }
        }

        public final void sendV3(Context context, boolean z) {
            if (com.bytedance.android.ad.sdk.utils.ExtensionsKt.isMainThread()) {
                BDARExecutors.INSTANCE.background().execute(new ARunnableS11S0210000_44(this, z, context, 5));
                return;
            }
            if (z) {
                putCommonAdParams();
            }
            ExtensionsKt.safePut(this.params, "category", "umeng");
            if (ExtensionsKt.isNotNullOrEmpty(this.tag)) {
                ExtensionsKt.safePut(this.params, "tag", this.tag);
            }
            if (ExtensionsKt.isNotNullOrEmpty(this.label)) {
                ExtensionsKt.safePut(this.params, "label", this.label);
            }
            long j = this.value;
            if (j > 0) {
                ExtensionsKt.safePut(this.params, "value", Long.valueOf(j));
            }
            sdkColoring();
            IAdEventDepend iAdEventDepend = (IAdEventDepend) BDAServiceManager.getService(IAdEventDepend.class, null);
            if (iAdEventDepend != null) {
                String str = this.eventName;
                if (str == null) {
                    str = "";
                }
                iAdEventDepend.onEventV3(str, this.params);
            }
        }

        public static final void sendV1$lambda$15(Log this$0, Context context, boolean z) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.sendV1(context, z);
        }

        public static final void sendV3$lambda$16(Log this$0, Context context, boolean z) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.sendV3(context, z);
        }
    }

    public final JSONObject getSdkColor() {
        return (JSONObject) sdkColor$delegate.getValue();
    }

    @JvmStatic
    public static final Log get(BaseAd baseAd) {
        String string;
        long jLIZLLL;
        String ownerOpenId;
        String ownerOpenId2;
        String string2;
        Log log = get();
        if (baseAd != null) {
            log.creativeId(baseAd.getId());
            log.logExtra(baseAd.getLogExtra());
            JSONObject customerEventExtra = null;
            if (baseAd instanceof LiveAd) {
                LiveAd liveAd = (LiveAd) baseAd;
                if (liveAd.isValid()) {
                    C21484718vq liveRoom = liveAd.getLiveRoom();
                    if (liveRoom == null || (string = Long.valueOf(liveRoom.LIZJ()).toString()) == null) {
                        string = "";
                    }
                    log.adExtraData("room_id", string);
                    C21484718vq liveRoom2 = liveAd.getLiveRoom();
                    if (liveRoom2 != null) {
                        jLIZLLL = liveRoom2.LIZLLL();
                    } else {
                        jLIZLLL = 0;
                    }
                    if (jLIZLLL > 0) {
                        C21484718vq liveRoom3 = liveAd.getLiveRoom();
                        if (liveRoom3 != null) {
                            string2 = Long.valueOf(liveRoom3.LIZLLL()).toString();
                        } else {
                            string2 = null;
                        }
                        log.adExtraData("anchor_id", string2);
                    } else {
                        RawLive rawLive = liveAd.getRawLive();
                        if (rawLive != null) {
                            ownerOpenId = rawLive.getOwnerOpenId();
                        } else {
                            ownerOpenId = null;
                        }
                        if (ExtensionsKt.isNotNullOrEmpty(ownerOpenId)) {
                            log.adExtraData("anchor_id", "");
                            RawLive rawLive2 = liveAd.getRawLive();
                            if (rawLive2 != null) {
                                ownerOpenId2 = rawLive2.getOwnerOpenId();
                            } else {
                                ownerOpenId2 = null;
                            }
                            log.adExtraData("anchor_open_id", ownerOpenId2);
                        }
                    }
                }
            }
            ExcitingAdParamsModel adParamsModel = baseAd.getAdParamsModel();
            if (adParamsModel != null) {
                customerEventExtra = adParamsModel.getCustomerEventExtra();
            }
            log.adExtraData(customerEventExtra);
        }
        return log;
    }
}
