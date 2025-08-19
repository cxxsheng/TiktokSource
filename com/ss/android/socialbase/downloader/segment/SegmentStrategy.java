package com.ss.android.socialbase.downloader.segment;

import com.xiaomi.clientreport.data.Config;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class SegmentStrategy {
    public final JSONObject config;
    public int threadCount;

    public int getThreadCount() {
        return this.threadCount;
    }

    private int getUrlBalance() {
        return this.config.optInt("url_balance", 2);
    }

    public int getBufferCount() {
        return this.config.optInt("buffer_count", 512);
    }

    public int getBufferSize() {
        return this.config.optInt("buffer_size", 8192);
    }

    public int getIpStrategy() {
        return this.config.optInt("ip_strategy", 0);
    }

    public float getMainRatio() {
        return (float) this.config.optDouble("main_ratio", 0.0d);
    }

    public int getRatioSegmentStrategy() {
        return this.config.optInt("ratio_segment", 0);
    }

    public boolean segmentOneByOne() {
        if (this.config.optInt("segment_mode", 1) == 0) {
            return true;
        }
        return false;
    }

    public boolean urlBalance() {
        if (getUrlBalance() > 0) {
            return true;
        }
        return false;
    }

    public boolean urlBalanceStrictly() {
        if (getUrlBalance() == 1) {
            return true;
        }
        return false;
    }

    public long getConnectTimeout() {
        long jOptInt = this.config.optInt("connect_timeout", -1);
        if (jOptInt >= 2000) {
            return jOptInt;
        }
        return -1L;
    }

    public float getPoorSpeedRatio() {
        return Math.min(Math.max(0.0f, (float) this.config.optDouble("poor_speed_ratio", 0.0d)), 1.0f);
    }

    public long getReadTimeout() {
        long jOptInt = this.config.optInt("read_timeout", -1);
        if (jOptInt >= 4000) {
            return jOptInt;
        }
        return -1L;
    }

    public long getSegmentMaxSize() {
        long jOptInt = this.config.optInt("segment_max_kb", 0) * Config.DEFAULT_MAX_FILE_LENGTH;
        if (jOptInt < getSegmentMinSize()) {
            return -1L;
        }
        return jOptInt;
    }

    public long getSegmentMinInitSize() {
        long jOptInt = this.config.optInt("segment_min_init_mb", 10) * Config.DEFAULT_MAX_FILE_LENGTH;
        if (jOptInt < 5242880) {
            return 5242880L;
        }
        return jOptInt;
    }

    public long getSegmentMinSize() {
        long jOptInt = this.config.optInt("segment_min_kb", 512) * 1024;
        if (jOptInt < 65536) {
            return 65536L;
        }
        return jOptInt;
    }

    public SegmentStrategy(JSONObject jSONObject) {
        this.config = jSONObject;
    }

    public static SegmentStrategy from(JSONObject jSONObject) {
        return new SegmentStrategy(jSONObject);
    }

    public void updateUrlCount(int i) {
        this.threadCount = calculateThreadCount(i);
    }

    private int calculateThreadCount(int i) {
        int iOptInt = this.config.optInt("thread_count", 4);
        if (iOptInt > 16) {
            iOptInt = 16;
        }
        if (iOptInt <= 0) {
            if (getUrlBalance() <= 0) {
                return 1;
            }
            return i;
        }
        if (getUrlBalance() == 1) {
            return Math.min(iOptInt, i);
        }
        return iOptInt;
    }
}
