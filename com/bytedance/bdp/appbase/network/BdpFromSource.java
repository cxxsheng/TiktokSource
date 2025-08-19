package com.bytedance.bdp.appbase.network;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public enum BdpFromSource {
    merge("merge"),
    bdp("bdp"),
    prefetch("prefetch"),
    cp("cp"),
    inner_bundle("inner_bundle"),
    download_cp("download_cp"),
    download_inner("download_inner"),
    preconnect_cp("preconnect_cp"),
    preconnect_sdk("preconnect_sdk"),
    sentry("sentry"),
    normal_pkg("normal_pkg"),
    async_pkg("async_pkg"),
    preload_pkg("preload_pkg"),
    silence_pkg("silence_pkg"),
    image("image"),
    settings("settings"),
    upload_cp("upload_cp"),
    upload_inner("upload_inner"),
    ad("ad"),
    shortcut("shortcut"),
    loader("loader"),
    locate("locate"),
    dns("dns"),
    permission("permission"),
    platform("platform"),
    opendata("opendata"),
    launch("launch"),
    plugin("plugin"),
    netbus("netbus"),
    test("test"),
    lynx("lynx"),
    empty("empty"),
    unisus("unisus"),
    unisus_basebundle("unisus_basebundle"),
    unisus_settings("unisus_settings"),
    unisus_cloud("unisus_cloud"),
    unisus_plugin("unisus_plugin"),
    security("security"),
    regulus("regulus"),
    host("host"),
    cdn("cdn"),
    timeline("timeline"),
    onecard("onecard"),
    iframe("iframe"),
    requester("requester"),
    share_video("share_video"),
    cp_http_secure("cp_http_secure"),
    web_resource("web_resource"),
    call_container("call_container"),
    inner_gateway_request("inner_gateway_request"),
    sonic("sonic"),
    krypton("krypton"),
    cloud_upload("cloud_upload"),
    cloud_download("cloud_download"),
    cloud_websocket_extension("cloud_wesocket_extension"),
    unity_pkg("unity_pkg"),
    unity_font("unity_font");

    public static final Companion Companion = new Companion();
    public final String from;

    @JvmStatic
    public static final BdpFromSource from(String str) {
        return Companion.from(str);
    }

    public final String getFrom() {
        return this.from;
    }

    /* loaded from: classes30.dex */
    public static final class Companion {
        @JvmStatic
        public final BdpFromSource from(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            for (BdpFromSource bdpFromSource : BdpFromSource.values()) {
                if (StringsKt__StringsJVMKt.equals(bdpFromSource.getFrom(), name, true)) {
                    return bdpFromSource;
                }
            }
            return null;
        }
    }

    BdpFromSource(String str) {
        this.from = str;
    }
}
