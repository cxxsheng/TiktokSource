package com.bytedance.bdp.serviceapi.defaults.event;

import com.bytedance.forest.chain.fetchers.BuiltinFetcher;

/* loaded from: classes4.dex */
public abstract class LoadFailedType extends BdpLoadFailedType {
    @Override // com.bytedance.bdp.serviceapi.defaults.event.BdpLoadFailedType
    public String toString() {
        return this.name;
    }

    public static final class FirstPageLaunchErr extends LoadFailedType {
        public static final FirstPageLaunchErr INSTANCE = new FirstPageLaunchErr();

        public FirstPageLaunchErr() {
            super("first_page_launch_error");
        }
    }

    public static final class ForceFallbackToNotOnline extends LoadFailedType {
        public static final ForceFallbackToNotOnline INSTANCE = new ForceFallbackToNotOnline();

        public ForceFallbackToNotOnline() {
            super("force_fallback_to_not_online");
        }
    }

    public static final class HostMismatchMeta extends LoadFailedType {
        public static final HostMismatchMeta INSTANCE = new HostMismatchMeta();

        public HostMismatchMeta() {
            super("host_mismatch");
        }
    }

    public static final class InteractAppInitError extends LoadFailedType {
        public static final InteractAppInitError INSTANCE = new InteractAppInitError();

        public InteractAppInitError() {
            super("interact_init_error");
        }
    }

    public static final class InvalidJsSdkMeta extends LoadFailedType {
        public static final InvalidJsSdkMeta INSTANCE = new InvalidJsSdkMeta();

        public InvalidJsSdkMeta() {
            super("invalid_js_sdk");
        }
    }

    public static final class JscFailed extends LoadFailedType {
        public static final JscFailed INSTANCE = new JscFailed();

        public JscFailed() {
            super("jsc_failed");
        }
    }

    public static final class MetaFailed extends LoadFailedType {
        public static final MetaFailed INSTANCE = new MetaFailed();

        public MetaFailed() {
            super("meta_failed");
        }
    }

    public static final class MiniAppInitError extends LoadFailedType {
        public static final MiniAppInitError INSTANCE = new MiniAppInitError();

        public MiniAppInitError() {
            super("miniapp_init_error");
        }
    }

    public static final class MiniGameInitError extends LoadFailedType {
        public static final MiniGameInitError INSTANCE = new MiniGameInitError();

        public MiniGameInitError() {
            super("minigame_init_error");
        }
    }

    public static final class NativeFailed extends LoadFailedType {
        public static final NativeFailed INSTANCE = new NativeFailed();

        public NativeFailed() {
            super("native_failed");
        }
    }

    public static final class NotOnLineMeta extends LoadFailedType {
        public static final NotOnLineMeta INSTANCE = new NotOnLineMeta();

        public NotOnLineMeta() {
            super("not_online");
        }
    }

    public static final class OfflineMeta extends LoadFailedType {
        public static final OfflineMeta INSTANCE = new OfflineMeta();

        public OfflineMeta() {
            super(BuiltinFetcher.BUILTIN_DIR);
        }
    }

    public static final class OtherFailed extends LoadFailedType {
        public static final OtherFailed INSTANCE = new OtherFailed();

        public OtherFailed() {
            super("other_failed");
        }
    }

    public static final class PackageFailed extends LoadFailedType {
        public static final PackageFailed INSTANCE = new PackageFailed();

        public PackageFailed() {
            super("package_failed");
        }
    }

    public static final class PageFailed extends LoadFailedType {
        public static final PageFailed INSTANCE = new PageFailed();

        public PageFailed() {
            super("page_failed");
        }
    }

    public static final class ParseDownloadInfoErrorMeta extends LoadFailedType {
        public static final ParseDownloadInfoErrorMeta INSTANCE = new ParseDownloadInfoErrorMeta();

        public ParseDownloadInfoErrorMeta() {
            super("parse_download_info_failed");
        }
    }

    public static final class PermissionDenyMeta extends LoadFailedType {
        public static final PermissionDenyMeta INSTANCE = new PermissionDenyMeta();

        public PermissionDenyMeta() {
            super("permission_deny");
        }
    }

    public static final class PluginMetaFailed extends LoadFailedType {
        public static final PluginMetaFailed INSTANCE = new PluginMetaFailed();

        public PluginMetaFailed() {
            super("plugin_meta_failed");
        }
    }

    public static final class QRCodeExpiredMeta extends LoadFailedType {
        public static final QRCodeExpiredMeta INSTANCE = new QRCodeExpiredMeta();

        public QRCodeExpiredMeta() {
            super("qrcode_expired");
        }
    }

    public static final class ReadyTimeout extends LoadFailedType {
        public static final ReadyTimeout INSTANCE = new ReadyTimeout();

        public ReadyTimeout() {
            super("timeout_ready");
        }
    }

    public static final class SubPageRouteErr extends LoadFailedType {
        public static final SubPageRouteErr INSTANCE = new SubPageRouteErr();

        public SubPageRouteErr() {
            super("sub_page_route_error");
        }
    }

    public static final class TechTypeNotSupportMeta extends LoadFailedType {
        public static final TechTypeNotSupportMeta INSTANCE = new TechTypeNotSupportMeta();

        public TechTypeNotSupportMeta() {
            super("tech_type_not_support");
        }
    }

    public LoadFailedType(String str) {
        super(str);
    }
}
