package com.bytedance.bdp.app.miniapp.business.regulus;

import X.C1782810wNw;
import X.InterfaceC475130IdQ;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface IRegulusApiService extends IBdpService {

    /* loaded from: classes30.dex */
    public enum FeatureDimension {
        SDK,
        MP,
        PAGE
    }

    void dispatchResult(String str, String str2, String str3, JSONObject jSONObject, boolean z);

    Map<String, AbsApiHandler> getAllApiHandler(IApiRuntimeBase iApiRuntimeBase);

    Object getNativeFeatures(String str, String str2, List<? extends RegulusFeature> list, Continuation<? super JSONObject> continuation);

    void getSnapshot(String str, String str2, float f, InterfaceC475130IdQ<String> interfaceC475130IdQ);

    void logUsage(String str, String str2, String str3, String str4, boolean z, long j, String str5);

    void runPitayaTask(TaskConfig taskConfig, JSONObject jSONObject, Map<String, String> map, TaskResultCallback taskResultCallback);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SECURITY_DATA' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* loaded from: classes30.dex */
    public static final class RegulusFeature {
        public static final /* synthetic */ RegulusFeature[] $VALUES;
        public static final RegulusFeature CHAPTER_CONTENT;
        public static final RegulusFeature CHAPTER_TITLE;
        public static final C1782810wNw Companion;
        public static final RegulusFeature MP_CATEGORY;
        public static final RegulusFeature PAGE_TEXT;
        public static final RegulusFeature SECURITY_BACKEND_FEATURES;
        public static final RegulusFeature SECURITY_DATA;
        public static final RegulusFeature SECURITY_SCENE_LIST;
        public static final RegulusFeature TT_SET_CLIPBOARD_DATA;
        public final FeatureDimension dimension;
        public final String displayName;

        public static RegulusFeature valueOf(String str) {
            return (RegulusFeature) Enum.valueOf(RegulusFeature.class, str);
        }

        public static RegulusFeature[] values() {
            return (RegulusFeature[]) $VALUES.clone();
        }

        public final FeatureDimension getDimension() {
            return this.dimension;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX WARN: Type inference failed for: r0v12, types: [X.0wNw] */
        static {
            FeatureDimension featureDimension = FeatureDimension.PAGE;
            RegulusFeature regulusFeature = new RegulusFeature("SECURITY_DATA", 0, "securityData", featureDimension);
            SECURITY_DATA = regulusFeature;
            RegulusFeature regulusFeature2 = new RegulusFeature("SECURITY_BACKEND_FEATURES", 1, "securityBackendFeatures", featureDimension);
            SECURITY_BACKEND_FEATURES = regulusFeature2;
            RegulusFeature regulusFeature3 = new RegulusFeature("SECURITY_SCENE_LIST", 2, "securitySceneList", featureDimension);
            SECURITY_SCENE_LIST = regulusFeature3;
            RegulusFeature regulusFeature4 = new RegulusFeature("TT_SET_CLIPBOARD_DATA", 3, "ttSetClipboardData", featureDimension);
            TT_SET_CLIPBOARD_DATA = regulusFeature4;
            RegulusFeature regulusFeature5 = new RegulusFeature("MP_CATEGORY", 4, "mpCategory", FeatureDimension.MP);
            MP_CATEGORY = regulusFeature5;
            RegulusFeature regulusFeature6 = new RegulusFeature("PAGE_TEXT", 5, "pageText", featureDimension);
            PAGE_TEXT = regulusFeature6;
            RegulusFeature regulusFeature7 = new RegulusFeature("CHAPTER_TITLE", 6, "chapterTitle", featureDimension);
            CHAPTER_TITLE = regulusFeature7;
            RegulusFeature regulusFeature8 = new RegulusFeature("CHAPTER_CONTENT", 7, "chapterContent", featureDimension);
            CHAPTER_CONTENT = regulusFeature8;
            $VALUES = new RegulusFeature[]{regulusFeature, regulusFeature2, regulusFeature3, regulusFeature4, regulusFeature5, regulusFeature6, regulusFeature7, regulusFeature8};
            Companion = new Object() { // from class: X.0wNw
            };
        }

        public RegulusFeature(String str, int i, String str2, FeatureDimension featureDimension) {
            this.displayName = str2;
            this.dimension = featureDimension;
        }
    }
}
