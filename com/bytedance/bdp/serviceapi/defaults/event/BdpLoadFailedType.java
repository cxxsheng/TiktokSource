package com.bytedance.bdp.serviceapi.defaults.event;

/* loaded from: classes4.dex */
public abstract class BdpLoadFailedType {
    public final String name;

    public String toString() {
        return this.name;
    }

    public static final class BindAppContextError extends BdpLoadFailedType {
        public static final BindAppContextError INSTANCE = new BindAppContextError();

        public BindAppContextError() {
            super("bind_appContext_error");
        }
    }

    public static final class DisableSchema extends BdpLoadFailedType {
        public static final DisableSchema INSTANCE = new DisableSchema();

        public DisableSchema() {
            super("disable_schema");
        }
    }

    public static final class InvalidSchema extends BdpLoadFailedType {
        public static final InvalidSchema INSTANCE = new InvalidSchema();

        public InvalidSchema() {
            super("invalid_schema");
        }
    }

    public static final class ModuleFailed extends BdpLoadFailedType {
        public static final ModuleFailed INSTANCE = new ModuleFailed();

        public ModuleFailed() {
            super("module_not_found");
        }
    }

    public static final class OpenActivityError extends BdpLoadFailedType {
        public static final OpenActivityError INSTANCE = new OpenActivityError();

        public OpenActivityError() {
            super("open_activity_error");
        }
    }

    public static final class OtherFailed extends BdpLoadFailedType {
        public static final OtherFailed INSTANCE = new OtherFailed();

        public OtherFailed() {
            super("other_failed");
        }
    }

    public static final class PluginFailed extends BdpLoadFailedType {
        public static final PluginFailed INSTANCE = new PluginFailed();

        public PluginFailed() {
            super("plugin_failed");
        }
    }

    public static final class SchemaError extends BdpLoadFailedType {
        public static final SchemaError INSTANCE = new SchemaError();

        public SchemaError() {
            super("schema_error");
        }
    }

    public static final class StartModelError extends BdpLoadFailedType {
        public static final StartModelError INSTANCE = new StartModelError();

        public StartModelError() {
            super("start_model_error");
        }
    }

    public static final class TTWebViewFailed extends BdpLoadFailedType {
        public static final TTWebViewFailed INSTANCE = new TTWebViewFailed();

        public TTWebViewFailed() {
            super("ttwebview_failed");
        }
    }

    public BdpLoadFailedType(String str) {
        this.name = str;
    }
}
