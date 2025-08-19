package com.bytedance.frameworks.baselib.network.http;

import X.C1868130ybY;
import X.C2178021A5t;
import X.InterfaceC19885612kV;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class BaseRequestContext {
    public C1868130ybY authCredentials;
    public boolean byPassProxy;
    public boolean bypassCookie;
    public boolean enable_http_cache;
    public boolean force_handle_response;
    public boolean force_use_okhttp;
    public boolean ignoreCheckMinInputStreamBufferSize;
    public int input_stream_buffer_size;
    public boolean isCustomizedCookie;
    public InterfaceC19885612kV okHttpRequestClientBuilderHook;
    public int output_stream_buffer_size;
    public long protect_timeout;
    public boolean read_error_response;
    public String remoteIp;
    public int request_flag;
    public int request_type_flags;
    public List<C2178021A5t> rotationHostRetryInfoList;
    public long socket_connect_timeout;
    public long socket_read_timeout;
    public long socket_write_timeout;
    public int status;
    public boolean streaming_force_return_response;
    public long throttle_net_speed;
    public long timeout_connect;
    public long timeout_read;
    public long timeout_write;
    public boolean bypass_network_status_check = true;
    public boolean followRedirectInternal = true;
    public boolean is_need_monitor_in_cancel = true;
    public JSONObject extraInfo = new JSONObject();
    public int priorityLevel = -999;
}
