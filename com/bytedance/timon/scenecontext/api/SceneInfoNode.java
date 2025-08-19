package com.bytedance.timon.scenecontext.api;

import X.C1254770ieG;
import X.C1254830ieM;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class SceneInfoNode implements Serializable {
    public static final C1254830ieM Companion = new Object() { // from class: X.0ieM
    };
    public static boolean isEnableInvokePath;
    public final String action;
    public String additionalName;
    public volatile String name;
    public volatile boolean needTransform;
    public SceneInfoNode producer;
    public final SceneInfoType type;

    public final SceneInfoNode copy(String str, String str2, SceneInfoType sceneInfoType, SceneInfoNode sceneInfoNode) {
        return new SceneInfoNode(str, str2, sceneInfoType, sceneInfoNode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SceneInfoNode)) {
            return false;
        }
        SceneInfoNode sceneInfoNode = (SceneInfoNode) obj;
        return Intrinsics.areEqual(this.name, sceneInfoNode.name) && Intrinsics.areEqual(this.action, sceneInfoNode.action) && Intrinsics.areEqual(this.type, sceneInfoNode.type) && Intrinsics.areEqual(this.producer, sceneInfoNode.producer);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.action;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        SceneInfoType sceneInfoType = this.type;
        int iHashCode3 = (iHashCode2 + (sceneInfoType != null ? sceneInfoType.hashCode() : 0)) * 31;
        SceneInfoNode sceneInfoNode = this.producer;
        return iHashCode3 + (sceneInfoNode != null ? sceneInfoNode.hashCode() : 0);
    }

    public final String getAction() {
        return this.action;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getNeedTransform() {
        return this.needTransform;
    }

    public final SceneInfoNode getProducer() {
        return this.producer;
    }

    public final SceneInfoType getType() {
        return this.type;
    }

    public final String getAdditionalName() {
        String str = this.additionalName;
        if (str == null) {
            int i = C1254770ieG.LIZ[this.type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return "";
                    }
                    return LIZ(this.producer);
                }
                return LIZ(this.producer);
            }
            return LIZ(this.producer);
        }
        return str;
    }

    public String toString() {
        String strRelease;
        SceneInfoNode sceneInfoNode = this.producer;
        if (sceneInfoNode != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(sceneInfoNode.type);
            sb.append('(');
            sb.append(sceneInfoNode.name);
            sb.append('-');
            sb.append(getAdditionalName());
            sb.append('_');
            sb.append(sceneInfoNode.action);
            sb.append(") >> ");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(this.type);
        sb2.append('(');
        sb2.append(this.name);
        sb2.append('-');
        sb2.append(getAdditionalName());
        sb2.append('_');
        sb2.append(this.action);
        sb2.append(')');
        return StringBuilderCache.release(sb2);
    }

    public final void setAdditionalName(String str) {
        this.additionalName = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNeedTransform(boolean z) {
        this.needTransform = z;
    }

    public final void setProducer(SceneInfoNode sceneInfoNode) {
        this.producer = sceneInfoNode;
    }

    public final JSONObject toJson(Context context) {
        return toJson(context, true);
    }

    public static String LIZ(SceneInfoNode sceneInfoNode) {
        if (sceneInfoNode != null) {
            int i = C1254770ieG.LIZIZ[sceneInfoNode.type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 || i == 5) {
                            return sceneInfoNode.name;
                        }
                    } else {
                        return sceneInfoNode.name;
                    }
                } else {
                    return sceneInfoNode.name;
                }
            } else {
                String additionalName = sceneInfoNode.getAdditionalName();
                if (additionalName != null) {
                    return additionalName;
                }
                return "no_name";
            }
        }
        return "";
    }

    public final void transformSceneInfo(Context context) {
        for (SceneInfoNode sceneInfoNode = this; sceneInfoNode != null; sceneInfoNode = sceneInfoNode.producer) {
            if (sceneInfoNode.needTransform) {
                if (C1254770ieG.LIZJ[sceneInfoNode.type.ordinal()] == 1 && context != null) {
                    String str = sceneInfoNode.name;
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                    if (intOrNull != null) {
                        try {
                            String resourceName = context.getResources().getResourceName(intOrNull.intValue());
                            if (resourceName == null) {
                                str = "NotFound-" + str;
                            } else {
                                str = resourceName;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.tim.scenecontext.api.ev.dom.UIActionTransformUtils", "transformViewName", "java/lang/Throwable", ProfileManager.VERSION);
                            str = "Error-" + intOrNull;
                        }
                    }
                    sceneInfoNode.name = str;
                }
                sceneInfoNode.needTransform = false;
            }
        }
    }

    public SceneInfoNode(String str, SceneInfoType sceneInfoType) {
        this(str, null, sceneInfoType, null);
    }

    public final JSONObject toJson(Context context, boolean z) {
        SceneInfoNode sceneInfoNode;
        boolean z2;
        transformSceneInfo(context);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", this.action);
        jSONObject.put("name", this.name);
        jSONObject.put("additional_name", getAdditionalName());
        jSONObject.put("type", this.type.name());
        jSONObject.put("version", 4);
        if (z && (sceneInfoNode = this.producer) != null) {
            boolean z3 = false;
            if (sceneInfoNode.type != SceneInfoType.activity) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (isEnableInvokePath) {
                z3 = z2;
            }
            jSONObject.put("producer_action", sceneInfoNode.toJson(context, z3));
        }
        return jSONObject;
    }

    public SceneInfoNode(String str, String str2, SceneInfoType sceneInfoType) {
        this(str, str2, sceneInfoType, null);
    }

    public SceneInfoNode(String str, String str2, SceneInfoType sceneInfoType, SceneInfoNode sceneInfoNode) {
        this.name = str;
        this.action = str2;
        this.type = sceneInfoType;
        this.producer = sceneInfoNode;
    }
}
