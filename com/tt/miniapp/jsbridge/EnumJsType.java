package com.tt.miniapp.jsbridge;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public class EnumJsType {
    public static final Companion Companion = new Companion();
    public final String name;
    public final String prefix;

    @JvmStatic
    public static final EnumJsType from(String str) {
        return Companion.from(str);
    }

    public static final class IndustrySdkService extends EnumJsType {
        public static final IndustrySdkService INSTANCE = new IndustrySdkService();

        public IndustrySdkService() {
            super("service.js", "enum_js_file");
        }
    }

    public static final class PluginGroup extends EnumJsType {
        public static final PluginGroup INSTANCE = new PluginGroup();

        public PluginGroup() {
            super("plugin_group", "enum_js_task");
        }
    }

    public static final class PrepareEnv extends EnumJsType {
        public static final PrepareEnv INSTANCE = new PrepareEnv();

        public PrepareEnv() {
            super("prepare_env", "enum_js_task");
        }
    }

    public final String toSrcString() {
        return toString();
    }

    public String toString() {
        if (!(this instanceof JsFileType) && !(this instanceof JsScriptType)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.prefix);
            sb.append('/');
            sb.append(this.name);
            return StringBuilderCache.release(sb);
        }
        return this.name;
    }

    public static final class JsFileType extends EnumJsType {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JsFileType(String fileName) {
            super(fileName, "enum_js_file");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
        }
    }

    public static final class JsScriptType extends EnumJsType {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JsScriptType(String scriptName) {
            super(scriptName, "enum_js_script");
            Intrinsics.checkNotNullParameter(scriptName, "scriptName");
        }
    }

    public static final class Companion {
        @JvmStatic
        public final EnumJsType from(String src) {
            Intrinsics.checkNotNullParameter(src, "src");
            if (StringsKt__StringsJVMKt.startsWith$default(src, "enum_js_file", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(src, "enum_js_task", false, 2, null)) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) src, new String[]{"/"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2) {
                    Object obj = listSplit$default.get(1);
                    IndustrySdkService industrySdkService = IndustrySdkService.INSTANCE;
                    if (Intrinsics.areEqual(obj, industrySdkService.name)) {
                        return industrySdkService;
                    }
                    Object obj2 = listSplit$default.get(1);
                    PrepareEnv prepareEnv = PrepareEnv.INSTANCE;
                    if (Intrinsics.areEqual(obj2, prepareEnv.name)) {
                        return prepareEnv;
                    }
                    Object obj3 = listSplit$default.get(1);
                    PluginGroup pluginGroup = PluginGroup.INSTANCE;
                    if (Intrinsics.areEqual(obj3, pluginGroup.name)) {
                        return pluginGroup;
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(1), "XPluginService_", false, 2, null)) {
                        String strSubstring = ((String) listSplit$default.get(1)).substring(15);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{"&"}, false, 0, 6, (Object) null);
                        if (listSplit$default2.size() == 2) {
                            return new XPluginService((String) listSplit$default2.get(0), (String) listSplit$default2.get(1));
                        }
                    }
                }
            }
            if (StringsKt__StringsJVMKt.startsWith$default(src, "file:", false, 2, null)) {
                return new JsFileType(src);
            }
            return new JsScriptType(src);
        }
    }

    public EnumJsType(String name, String prefix) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        this.name = name;
        this.prefix = prefix;
    }

    public static final class XPluginService extends EnumJsType {
        public static final Companion Companion = new Companion();
        public final String xPluginId;

        public static final class Companion {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public XPluginService(String xPluginId, String version) {
            Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
            Intrinsics.checkNotNullParameter(version, "version");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XPluginService_");
            sb.append(xPluginId);
            sb.append('&');
            sb.append(version);
            super(StringBuilderCache.release(sb), "enum_js_task");
            this.xPluginId = xPluginId;
        }
    }
}
