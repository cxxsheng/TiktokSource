package com.ss.android.ugc.effectmanager.link.model.host;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URI;

/* loaded from: classes41.dex */
public class Host {
    public String host;
    public String path;
    public int port;
    public String schema;
    public long sortTime;
    public long weightTime;

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        return this.port;
    }

    public String getSchema() {
        return this.schema;
    }

    public long getWeightTime() {
        return this.weightTime;
    }

    public long getSortTime() {
        return this.sortTime + this.weightTime;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Host{weightTime=");
        sb.append(this.weightTime);
        sb.append(", schema='");
        sb.append(this.schema);
        sb.append('\'');
        sb.append(", host='");
        sb.append(this.host);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public String getItemName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getSchema());
        sb.append("://");
        sb.append(getHost());
        String strRelease = StringBuilderCache.release(sb);
        if (this.port != -1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.port);
            strRelease = StringBuilderCache.release(sb2);
        }
        if (!TextUtils.isEmpty(this.path)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(this.path);
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setPort(int i) {
        this.port = i;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setSortTime(long j) {
        this.sortTime = j;
    }

    public void setWeightTime(long j) {
        this.weightTime = j;
    }

    public Host(URI uri) {
        this.port = -1;
        this.host = uri.getHost();
        this.schema = uri.getScheme();
        this.path = uri.getPath();
    }

    public boolean hostEquals(Host host) {
        if (host == null || !host.getHost().equals(getHost()) || !host.getSchema().equals(getSchema())) {
            return false;
        }
        return true;
    }

    public Host(String str) {
        this.port = -1;
        URI uriCreate = URI.create(str);
        this.host = uriCreate.getHost();
        this.schema = uriCreate.getScheme();
        this.port = uriCreate.getPort();
        this.path = uriCreate.getPath();
    }

    public Host(String str, String str2) {
        this.port = -1;
        this.host = str;
        this.schema = str2;
    }

    public Host(String str, String str2, long j) {
        this.port = -1;
        this.host = str;
        this.schema = str2;
        this.weightTime = j;
    }
}
